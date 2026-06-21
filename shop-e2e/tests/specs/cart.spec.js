const {
  cleanupShopData,
  createShopApi,
  defineShopCase,
  expect,
  fillNumberInput,
  gotoShopPage,
  setupShopTest,
  test,
  uniqueName,
  waitForShopResponse
} = require('../shared/shop-test-helper.cjs')
const cases = require('../cases/cart.json')

setupShopTest()

const caseById = new Map(cases.map((item) => [item.id, item]))
const ENABLED = 0

const mobile = () => `13${`${Date.now()}${Math.floor(Math.random() * 1000)}`.slice(-9)}`
const monthParams = () => {
  const now = new Date()
  return {
    scope: 'month',
    year: now.getFullYear(),
    month: now.getMonth() + 1
  }
}

const createCategoryAndProduct = async (api, scenario, overrides = {}) => {
  const categoryName = uniqueName(`E2E${scenario}分类`)
  const productName = uniqueName(`E2E${scenario}商品`)
  const categoryId = await api.createCategory({
    name: categoryName,
    parentId: 0,
    sort: 41,
    status: ENABLED,
    remark: `E2E ${scenario} 分类`
  })
  const productId = await api.createProduct({
    name: productName,
    categoryId,
    salePrice: overrides.salePrice ?? 20,
    stockCount: overrides.stockCount ?? 5,
    warningStockCount: overrides.warningStockCount ?? 2,
    status: ENABLED,
    sort: 1,
    remark: `E2E ${scenario} 商品`
  })
  const product = await api.getProduct(productId)
  return { categoryId, categoryName, productId, productName, product }
}

const addProductToCart = async (page, productName, count, actualPrice) => {
  await gotoShopPage(page, '/shop/product/cart')
  await page.getByPlaceholder('请输入商品名称').fill(productName)
  await page.getByRole('button', { name: '搜索' }).first().click()
  const productRow = page.locator('.el-table__body-wrapper tr').filter({ hasText: productName }).first()
  await expect(productRow).toBeVisible()
  await productRow.getByRole('button', { name: '加入' }).click()

  const cartPanel = page.locator('.el-row .el-col').nth(1)
  const cartRow = cartPanel.locator('.el-table__body-wrapper tr').filter({ hasText: productName }).first()
  await expect(cartRow).toBeVisible()
  const numberInputs = cartRow.locator('.el-input-number input')
  await fillNumberInput(numberInputs.nth(0), count)
  await fillNumberInput(numberInputs.nth(1), actualPrice)
}

const editFinalPaidAmount = async (page, amount) => {
  const finalPaidInput = page.locator('.checkout-summary-row.total .el-input-number input').first()
  await expect(finalPaidInput).toBeVisible()
  await fillNumberInput(finalPaidInput, amount)
  await page.getByPlaceholder('请输入本次调整实付金额的原因').fill('E2E 手动改价原因')
  await expect(page.getByPlaceholder('请输入备注')).toHaveValue(/基于总价再次优惠2\.00元/)
}

const assertDiscountDetail = async (page, productName) => {
  await expect(page.locator('.checkout-summary .discount-link')).toContainText('¥5.00')
  await page.locator('.checkout-summary .discount-link').click()
  const dialog = page.getByRole('dialog').filter({ hasText: '优惠明细' })
  await expect(dialog).toBeVisible()
  await expect(dialog.getByText(productName)).toBeVisible()
  await expect(dialog.getByText('¥1.50').first()).toBeVisible()
  await expect(dialog.getByText('¥3.00').first()).toBeVisible()
  await expect(dialog.getByText('实付合计')).toBeVisible()
  await expect(dialog.getByText('优惠 ¥2.00')).toBeVisible()
  await expect(dialog.getByText('优惠合计')).toBeVisible()
  await expect(dialog.getByText('¥5.00').first()).toBeVisible()
  await page.keyboard.press('Escape')
  await expect(dialog).toBeHidden()
}

const chooseOldMember = async (page, memberName) => {
  await page.getByText('老会员', { exact: true }).click()
  const memberSelect = page.getByRole('combobox', { name: '会员姓名' })
  await expect(memberSelect).toBeVisible()
  await page.getByText('输入会员名称搜索', { exact: true }).click()
  await memberSelect.fill(memberName)
  const option = page.locator('.el-select-dropdown:visible .el-select-dropdown__item').filter({ hasText: memberName }).first()
  await expect(option).toBeVisible()
  await option.click()
  await expect(page.getByText('当前积分', { exact: true })).toBeVisible()
}

const chooseNewMember = async (page, memberName, memberMobile) => {
  await page.getByText('新会员', { exact: true }).click()
  await page.getByPlaceholder('请输入会员姓名').fill(memberName)
  await page.getByPlaceholder('请输入手机号').fill(memberMobile)
}

const chooseNoMember = async (page) => {
  await page.getByText('无会员', { exact: true }).click()
}

const submitCheckout = async (page, expectedRemark) => {
  const createOrderPromise = waitForShopResponse(page, '/shop/sale-order/create', 'POST')
  await page.getByRole('button', { name: '结算' }).click()
  const orderId = await createOrderPromise
  const successDialog = page.getByRole('dialog').filter({ hasText: '结算成功' })
  await expect(successDialog).toBeVisible()
  await expect(page.getByText('订单号')).toBeVisible()
  if (expectedRemark) {
    await expect(successDialog.getByText(expectedRemark)).toBeVisible()
  }
  return orderId
}

const assertDashboardShowsOrder = async (page, orderNo, productName, shouldShowWarningProduct = false) => {
  await gotoShopPage(page, '/shop/dashboard')
  const orderInput = page.getByPlaceholder('输入订单号')
  await orderInput.fill(orderNo)
  await orderInput.locator('xpath=ancestor::form').getByRole('button', { name: '搜索' }).click()
  await expect(page.getByText(orderNo).first()).toBeVisible()

  if (shouldShowWarningProduct) {
    const warningInput = page.getByPlaceholder('输入商品名称')
    await warningInput.fill(productName)
    await warningInput.locator('xpath=ancestor::form').getByRole('button', { name: '搜索' }).click()
    await expect(page.getByText(productName).first()).toBeVisible()
  }
}

const attachCleanup = async (testInfo, cleanupItems, emptyText) => {
  const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : [emptyText]
  await testInfo.attach('cleanup-results.txt', {
    body: cleanupResults.join('\n'),
    contentType: 'text/plain'
  })
}

const parseRuleSnapshot = (snapshot) => {
  if (!snapshot) return {}
  return JSON.parse(snapshot)
}

const tableRow = (page, text) => page.locator('.el-table__body-wrapper tr').filter({ hasText: text }).first()

const searchByPlaceholder = async (page, placeholder, value) => {
  await page.getByPlaceholder(placeholder).fill(String(value))
  await page.getByRole('button', { name: '搜索' }).first().click()
}

const assertProductPageStock = async (page, productName, expectedStock) => {
  await gotoShopPage(page, '/shop/product/info')
  await searchByPlaceholder(page, '请输入商品名称', productName)
  const row = tableRow(page, productName)
  await expect(row).toBeVisible()
  await expect(row.locator('td').nth(3)).toContainText(String(expectedStock))
}

const assertSaleOrderPage = async (page, order, expectedPaidAmount, expectedGivePoint) => {
  await gotoShopPage(page, '/shop/product/sale-order')
  await searchByPlaceholder(page, '请输入订单号', order.no)
  const row = tableRow(page, order.no)
  await expect(row).toBeVisible()
  await expect(row.locator('td').nth(5)).toContainText(String(expectedPaidAmount))
  await expect(row.locator('td').nth(7)).toContainText(String(expectedGivePoint))
}

const assertMemberPagePoint = async (page, memberMobile, expectedPoint) => {
  await gotoShopPage(page, '/shop/member/management')
  await searchByPlaceholder(page, '姓名或手机号', memberMobile)
  const row = tableRow(page, memberMobile)
  await expect(row).toBeVisible()
  await expect(row.locator('td').nth(2)).toContainText(String(expectedPoint))
}

const assertPointRecordPage = async (page, order, expectedGivePoint, expectedPaidAmount) => {
  await gotoShopPage(page, '/shop/member/point-record')
  await searchByPlaceholder(page, '请输入业务单号', order.no)
  const row = tableRow(page, order.no)
  await expect(row).toBeVisible()
  await expect(row).toContainText('购买赠送')
  await expect(row.locator('td').nth(4)).toContainText(String(expectedGivePoint))
  await expect(row.locator('td').nth(6)).toContainText(String(expectedPaidAmount))
}

defineShopCase(caseById.get('SHOP-CART-001'), async (page) => {
  await test.step('打开购物车工作台并检查结算区域', async () => {
    await gotoShopPage(page, '/shop/product/cart')
    await expect(page.getByText('购物车').last()).toBeVisible()
    await expect(page.getByText('商品名称').first()).toBeVisible()
    await expect(page.getByText('实付合计')).toBeVisible()
    await expect(page.getByRole('button', { name: '结算' })).toBeVisible()
  })
})

defineShopCase(caseById.get('SHOP-CART-002'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let orderId
  let productId
  let categoryId
  let memberId

  try {
    const seed = await test.step('准备老会员结算所需商品和会员', async () => {
      const created = await createCategoryAndProduct(api, '老会员结算', {
        salePrice: 20,
        stockCount: 3,
        warningStockCount: 5
      })
      categoryId = created.categoryId
      productId = created.productId
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      memberId = await api.createMember({
        name: uniqueName('E2E老会员'),
        mobile: mobile(),
        status: ENABLED,
        remark: 'E2E 老会员结算'
      })
      cleanupItems.push({ label: `会员 ${memberId}`, action: () => api.deleteMember(memberId) })
      return { ...created, member: await api.getMember(memberId) }
    })

    orderId = await test.step('通过购物车选择老会员并结算', async () => {
      await addProductToCart(page, seed.productName, 2, 18.5)
      await editFinalPaidAmount(page, 35)
      await assertDiscountDetail(page, seed.productName)
      await chooseOldMember(page, seed.member.name)
      return await submitCheckout(page, '基于总价再次优惠2.00元')
    })
    cleanupItems.push({
      label: `出售订单 ${orderId}`,
      action: () => api.cancelSaleOrder({ id: orderId, cancelReason: 'E2E 自动清理取消订单' })
    })

    const order = await test.step('校验订单快照、库存扣减和会员积分', async () => {
      const saleOrder = await api.getSaleOrder(orderId)
      expect(saleOrder.memberNameSnapshot).toBe(seed.member.name)
      expect(saleOrder.memberMobileSnapshot).toBe(seed.member.mobile)
      expect(Number(saleOrder.paidAmount)).toBe(35)
      expect(String(saleOrder.remark || '')).toContain('基于总价再次优惠2.00元')
      expect(saleOrder.items).toHaveLength(1)
      expect(saleOrder.items[0].productNameSnapshot).toBe(seed.productName)
      expect(Number(saleOrder.items[0].actualPrice)).toBe(18.5)
      expect(Number(saleOrder.items[0].count)).toBe(2)

      const updatedProduct = await api.getProduct(productId)
      expect(Number(updatedProduct.stockCount)).toBe(1)
      const updatedMember = await api.getMember(memberId)
      expect(Number(updatedMember.point)).toBe(Number(seed.member.point || 0) + Number(saleOrder.givePoint || 0))
      const pointRecords = await api.getMemberPointRecordPage({ pageNo: 1, pageSize: 10, memberId })
      const pointRecord = pointRecords.list.find((item) => item.bizNo === saleOrder.no)
      expect(pointRecord).toBeTruthy()
      expect(Number(pointRecord.paidAmount)).toBe(35)
      expect(Number(pointRecord.pointDelta)).toBe(Number(saleOrder.givePoint || 0))
      return saleOrder
    })

    await test.step('校验仪表盘可看到订单和库存预警商品', async () => {
      const activeOrders = await api.getDashboardActiveSaleOrderPage({ pageNo: 1, pageSize: 10, no: order.no, ...monthParams() })
      expect(activeOrders.list.some((item) => item.no === order.no)).toBeTruthy()
      const warningProducts = await api.getDashboardWarningProductPage({ pageNo: 1, pageSize: 10, name: seed.productName })
      expect(warningProducts.list.some((item) => item.id === productId)).toBeTruthy()
      await assertDashboardShowsOrder(page, order.no, seed.productName, true)
    })
  } finally {
    await attachCleanup(testInfo, cleanupItems, '老会员结算用例无需额外清理')
  }
})

defineShopCase(caseById.get('SHOP-CART-003'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let orderId
  let productId
  let categoryId
  let memberId

  try {
    const seed = await test.step('准备新会员结算商品', async () => {
      const created = await createCategoryAndProduct(api, '新会员结算', {
        salePrice: 13.8,
        stockCount: 5,
        warningStockCount: 1
      })
      categoryId = created.categoryId
      productId = created.productId
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      return created
    })
    const newMemberName = uniqueName('E2E新会员')
    const newMemberMobile = mobile()

    orderId = await test.step('通过购物车录入新会员并结算', async () => {
      await addProductToCart(page, seed.productName, 1, 12.3)
      await chooseNewMember(page, newMemberName, newMemberMobile)
      return await submitCheckout(page)
    })
    cleanupItems.push({
      label: `出售订单 ${orderId}`,
      action: () => api.cancelSaleOrder({ id: orderId, cancelReason: 'E2E 自动清理取消订单' })
    })

    const order = await test.step('校验新会员创建、订单快照和库存扣减', async () => {
      const memberPage = await api.getMemberPage({ pageNo: 1, pageSize: 10, keyword: newMemberMobile })
      const createdMember = memberPage.list.find((item) => item.mobile === newMemberMobile)
      expect(createdMember).toBeTruthy()
      memberId = createdMember.id
      cleanupItems.push({ label: `会员 ${memberId}`, action: () => api.deleteMember(memberId) })

      const saleOrder = await api.getSaleOrder(orderId)
      expect(saleOrder.memberNameSnapshot).toBe(newMemberName)
      expect(saleOrder.memberMobileSnapshot).toBe(newMemberMobile)
      expect(Number(saleOrder.paidAmount)).toBe(12.3)
      expect(Number(saleOrder.items[0].count)).toBe(1)
      const updatedProduct = await api.getProduct(productId)
      expect(Number(updatedProduct.stockCount)).toBe(4)
      return saleOrder
    })

    await test.step('校验仪表盘出售记录包含新会员订单', async () => {
      const activeOrders = await api.getDashboardActiveSaleOrderPage({ pageNo: 1, pageSize: 10, no: order.no, ...monthParams() })
      expect(activeOrders.list.some((item) => item.no === order.no && item.memberMobileSnapshot === newMemberMobile)).toBeTruthy()
      await assertDashboardShowsOrder(page, order.no, seed.productName)
    })
  } finally {
    await attachCleanup(testInfo, cleanupItems, '新会员结算用例无需额外清理')
  }
})

defineShopCase(caseById.get('SHOP-CART-004'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let orderId
  let productId
  let categoryId

  try {
    const seed = await test.step('准备无会员结算商品', async () => {
      const created = await createCategoryAndProduct(api, '无会员结算', {
        salePrice: 9.9,
        stockCount: 4,
        warningStockCount: 1
      })
      categoryId = created.categoryId
      productId = created.productId
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      return created
    })

    orderId = await test.step('通过购物车选择无会员并结算', async () => {
      await addProductToCart(page, seed.productName, 1, 9.9)
      await chooseNoMember(page)
      return await submitCheckout(page)
    })
    cleanupItems.push({
      label: `出售订单 ${orderId}`,
      action: () => api.cancelSaleOrder({ id: orderId, cancelReason: 'E2E 自动清理取消订单' })
    })

    const order = await test.step('校验无会员订单、积分和库存', async () => {
      const saleOrder = await api.getSaleOrder(orderId)
      expect(saleOrder.memberNameSnapshot || '').toBe('')
      expect(saleOrder.memberMobileSnapshot || '').toBe('')
      expect(Number(saleOrder.givePoint || 0)).toBe(0)
      expect(Number(saleOrder.paidAmount)).toBe(9.9)
      const updatedProduct = await api.getProduct(productId)
      expect(Number(updatedProduct.stockCount)).toBe(3)
      return saleOrder
    })

    await test.step('校验仪表盘出售记录显示无会员订单', async () => {
      const activeOrders = await api.getDashboardActiveSaleOrderPage({ pageNo: 1, pageSize: 10, no: order.no, ...monthParams() })
      expect(activeOrders.list.some((item) => item.no === order.no && !item.memberId)).toBeTruthy()
      await assertDashboardShowsOrder(page, order.no, seed.productName)
    })
  } finally {
    await attachCleanup(testInfo, cleanupItems, '无会员结算用例无需额外清理')
  }
})

defineShopCase(caseById.get('SHOP-CART-005'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let originalSetting
  let order1Id
  let order2Id
  let order1Canceled = false
  let order2Canceled = false
  let productId
  let categoryId
  let memberId

  try {
    const seed = await test.step('准备商品、会员并保存原始积分设置', async () => {
      originalSetting = await api.getSetting()
      await api.updateSetting({
        warningStockCount: originalSetting.warningStockCount ?? 10,
        pointRuleName: 'E2E积分规则A',
        rate: 2,
        roundingMode: 10,
        remark: 'E2E 旧积分规则'
      })
      const created = await createCategoryAndProduct(api, '积分规则', {
        salePrice: 10,
        stockCount: 10,
        warningStockCount: 1
      })
      categoryId = created.categoryId
      productId = created.productId
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      memberId = await api.createMember({
        name: uniqueName('E2E积分会员'),
        mobile: mobile(),
        status: ENABLED,
        remark: 'E2E 积分规则变更'
      })
      cleanupItems.push({ label: `会员 ${memberId}`, action: () => api.deleteMember(memberId) })
      return created
    })

    const order1 = await test.step('按旧积分规则结算并校验积分', async () => {
      order1Id = await api.createSaleOrder({
        memberId,
        remark: 'E2E 旧积分规则结算',
        items: [{ productId, count: 1, actualPrice: 8.5 }]
      })
      cleanupItems.push({
        label: `旧规则出售订单 ${order1Id}`,
        action: () => api.cancelSaleOrder({ id: order1Id, cancelReason: 'E2E 自动清理取消订单' })
      })
      const order = await api.getSaleOrder(order1Id)
      expect(Number(order.givePoint)).toBe(17)
      const snapshot = parseRuleSnapshot(order.pointRuleSnapshot)
      expect(Number(snapshot.rate)).toBe(2)
      expect(Number(snapshot.roundingMode)).toBe(10)
      const member = await api.getMember(memberId)
      expect(Number(member.point)).toBe(17)
      return order
    })

    const order2 = await test.step('修改积分规则后再次结算，校验使用新规则', async () => {
      await api.updateSetting({
        warningStockCount: originalSetting.warningStockCount ?? 10,
        pointRuleName: 'E2E积分规则B',
        rate: 3,
        roundingMode: 20,
        remark: 'E2E 新积分规则'
      })
      order2Id = await api.createSaleOrder({
        memberId,
        remark: 'E2E 新积分规则结算',
        items: [{ productId, count: 1, actualPrice: 8.5 }]
      })
      cleanupItems.push({
        label: `新规则出售订单 ${order2Id}`,
        action: () => api.cancelSaleOrder({ id: order2Id, cancelReason: 'E2E 自动清理取消订单' })
      })
      const order = await api.getSaleOrder(order2Id)
      expect(Number(order.givePoint)).toBe(26)
      const snapshot = parseRuleSnapshot(order.pointRuleSnapshot)
      expect(Number(snapshot.rate)).toBe(3)
      expect(Number(snapshot.roundingMode)).toBe(20)
      expect(Number(parseRuleSnapshot(order1.pointRuleSnapshot).rate)).toBe(2)
      const member = await api.getMember(memberId)
      expect(Number(member.point)).toBe(43)
      return order
    })

    await test.step('取消旧规则订单后积分应扣回对应数量并产生取消记录', async () => {
      await api.cancelSaleOrder({ id: order1Id, cancelReason: 'E2E 校验旧规则取消扣积分' })
      order1Canceled = true
      const member = await api.getMember(memberId)
      expect(Number(member.point)).toBe(26)
      const records = await api.getMemberPointRecordPage({ pageNo: 1, pageSize: 50, memberId })
      expect(records.list.some((item) => item.bizNo === order1.no && Number(item.pointDelta) === 17)).toBeTruthy()
      expect(records.list.some((item) => item.bizNo === order1.no && Number(item.pointDelta) === -17)).toBeTruthy()
    })

    await test.step('取消新规则订单后积分应回到 0 且库存恢复', async () => {
      await api.cancelSaleOrder({ id: order2Id, cancelReason: 'E2E 校验新规则取消扣积分' })
      order2Canceled = true
      const member = await api.getMember(memberId)
      expect(Number(member.point)).toBe(0)
      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(Number(seed.product.stockCount))
      const records = await api.getMemberPointRecordPage({ pageNo: 1, pageSize: 50, memberId })
      expect(records.list.some((item) => item.bizNo === order2.no && Number(item.pointDelta) === 26)).toBeTruthy()
      expect(records.list.some((item) => item.bizNo === order2.no && Number(item.pointDelta) === -26)).toBeTruthy()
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
    cleanupItems.splice(
      0,
      cleanupItems.length,
      ...cleanupItems.filter((item) => {
        if (order1Canceled && item.label === `旧规则出售订单 ${order1Id}`) return false
        if (order2Canceled && item.label === `新规则出售订单 ${order2Id}`) return false
        return true
      })
    )
    await attachCleanup(testInfo, cleanupItems, '积分规则变更用例无需额外清理')
  }
})

defineShopCase(caseById.get('SHOP-CART-006'), async (page) => {
  const api = createShopApi(page)

  await test.step('空商品明细结算应被后端拦截且不生成订单', async () => {
    const beforePage = await api.getSaleOrderPage({ pageNo: 1, pageSize: 1 })
    const failed = await api.createSaleOrderRaw({
      remark: 'E2E empty cart checkout should fail',
      items: []
    })
    expect(failed.ok).toBeFalsy()
    expect(String(failed.msg || '')).toContain('明细')

    const afterPage = await api.getSaleOrderPage({ pageNo: 1, pageSize: 1 })
    expect(Number(afterPage.total)).toBe(Number(beforePage.total))
  })
})

defineShopCase(caseById.get('SHOP-CART-007'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let categoryId
  let productAId
  let productBId
  let orderId
  let orderCanceled = false

  try {
    const seed = await test.step('准备两个可出售商品', async () => {
      const categoryName = uniqueName('E2E多商品结算分类')
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 45,
        status: ENABLED,
        remark: 'E2E 多商品结算分类'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })

      const productAName = uniqueName('E2E多商品A')
      const productBName = uniqueName('E2E多商品B')
      productAId = await api.createProduct({
        name: productAName,
        categoryId,
        salePrice: 50,
        stockCount: 6,
        warningStockCount: 1,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 多商品结算 A'
      })
      cleanupItems.push({ label: `商品 ${productAId}`, action: () => api.deleteProduct(productAId) })
      productBId = await api.createProduct({
        name: productBName,
        categoryId,
        salePrice: 100,
        stockCount: 8,
        warningStockCount: 1,
        status: ENABLED,
        sort: 2,
        remark: 'E2E 多商品结算 B'
      })
      cleanupItems.push({ label: `商品 ${productBId}`, action: () => api.deleteProduct(productBId) })
      return { productAName, productBName, productAStock: 6, productBStock: 8 }
    })

    const order = await test.step('创建包含两个商品且手改实付合计的出售订单并校验明细快照', async () => {
      orderId = await api.createSaleOrder({
        paidAmount: 100,
        paidAdjustmentReason: 'E2E 多商品接口改价原因',
        remark: 'E2E 多商品一次结算；基于总价再次优惠80.00元',
        items: [
          { productId: productAId, count: 2, actualPrice: 40 },
          { productId: productBId, count: 2, actualPrice: 50 }
        ]
      })
      cleanupItems.push({
        label: `出售订单 ${orderId}`,
        action: () => api.cancelSaleOrder({ id: orderId, cancelReason: 'E2E 自动清理多商品订单' })
      })

      const saleOrder = await api.getSaleOrder(orderId)
      expect(Number(saleOrder.totalAmount)).toBe(300)
      expect(Number(saleOrder.paidAmount)).toBe(100)
      expect(Number(saleOrder.paidAdjustmentAmount)).toBe(80)
      expect(saleOrder.paidAdjustmentReason).toBe('E2E 多商品接口改价原因')
      expect(String(saleOrder.remark || '')).toContain('基于总价再次优惠80.00元')
      expect(saleOrder.items).toHaveLength(2)
      const itemA = saleOrder.items.find((item) => item.productId === productAId)
      const itemB = saleOrder.items.find((item) => item.productId === productBId)
      expect(itemA).toBeTruthy()
      expect(itemB).toBeTruthy()
      expect(itemA.productNameSnapshot).toBe(seed.productAName)
      expect(itemB.productNameSnapshot).toBe(seed.productBName)
      expect(Number(itemA.count)).toBe(2)
      expect(Number(itemA.actualPrice)).toBe(40)
      expect(Number(itemB.count)).toBe(2)
      expect(Number(itemB.actualPrice)).toBe(50)
      const itemDiscountTotal =
        (Number(itemA.salePriceSnapshot) - Number(itemA.actualPrice)) * Number(itemA.count) +
        (Number(itemB.salePriceSnapshot) - Number(itemB.actualPrice)) * Number(itemB.count)
      const linePaidTotal = Number(itemA.actualPrice) * Number(itemA.count) + Number(itemB.actualPrice) * Number(itemB.count)
      const finalPaidDiscount = linePaidTotal - Number(saleOrder.paidAmount)
      expect(itemDiscountTotal + finalPaidDiscount).toBe(200)
      return saleOrder
    })

    await test.step('校验两个商品库存分别扣减且仪表盘可见订单', async () => {
      const productA = await api.getProduct(productAId)
      const productB = await api.getProduct(productBId)
      expect(Number(productA.stockCount)).toBe(seed.productAStock - 2)
      expect(Number(productB.stockCount)).toBe(seed.productBStock - 2)
      const activeOrders = await api.getDashboardActiveSaleOrderPage({ pageNo: 1, pageSize: 10, no: order.no, ...monthParams() })
      expect(activeOrders.list.some((item) => item.no === order.no)).toBeTruthy()
    })

    await test.step('取消多商品订单后两个商品库存都应恢复', async () => {
      await api.cancelSaleOrder({ id: orderId, cancelReason: 'E2E 校验多商品订单取消回退' })
      orderCanceled = true
      const productA = await api.getProduct(productAId)
      const productB = await api.getProduct(productBId)
      expect(Number(productA.stockCount)).toBe(seed.productAStock)
      expect(Number(productB.stockCount)).toBe(seed.productBStock)
      const activeOrders = await api.getDashboardActiveSaleOrderPage({ pageNo: 1, pageSize: 10, no: order.no, ...monthParams() })
      expect(activeOrders.list.some((item) => item.no === order.no)).toBeFalsy()
    })
  } finally {
    cleanupItems.splice(
      0,
      cleanupItems.length,
      ...cleanupItems.filter((item) => {
        if (orderCanceled && item.label === `出售订单 ${orderId}`) return false
        return true
      })
    )
    await attachCleanup(testInfo, cleanupItems, '多商品结算用例无额外清理')
  }
})

defineShopCase(caseById.get('SHOP-CART-008'), async (page, testInfo) => {
  testInfo.setTimeout(90000)
  const api = createShopApi(page)
  const cleanupItems = []
  let originalSetting
  let orderId

  try {
    const seed = await test.step('准备确定性积分规则、商品和老会员', async () => {
      originalSetting = await api.getSetting()
      await api.updateSetting({
        warningStockCount: originalSetting.warningStockCount ?? 10,
        pointRuleName: 'E2E跨页面积分规则',
        rate: 2,
        roundingMode: 10,
        remark: 'E2E 跨页面结算积分规则'
      })

      const created = await createCategoryAndProduct(api, '跨页面结算', {
        salePrice: 12,
        stockCount: 6,
        warningStockCount: 1
      })
      cleanupItems.push({ label: `分类 ${created.categoryId}`, action: () => api.deleteCategory(created.categoryId) })
      cleanupItems.push({ label: `商品 ${created.productId}`, action: () => api.deleteProduct(created.productId) })

      const memberId = await api.createMember({
        name: uniqueName('E2E跨页面会员'),
        mobile: mobile(),
        status: ENABLED,
        remark: 'E2E 跨页面结算会员'
      })
      cleanupItems.push({ label: `会员 ${memberId}`, action: () => api.deleteMember(memberId) })
      return { ...created, memberId, member: await api.getMember(memberId) }
    })

    orderId = await test.step('通过购物车完成老会员结算', async () => {
      await addProductToCart(page, seed.productName, 2, 10)
      await chooseOldMember(page, seed.member.name)
      return await submitCheckout(page)
    })
    cleanupItems.push({
      label: `出售订单 ${orderId}`,
      action: () => api.cancelSaleOrder({ id: orderId, cancelReason: 'E2E 自动清理跨页面订单' })
    })

    const order = await test.step('通过接口确认结算后的关键业务数值', async () => {
      const saleOrder = await api.getSaleOrder(orderId)
      expect(Number(saleOrder.paidAmount)).toBe(20)
      expect(Number(saleOrder.givePoint)).toBe(40)
      const product = await api.getProduct(seed.productId)
      expect(Number(product.stockCount)).toBe(4)
      const member = await api.getMember(seed.memberId)
      expect(Number(member.point)).toBe(Number(seed.member.point || 0) + 40)
      return saleOrder
    })

    await test.step('跨页面观察商品库存、出售记录、会员积分和积分流水', async () => {
      const expectedMemberPoint = Number(seed.member.point || 0) + Number(order.givePoint || 0)
      await assertProductPageStock(page, seed.productName, 4)
      await assertSaleOrderPage(page, order, 20, order.givePoint)
      await assertMemberPagePoint(page, seed.member.mobile, expectedMemberPoint)
      await assertPointRecordPage(page, order, order.givePoint, 20)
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
    await attachCleanup(testInfo, cleanupItems, '跨页面结算展示用例无额外清理')
  }
})
