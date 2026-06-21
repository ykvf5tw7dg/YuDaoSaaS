const fs = require('node:fs')
const path = require('node:path')
const {
  cleanupShopData,
  clickMessageBoxConfirm,
  createShopApi,
  defineShopCase,
  expect,
  fillFormNumber,
  fillFormText,
  gotoShopPage,
  selectFormOption,
  setupShopTest,
  test,
  uniqueName,
  waitForShopResponse
} = require('../shared/shop-test-helper.cjs')
const cases = require('../cases/product.json')

setupShopTest()

const productPictureDir =
  process.env.E2E_PRODUCT_PICTURE_DIR || path.resolve(__dirname, '..', '..', '..', 'product_picture')
const testPng = Buffer.from(
  'iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+/p9sAAAAASUVORK5CYII=',
  'base64'
)

const pageMap = {
  'SHOP-PRODUCT-001': {
    title: '分类管理',
    path: '/shop/product/category',
    columnHeaders: ['分类名称', '排序', '状态']
  },
  'SHOP-PRODUCT-002': {
    title: '商品信息',
    path: '/shop/product/info',
    columnHeaders: ['商品信息', '售价（元）', '库存']
  },
  'SHOP-PRODUCT-003': {
    title: '出售记录',
    path: '/shop/product/sale-order',
    columnHeaders: ['订单号', '会员姓名', '状态']
  }
}

const caseById = new Map(cases.map((item) => [item.id, item]))
const ENABLED = 0

const tableRow = (page, text) => page.locator('.el-table__body-wrapper tr').filter({ hasText: text }).first()
const visibleDialog = (page) => page.locator('.el-dialog').last()
const confirmDialog = async (page, apiPath, method) => {
  const dialog = visibleDialog(page)
  const responsePromise = waitForShopResponse(page, apiPath, method)
  await dialog.getByRole('button', { name: /确\s*定|确定/ }).click()
  return await responsePromise
}

const localPicturePath = (imageUrl) => {
  if (!imageUrl || !imageUrl.startsWith('/product-picture/')) return undefined
  return path.join(productPictureDir, imageUrl.slice('/product-picture/'.length))
}

for (const item of cases.filter((caseItem) => pageMap[caseItem.id])) {
  defineShopCase(item, async (page) => {
    const pageInfo = pageMap[item.id]
    await test.step(`打开${pageInfo.title}页并检查列表操作`, async () => {
      await gotoShopPage(page, pageInfo.path)
      for (const text of pageInfo.columnHeaders) {
        await expect(page.getByRole('columnheader', { name: text, exact: true }).first()).toBeVisible()
      }
      await expect(page.getByRole('button', { name: '搜索' }).first()).toBeVisible()
      await expect(page.getByRole('button', { name: '重置' }).first()).toBeVisible()
      await expect(page.getByRole('button', { name: '刷新' }).first()).toBeVisible()
    })

    await test.step('点击刷新后页面仍正常', async () => {
      await page.getByRole('button', { name: '刷新' }).first().click()
      await expect(page.getByRole('columnheader', { name: pageInfo.columnHeaders[0], exact: true }).first()).toBeVisible()
    })
  })
}

defineShopCase(caseById.get('SHOP-PRODUCT-004'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const categoryName = uniqueName('E2E分类')
  const updatedCategoryName = `${categoryName}-编辑`
  let categoryId

  try {
    await test.step('通过页面新增分类', async () => {
      await gotoShopPage(page, '/shop/product/category')
      await page.getByRole('button', { name: '新增' }).first().click()
      const dialog = visibleDialog(page)
      await fillFormText(dialog, '分类名称', categoryName)
      await fillFormNumber(dialog, '排序', 21)
      await fillFormText(dialog, '备注', 'E2E 新增分类')
      categoryId = await confirmDialog(page, '/shop/category/create', 'POST')
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      await expect(page.getByText(categoryName).first()).toBeVisible()
    })

    await test.step('通过页面编辑分类并校验接口数据', async () => {
      await tableRow(page, categoryName).getByRole('button', { name: '编辑' }).click()
      const dialog = visibleDialog(page)
      await fillFormText(dialog, '分类名称', updatedCategoryName)
      await fillFormText(dialog, '备注', 'E2E 编辑分类')
      await confirmDialog(page, '/shop/category/update', 'PUT')
      await expect(page.getByText(updatedCategoryName).first()).toBeVisible()
      const category = await api.getCategory(categoryId)
      expect(category.name).toBe(updatedCategoryName)
      expect(category.remark).toBe('E2E 编辑分类')
    })

    await test.step('通过页面删除分类并确认列表消失', async () => {
      const deletePromise = waitForShopResponse(page, '/shop/category/delete', 'DELETE')
      await tableRow(page, updatedCategoryName).getByRole('button', { name: '删除' }).click()
      await clickMessageBoxConfirm(page)
      await deletePromise
      cleanupItems.pop()
      await expect
        .poll(async () => {
          const data = await api.getCategoryPage({ pageNo: 1, pageSize: 10, name: updatedCategoryName })
          return data.total
        })
        .toBe(0)
    })
  } finally {
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['分类 CRUD 用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-PRODUCT-005'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const categoryName = uniqueName('E2E商品分类')
  const productName = uniqueName('E2E商品')
  const updatedProductName = `${productName}-编辑`
  let categoryId
  let productId

  try {
    await test.step('准备商品分类测试数据', async () => {
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 31,
        status: ENABLED,
        remark: 'E2E 商品分类'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
    })

    await test.step('通过页面新增商品', async () => {
      await gotoShopPage(page, '/shop/product/info')
      await page.getByRole('button', { name: '新增' }).first().click()
      const dialog = visibleDialog(page)
      await fillFormText(dialog, '商品名称', productName)
      await selectFormOption(page, dialog, '分类', categoryName)
      await fillFormNumber(dialog, '售价', 12.5)
      await fillFormNumber(dialog, '库存', 8)
      await fillFormNumber(dialog, '排序', 5)
      await fillFormText(dialog, '备注', 'E2E 新增商品')
      productId = await confirmDialog(page, '/shop/product/create', 'POST')
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      await expect(page.getByText(productName).first()).toBeVisible()
    })

    await test.step('通过页面编辑商品价格和库存', async () => {
      await tableRow(page, productName).getByRole('button', { name: '编辑' }).click()
      const dialog = visibleDialog(page)
      await fillFormText(dialog, '商品名称', updatedProductName)
      await fillFormNumber(dialog, '售价', 15.75)
      await fillFormNumber(dialog, '库存', 11)
      await fillFormText(dialog, '备注', 'E2E 编辑商品')
      await confirmDialog(page, '/shop/product/update', 'PUT')
      await expect(page.getByText(updatedProductName).first()).toBeVisible()
      const product = await api.getProduct(productId)
      expect(product.name).toBe(updatedProductName)
      expect(Number(product.salePrice)).toBe(15.75)
      expect(Number(product.stockCount)).toBe(11)
    })

    await test.step('通过页面删除商品后再删除分类', async () => {
      const deleteProductPromise = waitForShopResponse(page, '/shop/product/delete', 'DELETE')
      await tableRow(page, updatedProductName).getByRole('button', { name: '删除' }).click()
      await clickMessageBoxConfirm(page)
      await deleteProductPromise
      cleanupItems.pop()
      await expect
        .poll(async () => {
          const data = await api.getProductPage({ pageNo: 1, pageSize: 10, name: updatedProductName })
          return data.total
        })
        .toBe(0)

      await api.deleteCategory(categoryId)
      cleanupItems.pop()
    })
  } finally {
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['商品 CRUD 用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-PRODUCT-006'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const categoryName = uniqueName('E2E占用分类')
  const productName = uniqueName('E2E占用商品')
  let categoryId
  let productId

  try {
    await test.step('通过页面新增分类并在新增商品时选择该分类', async () => {
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 61,
        status: ENABLED,
        remark: 'E2E 分类占用'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })

      await gotoShopPage(page, '/shop/product/info')
      await page.getByRole('button', { name: '新增' }).first().click()
      const dialog = visibleDialog(page)
      await fillFormText(dialog, '商品名称', productName)
      await selectFormOption(page, dialog, '分类', categoryName)
      await fillFormNumber(dialog, '售价', 6.6)
      await fillFormNumber(dialog, '库存', 4)
      await fillFormNumber(dialog, '排序', 2)
      productId = await confirmDialog(page, '/shop/product/create', 'POST')
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      const product = await api.getProduct(productId)
      expect(Number(product.categoryId)).toBe(Number(categoryId))
    })

    await test.step('商品未删除时删除分类应失败', async () => {
      const failed = await api.deleteCategoryRaw(categoryId)
      expect(failed.ok).toBeFalsy()
      expect(String(failed.msg || '')).toContain('商品分类已被商品使用')
      const category = await api.getCategory(categoryId)
      expect(category.name).toBe(categoryName)
    })

    await test.step('删除商品后分类应可删除成功', async () => {
      await api.deleteProduct(productId)
      cleanupItems.pop()
      await api.deleteCategory(categoryId)
      cleanupItems.pop()
      const categoryPage = await api.getCategoryPage({ pageNo: 1, pageSize: 10, name: categoryName })
      expect(categoryPage.total).toBe(0)
    })
  } finally {
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['分类占用用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-PRODUCT-007'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const categoryName = uniqueName('E2E图片分类')
  const productName = uniqueName('E2E图片商品')
  let categoryId
  let productId
  let uploadedImageUrl
  let uploadedPath

  try {
    await test.step('不传图片新增商品应成功且 imageUrl 为空', async () => {
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 62,
        status: ENABLED,
        remark: 'E2E 图片分类'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      productId = await api.createProduct({
        name: productName,
        categoryId,
        salePrice: 8.8,
        stockCount: 5,
        warningStockCount: 2,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 无图商品'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      const product = await api.getProduct(productId)
      expect(product.imageUrl || '').toBe('')
    })

    await test.step('上传商品图片后接口和本地目录都应存在图片', async () => {
      uploadedImageUrl = await api.uploadProductPicture(productId, {
        name: 'e2e-product.png',
        mimeType: 'image/png',
        buffer: testPng
      })
      const product = await api.getProduct(productId)
      expect(product.imageUrl).toBe(uploadedImageUrl)
      expect(uploadedImageUrl).toMatch(/^\/product-picture\/.+\.png$/)
      uploadedPath = localPicturePath(uploadedImageUrl)
      expect(uploadedPath).toBeTruthy()
      expect(fs.existsSync(uploadedPath)).toBeTruthy()
    })

    await test.step('删除商品图片后数据库和本地文件都应清空', async () => {
      await api.deleteProductPicture(productId)
      const product = await api.getProduct(productId)
      expect(product.imageUrl || '').toBe('')
      expect(fs.existsSync(uploadedPath)).toBeFalsy()
    })
  } finally {
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['图片生命周期用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-PRODUCT-008'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const categoryName = uniqueName('E2E拦截分类')
  const productName = uniqueName('E2E拦截商品')
  let categoryId
  let productId

  try {
    await test.step('准备停用商品', async () => {
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 63,
        status: ENABLED,
        remark: 'E2E 停用商品分类'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      productId = await api.createProduct({
        name: productName,
        categoryId,
        salePrice: 9.9,
        stockCount: 1,
        warningStockCount: 1,
        status: 1,
        sort: 1,
        remark: 'E2E 停用商品'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
    })

    await test.step('停用商品不能创建出售订单', async () => {
      const failed = await api.createSaleOrderRaw({
        items: [{ productId, count: 1, actualPrice: 9.9 }]
      })
      expect(failed.ok).toBeFalsy()
      expect(String(failed.msg || '')).toContain('已停用')
    })

    await test.step('启用后库存不足仍不能创建出售订单', async () => {
      const product = await api.getProduct(productId)
      await api.updateProduct({ ...product, status: ENABLED })
      const failed = await api.createSaleOrderRaw({
        items: [{ productId, count: 2, actualPrice: 9.9 }]
      })
      expect(failed.ok).toBeFalsy()
      expect(String(failed.msg || '')).toContain('库存不足')
      const latestProduct = await api.getProduct(productId)
      expect(Number(latestProduct.stockCount)).toBe(1)
    })
  } finally {
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['商品结算拦截用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-PRODUCT-009'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const categoryName = uniqueName('E2E批删分类')
  const productPrefix = uniqueName('E2E批删商品')
  const picturePaths = []
  let categoryId
  let productIds = []

  try {
    await test.step('准备两个带图片商品', async () => {
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 64,
        status: ENABLED,
        remark: 'E2E 批量删除分类'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      for (const index of [1, 2]) {
        const productId = await api.createProduct({
          name: `${productPrefix}-${index}`,
          categoryId,
          salePrice: 6 + index,
          stockCount: 3,
          warningStockCount: 1,
          status: ENABLED,
          sort: index,
          remark: 'E2E 批量删除商品'
        })
        productIds.push(productId)
        cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
        const imageUrl = await api.uploadProductPicture(productId, {
          name: `e2e-batch-${index}.png`,
          mimeType: 'image/png',
          buffer: testPng
        })
        const picturePath = localPicturePath(imageUrl)
        expect(fs.existsSync(picturePath)).toBeTruthy()
        picturePaths.push(picturePath)
      }
    })

    await test.step('批量删除商品后商品和图片文件都被清理', async () => {
      await api.deleteProductList(productIds)
      cleanupItems.splice(
        0,
        cleanupItems.length,
        ...cleanupItems.filter((item) => !productIds.some((id) => item.label === `商品 ${id}`))
      )
      const pageData = await api.getProductPage({ pageNo: 1, pageSize: 10, name: productPrefix })
      expect(pageData.total).toBe(0)
      for (const picturePath of picturePaths) {
        expect(fs.existsSync(picturePath)).toBeFalsy()
      }
      await api.deleteCategory(categoryId)
      cleanupItems.pop()
    })
  } finally {
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['商品批量删除用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-PRODUCT-010'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const categoryName = uniqueName('E2E替换图分类')
  const productName = uniqueName('E2E替换图商品')
  let categoryId
  let productId
  let firstPath
  let secondPath

  try {
    await test.step('准备商品并上传第一张图片', async () => {
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 65,
        status: ENABLED,
        remark: 'E2E 图片替换分类'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      productId = await api.createProduct({
        name: productName,
        categoryId,
        salePrice: 7.7,
        stockCount: 3,
        warningStockCount: 1,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 图片替换商品'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      const firstUrl = await api.uploadProductPicture(productId, {
        name: 'e2e-first.png',
        mimeType: 'image/png',
        buffer: testPng
      })
      firstPath = localPicturePath(firstUrl)
      expect(fs.existsSync(firstPath)).toBeTruthy()
    })

    await test.step('替换图片后旧文件删除，新文件存在', async () => {
      const secondUrl = await api.uploadProductPicture(productId, {
        name: 'e2e-second.png',
        mimeType: 'image/png',
        buffer: testPng
      })
      secondPath = localPicturePath(secondUrl)
      const product = await api.getProduct(productId)
      expect(product.imageUrl).toBe(secondUrl)
      expect(fs.existsSync(firstPath)).toBeFalsy()
      expect(fs.existsSync(secondPath)).toBeTruthy()
    })

    await test.step('删除图片后替换后的文件也被清理', async () => {
      await api.deleteProductPicture(productId)
      const product = await api.getProduct(productId)
      expect(product.imageUrl || '').toBe('')
      expect(fs.existsSync(secondPath)).toBeFalsy()
    })
  } finally {
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['商品图片替换用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-PRODUCT-011'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const categoryName = uniqueName('E2E出售分类')
  const productName = uniqueName('E2E出售商品')
  const memberName = uniqueName('E2E出售会员')
  let categoryId
  let productId
  let memberId
  let orderId
  let order

  try {
    await test.step('准备出售记录页面测试订单', async () => {
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 66,
        status: ENABLED,
        remark: 'E2E 出售记录分类'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      productId = await api.createProduct({
        name: productName,
        categoryId,
        salePrice: 12,
        stockCount: 2,
        warningStockCount: 1,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 出售记录商品'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      memberId = await api.createMember({
        name: memberName,
        mobile: `13${`${Date.now()}`.slice(-9)}`,
        status: ENABLED,
        remark: 'E2E 出售记录会员'
      })
      cleanupItems.push({ label: `会员 ${memberId}`, action: () => api.deleteMember(memberId) })
      orderId = await api.createSaleOrder({
        memberId,
        remark: 'E2E 出售记录页面取消',
        items: [{ productId, count: 1, actualPrice: 11 }]
      })
      cleanupItems.push({
        label: `出售订单 ${orderId}`,
        action: () => api.cancelSaleOrder({ id: orderId, cancelReason: 'E2E 自动清理取消订单' })
      })
      order = await api.getSaleOrder(orderId)
    })

    await test.step('出售记录页面可搜索并查看订单详情', async () => {
      await gotoShopPage(page, '/shop/product/sale-order')
      await page.getByPlaceholder('请输入订单号').fill(order.no)
      await page.getByRole('button', { name: '搜索' }).first().click()
      const row = tableRow(page, order.no)
      await expect(row).toBeVisible()
      await row.getByRole('button', { name: '详情' }).click()
      const dialog = visibleDialog(page)
      await expect(dialog.getByText('出售详情')).toBeVisible()
      await expect(dialog.getByText(order.no)).toBeVisible()
      await expect(dialog.getByText(productName)).toBeVisible()
      await page.keyboard.press('Escape')
      await expect(dialog).toBeHidden()
    })

    await test.step('从出售记录页面取消订单后库存回退且仪表盘不再显示活动订单', async () => {
      const cancelPromise = waitForShopResponse(page, '/shop/sale-order/cancel', 'PUT')
      await tableRow(page, order.no).getByRole('button', { name: '取消' }).click()
      const messageBox = page.locator('.el-message-box').last()
      await expect(messageBox).toBeVisible()
      await messageBox.locator('input').fill('E2E 页面取消出售订单')
      await messageBox.getByRole('button', { name: /确\s*定|确定/ }).click()
      await cancelPromise
      cleanupItems.splice(
        0,
        cleanupItems.length,
        ...cleanupItems.filter((item) => item.label !== `出售订单 ${orderId}`)
      )
      const canceledOrder = await api.getSaleOrder(orderId)
      expect(canceledOrder.status).toBe(20)
      expect(canceledOrder.cancelReason).toBe('E2E 页面取消出售订单')
      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(2)
      const activeOrders = await api.getDashboardActiveSaleOrderPage({ pageNo: 1, pageSize: 10, no: order.no })
      expect(activeOrders.list.some((item) => item.no === order.no)).toBeFalsy()
    })

    await test.step('重复取消已取消订单应失败且不重复回库存', async () => {
      const failed = await api.cancelSaleOrderRaw({ id: orderId, cancelReason: 'E2E 重复取消' })
      expect(failed.ok).toBeFalsy()
      expect(String(failed.msg || '')).toContain('出售订单已经取消')
      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(2)
    })
  } finally {
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['出售记录取消用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-PRODUCT-012'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const parentName = uniqueName('E2E父分类')
  const childName = uniqueName('E2E子分类')
  let parentId
  let childId
  let childDeleted = false
  let parentDeleted = false

  try {
    await test.step('准备父子分类', async () => {
      parentId = await api.createCategory({
        name: parentName,
        parentId: 0,
        sort: 71,
        status: ENABLED,
        remark: 'E2E 父分类'
      })
      cleanupItems.push({ label: `分类 ${parentId}`, action: () => api.deleteCategory(parentId) })
      childId = await api.createCategory({
        name: childName,
        parentId,
        sort: 72,
        status: ENABLED,
        remark: 'E2E 子分类'
      })
      cleanupItems.push({ label: `分类 ${childId}`, action: () => api.deleteCategory(childId) })
    })

    await test.step('重复分类名称应被拦截', async () => {
      const failed = await api.createCategoryRaw({
        name: parentName,
        parentId: 0,
        sort: 73,
        status: ENABLED,
        remark: 'E2E 重复分类'
      })
      expect(failed.ok).toBeFalsy()
      expect(String(failed.msg || '')).toContain('已存在')
    })

    await test.step('存在子分类时父分类不能删除', async () => {
      const failed = await api.deleteCategoryRaw(parentId)
      expect(failed.ok).toBeFalsy()
      expect(String(failed.msg || '')).toContain('存在子分类')
    })

    await test.step('先删除子分类后父分类可删除', async () => {
      await api.deleteCategory(childId)
      childDeleted = true
      await api.deleteCategory(parentId)
      parentDeleted = true
      const pageData = await api.getCategoryPage({ pageNo: 1, pageSize: 10, name: parentName })
      expect(pageData.total).toBe(0)
    })
  } finally {
    cleanupItems.splice(
      0,
      cleanupItems.length,
      ...cleanupItems.filter((item) => {
        if (childDeleted && item.label === `分类 ${childId}`) return false
        if (parentDeleted && item.label === `分类 ${parentId}`) return false
        return true
      })
    )
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['分类约束用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-PRODUCT-013'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const categoryName = uniqueName('E2E默认预警分类')
  const productName = uniqueName('E2E默认预警商品')
  let originalSetting
  let categoryId
  let productId

  try {
    await test.step('修改全局默认库存预警数量', async () => {
      originalSetting = await api.getSetting()
      await api.updateSetting({
        warningStockCount: 6,
        pointRuleName: originalSetting.pointRuleName,
        rate: originalSetting.rate,
        roundingMode: originalSetting.roundingMode,
        remark: originalSetting.remark
      })
    })

    await test.step('新增商品不传库存预警数量时应继承全局默认值', async () => {
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 74,
        status: ENABLED,
        remark: 'E2E 默认预警分类'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      productId = await api.createProduct({
        name: productName,
        categoryId,
        salePrice: 5.5,
        stockCount: 10,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 默认预警商品'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      const product = await api.getProduct(productId)
      expect(Number(product.warningStockCount)).toBe(6)
    })
  } finally {
    if (originalSetting) {
      try {
        await api.updateSetting({
          warningStockCount: originalSetting.warningStockCount ?? 10,
          pointRuleName: originalSetting.pointRuleName,
          rate: originalSetting.rate,
          roundingMode: originalSetting.roundingMode,
          remark: originalSetting.remark
        })
      } catch {}
    }
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['默认预警设置用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})
