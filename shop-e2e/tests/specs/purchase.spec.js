const {
  cleanupShopData,
  createShopApi,
  defineShopCase,
  expect,
  gotoShopPage,
  setupShopTest,
  test,
  uniqueName,
  unlockSensitiveAccess
} = require('../shared/shop-test-helper.cjs')
const cases = require('../cases/purchase.json')

setupShopTest()

const caseById = new Map(cases.map((item) => [item.id, item]))
const ENABLED = 0
const DISABLED = 1
const UNPAID = 10
const PAID = 20
const CANCELED = 30
const SUCCESS_CODES = new Set([0, 200])
const API_BASE_URL = process.env.E2E_API_BASE_URL || 'http://127.0.0.1:48080/admin-api'
const TENANT_NAME = process.env.E2E_TENANT_NAME || '\u828b\u9053\u6e90\u7801'
const TEMP_USER_PASSWORD = 'E2Epwd2026'
const SHOP_ROOT_MENU_ID = 800000
const SHOP_DASHBOARD_MENU_ID = 800001
const SHOP_PURCHASE_MENU_IDS = new Set([800030, 800031, 800032])
const SHOP_PURCHASE_PERMISSIONS = [
  'shop:purchase-order:query',
  'shop:purchase-order:create',
  'shop:purchase-order:cancel',
  'shop:purchase-payment:query',
  'shop:purchase-payment:create',
  'shop:purchase-payment:update',
  'shop:purchase-payment:delete',
  'shop:supplier:query',
  'shop:supplier:create',
  'shop:supplier:update',
  'shop:supplier:delete'
]

const pageMap = {
  'SHOP-PURCHASE-001': {
    title: '进货记录',
    path: '/shop/purchase/order',
    columnHeaders: ['进货单号', '供应商', '总金额'],
    action: '新增进货'
  },
  'SHOP-PURCHASE-002': {
    title: '供应商管理',
    path: '/shop/purchase/supplier',
    columnHeaders: ['供应商', '负责人姓名', '电话'],
    action: '新增'
  }
}

const money = (value) => Number(value)
const expectMoney = (value, expected) => expect(money(value)).toBeCloseTo(expected, 2)

const appendApiParams = (targetUrl, params = {}) => {
  for (const [key, value] of Object.entries(params)) {
    if (value === undefined || value === null || value === '') continue
    if (Array.isArray(value)) {
      for (const item of value) {
        targetUrl.searchParams.append(key, item)
      }
      continue
    }
    targetUrl.searchParams.set(key, String(value))
  }
}

const directApiRequest = async (page, method, apiPath, options = {}) => {
  const path = apiPath.startsWith('/') ? apiPath.slice(1) : apiPath
  const targetUrl = new URL(path, `${API_BASE_URL.replace(/\/$/, '')}/`)
  appendApiParams(targetUrl, options.params)
  const headers = {
    ...(options.headers || {})
  }
  if (options.token) {
    headers.Authorization = `Bearer ${options.token}`
  }
  if (options.tenantId) {
    headers['tenant-id'] = String(options.tenantId)
  }
  if (options.sensitive) {
    headers['X-Shop-Sensitive-Password'] = process.env.E2E_SHOP_SENSITIVE_PASSWORD || ''
  }
  headers['Content-Type'] = 'application/json'
  const response = await page.request.fetch(targetUrl.toString(), {
    method,
    headers,
    data: options.data
  })
  const responseText = await response.text()
  const body = responseText ? JSON.parse(responseText) : undefined
  return {
    ok: response.ok() && (!body || body.code == null || SUCCESS_CODES.has(Number(body.code))),
    status: response.status(),
    body,
    data: body?.data,
    msg: body?.msg,
    code: body?.code
  }
}

const loginByApi = async (page, tenantId, loginUsername, loginPassword) => {
  const loginResult = await directApiRequest(page, 'POST', '/system/auth/login', {
    tenantId,
    data: {
      username: loginUsername,
      password: loginPassword
    }
  })
  expect(loginResult.ok, loginResult.msg || JSON.stringify(loginResult.body)).toBeTruthy()
  return loginResult.data
}

const getPermissionInfoByToken = async (page, tenantId, accessToken) => {
  const permissionResult = await directApiRequest(page, 'GET', '/system/auth/get-permission-info', {
    tenantId,
    token: accessToken
  })
  expect(permissionResult.ok, permissionResult.msg || JSON.stringify(permissionResult.body)).toBeTruthy()
  return permissionResult.data
}

const findMenuIds = (menus = []) => {
  const ids = []
  for (const menu of menus) {
    ids.push(Number(menu.id))
    ids.push(...findMenuIds(menu.children || []))
  }
  return ids
}

const attachCleanup = async (testInfo, cleanupItems, emptyText) => {
  const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : [emptyText]
  await testInfo.attach('cleanup-results.txt', {
    body: cleanupResults.join('\n'),
    contentType: 'text/plain'
  })
}

const insertBeforeCleanupLabel = (cleanupItems, beforeLabel, item) => {
  const index = cleanupItems.findIndex((cleanupItem) => cleanupItem.label === beforeLabel)
  cleanupItems.splice(index >= 0 ? index : cleanupItems.length, 0, item)
}

const createSupplier = async (api, scenario) => {
  const name = uniqueName(`E2E${scenario}供应商`)
  const id = await api.createSupplier({
    name,
    contactName: `${scenario}负责人`,
    phone: `13${`${Date.now()}`.slice(-9)}`,
    address: `${scenario}测试地址`,
    status: ENABLED,
    remark: `E2E ${scenario} 供应商`
  })
  return { id, name, supplier: await api.getSupplier(id) }
}

const createCategory = async (api, scenario) => {
  const name = uniqueName(`E2E${scenario}分类`)
  const id = await api.createCategory({
    name,
    parentId: 0,
    sort: 71,
    status: ENABLED,
    remark: `E2E ${scenario} 分类`
  })
  return { id, name }
}

for (const item of cases.filter((caseItem) => pageMap[caseItem.id])) {
  defineShopCase(item, async (page) => {
    const pageInfo = pageMap[item.id]
    await test.step(`打开${pageInfo.title}页并输入访问密码`, async () => {
      await gotoShopPage(page, pageInfo.path)
      await unlockSensitiveAccess(page)
    })

    await test.step(`确认${pageInfo.title}页解锁成功`, async () => {
      for (const text of pageInfo.columnHeaders) {
        await expect(page.getByRole('columnheader', { name: text, exact: true }).first()).toBeVisible()
      }
      await expect(page.getByRole('button', { name: '搜索' }).first()).toBeVisible()
      await expect(page.getByRole('button', { name: pageInfo.action }).first()).toBeVisible()
    })
  })
}

defineShopCase(caseById.get('SHOP-PURCHASE-003'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let supplierId
  let categoryId
  let productId
  let orderId
  let paymentId
  let paymentDeleted = false
  let orderCanceled = false

  try {
    const seed = await test.step('准备供应商、分类和已有商品', async () => {
      const supplier = await createSupplier(api, '已有商品进货')
      supplierId = supplier.id
      cleanupItems.push({ label: `供应商 ${supplierId}`, action: () => api.deleteSupplier(supplierId) })

      const category = await createCategory(api, '已有商品进货')
      categoryId = category.id
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })

      const productName = uniqueName('E2E已有进货商品')
      productId = await api.createProduct({
        name: productName,
        categoryId,
        salePrice: 30,
        stockCount: 3,
        warningStockCount: 1,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 已有商品进货'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      return { supplier, category, productName, initialStock: 3 }
    })

    await test.step('新增进货单后应增加库存、供应商进货总额和欠款', async () => {
      orderId = await api.createPurchaseOrder({
        supplierId,
        paidAmount: 20,
        items: [{ productId, purchasePrice: 10, count: 5 }],
        remark: 'E2E 已有商品进货'
      })
      cleanupItems.push({
        label: `进货单 ${orderId}`,
        action: () => api.cancelPurchaseOrder({ id: orderId, cancelReason: 'E2E 自动清理取消进货单' })
      })

      const order = await api.getPurchaseOrder(orderId)
      expect(order.supplierNameSnapshot).toBe(seed.supplier.name)
      expect(order.status).toBe(UNPAID)
      expectMoney(order.totalAmount, 50)
      expectMoney(order.paidAmount, 20)
      expectMoney(order.debtAmount, 30)
      expect(order.items).toHaveLength(1)
      expect(order.items[0].productId).toBe(productId)
      expect(order.items[0].productNameSnapshot).toBe(seed.productName)
      expectMoney(order.items[0].purchasePrice, 10)
      expect(Number(order.items[0].count)).toBe(5)

      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(seed.initialStock + 5)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.totalPurchaseAmount, 50)
      expectMoney(supplier.debtAmount, 30)
      const initialPayments = await api.getPurchasePaymentPage({ pageNo: 1, pageSize: 10, purchaseOrderId: orderId })
      expect(initialPayments.list.some((item) => money(item.amount) === 20 && item.remark === '进货首付款')).toBeTruthy()
    })

    await test.step('新增还款后订单已付和供应商欠款应同步变化', async () => {
      paymentId = await api.createPurchasePayment({
        purchaseOrderId: orderId,
        amount: 10,
        paymentMethod: 10,
        remark: 'E2E 第一次还款'
      })
      const order = await api.getPurchaseOrder(orderId)
      expect(order.status).toBe(UNPAID)
      expectMoney(order.paidAmount, 30)
      expectMoney(order.debtAmount, 20)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.totalPurchaseAmount, 50)
      expectMoney(supplier.debtAmount, 20)
    })

    await test.step('编辑还款金额后订单和供应商欠款按差额更新', async () => {
      await api.updatePurchasePayment({
        id: paymentId,
        amount: 15,
        paymentMethod: 20,
        remark: 'E2E 编辑还款为 15'
      })
      const order = await api.getPurchaseOrder(orderId)
      expect(order.status).toBe(UNPAID)
      expectMoney(order.paidAmount, 35)
      expectMoney(order.debtAmount, 15)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.debtAmount, 15)
      const payments = await api.getPurchasePaymentPage({ pageNo: 1, pageSize: 10, purchaseOrderId: orderId })
      const payment = payments.list.find((item) => item.id === paymentId)
      expect(payment).toBeTruthy()
      expectMoney(payment.amount, 15)
      expect(payment.paymentMethod).toBe(20)
    })

    await test.step('删除还款记录后应恢复订单欠款和供应商欠款', async () => {
      await api.deletePurchasePayment(paymentId)
      paymentDeleted = true
      const order = await api.getPurchaseOrder(orderId)
      expect(order.status).toBe(UNPAID)
      expectMoney(order.paidAmount, 20)
      expectMoney(order.debtAmount, 30)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.debtAmount, 30)
      const payments = await api.getPurchasePaymentPage({ pageNo: 1, pageSize: 10, purchaseOrderId: orderId })
      expect(payments.list.some((item) => item.id === paymentId)).toBeFalsy()
    })

    await test.step('补齐尾款后订单已结清，取消进货单后库存和供应商数据回退', async () => {
      await api.createPurchasePayment({
        purchaseOrderId: orderId,
        amount: 30,
        paymentMethod: 30,
        remark: 'E2E 补齐尾款'
      })
      let order = await api.getPurchaseOrder(orderId)
      expect(order.status).toBe(PAID)
      expectMoney(order.paidAmount, 50)
      expectMoney(order.debtAmount, 0)
      let supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.debtAmount, 0)

      await api.cancelPurchaseOrder({ id: orderId, cancelReason: 'E2E 校验取消进货回退' })
      orderCanceled = true
      order = await api.getPurchaseOrder(orderId)
      expect(order.status).toBe(CANCELED)
      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(seed.initialStock)
      supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.totalPurchaseAmount, 0)
      expectMoney(supplier.debtAmount, 0)
    })
  } finally {
    cleanupItems.splice(
      0,
      cleanupItems.length,
      ...cleanupItems.filter((item) => {
        if (orderCanceled && item.label === `进货单 ${orderId}`) return false
        if (paymentDeleted && item.label === `还款记录 ${paymentId}`) return false
        return true
      })
    )
    await attachCleanup(testInfo, cleanupItems, '已有商品进货联动用例无需额外清理')
  }
})

defineShopCase(caseById.get('SHOP-PURCHASE-010'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const suffix = `${Date.now()}${Math.random().toString(36).slice(2, 6)}`
  const roleCode = `e2e_shop_rbac_${suffix}`
  const userName = `e2erbac${suffix}`.slice(0, 30)
  let roleId
  let userId

  try {
    const tenantId = await test.step('Create a role without purchase and supplier menus', async () => {
      const id = await api.get('/system/tenant/get-id-by-name', { name: TENANT_NAME })
      roleId = await api.post('/system/role/create', {
        name: `E2E Shop RBAC ${suffix}`.slice(0, 30),
        code: roleCode,
        sort: 99,
        status: ENABLED,
        remark: 'E2E role without purchase and supplier permissions'
      })
      cleanupItems.push({ label: `role ${roleId}`, action: () => api.delete('/system/role/delete', { id: roleId }) })
      await api.post('/system/permission/assign-role-menu', {
        roleId,
        menuIds: [SHOP_ROOT_MENU_ID, SHOP_DASHBOARD_MENU_ID]
      })
      return id
    })

    await test.step('Create a temporary user and assign the limited role', async () => {
      userId = await api.post('/system/user/create', {
        username: userName,
        nickname: `E2E RBAC ${suffix}`.slice(0, 30),
        password: TEMP_USER_PASSWORD,
        remark: 'E2E user without purchase and supplier permissions'
      })
      cleanupItems.push({ label: `user ${userId}`, action: () => api.delete('/system/user/delete', { id: userId }) })
      await api.post('/system/permission/assign-user-role', {
        userId,
        roleIds: [roleId]
      })
    })

    const token = await test.step('Login as the limited user and verify role-derived menus', async () => {
      const loginToken = await loginByApi(page, tenantId, userName, TEMP_USER_PASSWORD)
      const permissionInfo = await getPermissionInfoByToken(page, tenantId, loginToken.accessToken)
      const menuIds = new Set(findMenuIds(permissionInfo.menus || []))
      const permissions = new Set(permissionInfo.permissions || [])
      expect(menuIds.has(SHOP_DASHBOARD_MENU_ID)).toBeTruthy()
      for (const menuId of SHOP_PURCHASE_MENU_IDS) {
        expect(menuIds.has(menuId)).toBeFalsy()
      }
      for (const permission of SHOP_PURCHASE_PERMISSIONS) {
        expect(permissions.has(permission)).toBeFalsy()
      }
      return loginToken
    })

    await test.step('Correct sensitive password must not bypass missing role permission', async () => {
      const supplierPage = await directApiRequest(page, 'GET', '/shop/supplier/page', {
        tenantId,
        token: token.accessToken,
        sensitive: true,
        params: { pageNo: 1, pageSize: 1 }
      })
      expect(supplierPage.ok).toBeFalsy()
      expect(Number(supplierPage.code || supplierPage.status)).not.toBe(0)
    })
  } finally {
    await attachCleanup(testInfo, cleanupItems, 'RBAC sensitive access case has no extra cleanup')
  }
})

defineShopCase(caseById.get('SHOP-PURCHASE-004'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let supplierId
  let categoryId
  let productId
  let newProductName
  let orderId
  let orderCanceled = false

  try {
    const seed = await test.step('准备供应商和新商品分类', async () => {
      const supplier = await createSupplier(api, '新商品进货')
      supplierId = supplier.id
      cleanupItems.push({ label: `供应商 ${supplierId}`, action: () => api.deleteSupplier(supplierId) })

      const category = await createCategory(api, '新商品进货')
      categoryId = category.id
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      newProductName = uniqueName('E2E进货新商品')
      return { supplier, category, productName: newProductName }
    })

    await test.step('进货单直接创建新商品并入库', async () => {
      orderId = await api.createPurchaseOrder({
        supplierId,
        paidAmount: 0,
        items: [
          {
            newProductName: seed.productName,
            newProductCategoryId: categoryId,
            newProductSalePrice: 16.8,
            purchasePrice: 7,
            count: 6
          }
        ],
        remark: 'E2E 进货单创建新商品'
      })
      cleanupItems.push({
        label: `进货单 ${orderId}`,
        action: () => api.cancelPurchaseOrder({ id: orderId, cancelReason: 'E2E 自动清理取消进货单' })
      })

      const order = await api.getPurchaseOrder(orderId)
      expect(order.items).toHaveLength(1)
      productId = order.items[0].productId
      insertBeforeCleanupLabel(cleanupItems, `进货单 ${orderId}`, {
        label: `商品 ${productId}`,
        action: () => api.deleteProduct(productId)
      })
      const product = await api.getProduct(productId)
      expect(product.name).toBe(seed.productName)
      expect(Number(product.categoryId)).toBe(categoryId)
      expectMoney(product.salePrice, 16.8)
      expect(Number(product.stockCount)).toBe(6)
      expect(order.status).toBe(UNPAID)
      expectMoney(order.totalAmount, 42)
      expectMoney(order.paidAmount, 0)
      expectMoney(order.debtAmount, 42)
      expect(order.items).toHaveLength(1)
      expect(order.items[0].productId).toBe(productId)
      expect(order.items[0].productNameSnapshot).toBe(seed.productName)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.totalPurchaseAmount, 42)
      expectMoney(supplier.debtAmount, 42)
    })

    await test.step('取消新商品进货单后库存回退但商品档案仍可追溯', async () => {
      await api.cancelPurchaseOrder({ id: orderId, cancelReason: 'E2E 校验新商品进货取消' })
      orderCanceled = true
      const order = await api.getPurchaseOrder(orderId)
      expect(order.status).toBe(CANCELED)
      const product = await api.getProduct(productId)
      expect(product.name).toBe(seed.productName)
      expect(Number(product.stockCount)).toBe(0)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.totalPurchaseAmount, 0)
      expectMoney(supplier.debtAmount, 0)
    })
  } finally {
    if (!productId && newProductName) {
      try {
        const productPage = await api.getProductPage({ pageNo: 1, pageSize: 10, name: newProductName })
        const product = productPage.list.find((item) => item.name === newProductName)
        if (product?.id) {
          productId = product.id
          insertBeforeCleanupLabel(cleanupItems, `进货单 ${orderId}`, {
            label: `商品 ${productId}`,
            action: () => api.deleteProduct(productId)
          })
        }
      } catch {}
    }
    cleanupItems.splice(
      0,
      cleanupItems.length,
      ...cleanupItems.filter((item) => {
        if (orderCanceled && item.label === `进货单 ${orderId}`) return false
        return true
      })
    )
    await attachCleanup(testInfo, cleanupItems, '新商品进货用例无需额外清理')
  }
})

defineShopCase(caseById.get('SHOP-PURCHASE-005'), async (page) => {
  const api = createShopApi(page)

  await test.step('供应商接口无敏感密码和错误敏感密码都应被后端拦截', async () => {
    const missingPassword = await api.raw('GET', '/shop/supplier/page', {
      params: { pageNo: 1, pageSize: 1 }
    })
    expect(missingPassword.ok).toBeFalsy()
    expect(String(missingPassword.msg || '')).toContain('敏感数据访问密码错误')

    const wrongPassword = await api.raw('GET', '/shop/supplier/page', {
      params: { pageNo: 1, pageSize: 1 },
      headers: { 'X-Shop-Sensitive-Password': 'wrong-e2e-password' }
    })
    expect(wrongPassword.ok).toBeFalsy()
    expect(String(wrongPassword.msg || '')).toContain('敏感数据访问密码错误')
  })

  await test.step('携带正确敏感密码时供应商接口可正常返回分页数据', async () => {
    const pageData = await api.getSupplierPage({ pageNo: 1, pageSize: 1 })
    expect(pageData).toBeTruthy()
    expect(Array.isArray(pageData.list)).toBeTruthy()
  })

  await test.step('页面离开敏感模块后应清理访问密码并要求重新验证', async () => {
    await page.evaluate(() => window.sessionStorage.removeItem('shop-sensitive-password'))
    await gotoShopPage(page, '/shop/purchase/order')
    await unlockSensitiveAccess(page)
    await expect(page.getByRole('button', { name: '新增进货' }).first()).toBeVisible()
    await expect.poll(() => page.evaluate(() => window.sessionStorage.getItem('shop-sensitive-password'))).toBeTruthy()

    await gotoShopPage(page, '/shop/dashboard')
    await expect.poll(() => page.evaluate(() => window.sessionStorage.getItem('shop-sensitive-password'))).toBeFalsy()

    await gotoShopPage(page, '/shop/purchase/supplier')
    await expect(page.getByText('数据访问验证')).toBeVisible()
  })
})

defineShopCase(caseById.get('SHOP-PURCHASE-006'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let supplierAId
  let supplierBId
  let suppliersDeleted = false

  try {
    const supplierA = await test.step('新增两个供应商', async () => {
      const first = await createSupplier(api, '供应商闭环A')
      supplierAId = first.id
      cleanupItems.push({ label: `供应商 ${supplierAId}`, action: () => api.deleteSupplier(supplierAId) })
      const second = await createSupplier(api, '供应商闭环B')
      supplierBId = second.id
      cleanupItems.push({ label: `供应商 ${supplierBId}`, action: () => api.deleteSupplier(supplierBId) })
      return first
    })

    const updatedName = uniqueName('E2E供应商编辑后')
    await test.step('编辑供应商并按名称搜索确认字段', async () => {
      await api.updateSupplier({
        id: supplierAId,
        name: updatedName,
        contactName: 'E2E编辑负责人',
        phone: `15${`${Date.now()}`.slice(-9)}`,
        address: 'E2E编辑后地址',
        status: ENABLED,
        remark: 'E2E 供应商编辑闭环'
      })
      const supplier = await api.getSupplier(supplierAId)
      expect(supplier.name).toBe(updatedName)
      expect(supplier.contactName).toBe('E2E编辑负责人')
      expect(supplier.address).toBe('E2E编辑后地址')

      const pageData = await api.getSupplierPage({ pageNo: 1, pageSize: 10, name: updatedName })
      const row = pageData.list.find((item) => item.id === supplierAId)
      expect(row).toBeTruthy()
      expect(row.name).toBe(updatedName)
      expect(row.contactName).toBe('E2E编辑负责人')
      expect(row.id).not.toBe(supplierA.id + 999999)
    })

    await test.step('批量删除供应商并确认列表不可见', async () => {
      await api.deleteSupplierList([supplierAId, supplierBId])
      suppliersDeleted = true
      const pageData = await api.getSupplierPage({ pageNo: 1, pageSize: 10, name: updatedName })
      expect(pageData.list.some((item) => item.id === supplierAId || item.id === supplierBId)).toBeFalsy()
    })
  } finally {
    if (suppliersDeleted) {
      cleanupItems.splice(0, cleanupItems.length)
    }
    await attachCleanup(testInfo, cleanupItems, '供应商闭环用例无额外清理')
  }
})

defineShopCase(caseById.get('SHOP-PURCHASE-007'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let supplierId
  let categoryId
  let productId

  try {
    await test.step('准备禁用供应商和商品', async () => {
      const supplierName = uniqueName('E2E禁用供应商')
      supplierId = await api.createSupplier({
        name: supplierName,
        contactName: 'E2E禁用负责人',
        phone: `16${`${Date.now()}`.slice(-9)}`,
        address: 'E2E禁用供应商地址',
        status: DISABLED,
        remark: 'E2E 禁用供应商进货拦截'
      })
      cleanupItems.push({ label: `供应商 ${supplierId}`, action: () => api.deleteSupplier(supplierId) })
      const category = await createCategory(api, '禁用供应商')
      categoryId = category.id
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      productId = await api.createProduct({
        name: uniqueName('E2E禁用供应商商品'),
        categoryId,
        salePrice: 15,
        stockCount: 3,
        warningStockCount: 1,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 禁用供应商商品'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
    })

    await test.step('使用禁用供应商创建进货单应失败且不改库存金额', async () => {
      const failed = await api.createPurchaseOrderRaw({
        supplierId,
        paidAmount: 0,
        items: [{ productId, purchasePrice: 5, count: 2 }],
        remark: 'E2E 禁用供应商进货失败'
      })
      expect(failed.ok).toBeFalsy()
      expect(Number(failed.code)).toBe(1080006001)

      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(3)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.totalPurchaseAmount, 0)
      expectMoney(supplier.debtAmount, 0)
    })
  } finally {
    await attachCleanup(testInfo, cleanupItems, '禁用供应商用例无额外清理')
  }
})

defineShopCase(caseById.get('SHOP-PURCHASE-008'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let supplierId
  let categoryId
  let productId
  let orderId
  let orderCanceled = false

  try {
    await test.step('准备供应商、分类和商品', async () => {
      const supplier = await createSupplier(api, '超额还款')
      supplierId = supplier.id
      cleanupItems.push({ label: `供应商 ${supplierId}`, action: () => api.deleteSupplier(supplierId) })
      const category = await createCategory(api, '超额还款')
      categoryId = category.id
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      productId = await api.createProduct({
        name: uniqueName('E2E超额还款商品'),
        categoryId,
        salePrice: 19,
        stockCount: 4,
        warningStockCount: 1,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 超额还款商品'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
    })

    await test.step('首付款大于进货总额应失败且不入库', async () => {
      const failed = await api.createPurchaseOrderRaw({
        supplierId,
        paidAmount: 21,
        items: [{ productId, purchasePrice: 10, count: 2 }],
        remark: 'E2E 首付款超额失败'
      })
      expect(failed.ok).toBeFalsy()
      expect(Number(failed.code)).toBe(1080007003)
      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(4)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.totalPurchaseAmount, 0)
      expectMoney(supplier.debtAmount, 0)
    })

    await test.step('后续还款超出欠款应失败且订单供应商金额不变', async () => {
      orderId = await api.createPurchaseOrder({
        supplierId,
        paidAmount: 0,
        items: [{ productId, purchasePrice: 10, count: 2 }],
        remark: 'E2E 合法欠款进货单'
      })
      cleanupItems.push({
        label: `进货单 ${orderId}`,
        action: () => api.cancelPurchaseOrder({ id: orderId, cancelReason: 'E2E 自动清理超额还款进货单' })
      })
      const failedPayment = await api.createPurchasePaymentRaw({
        purchaseOrderId: orderId,
        amount: 21,
        paymentMethod: 10,
        remark: 'E2E 超额还款失败'
      })
      expect(failedPayment.ok).toBeFalsy()
      expect(Number(failedPayment.code)).toBe(1080007003)

      const order = await api.getPurchaseOrder(orderId)
      expectMoney(order.paidAmount, 0)
      expectMoney(order.debtAmount, 20)
      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(6)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.totalPurchaseAmount, 20)
      expectMoney(supplier.debtAmount, 20)

      await api.cancelPurchaseOrder({ id: orderId, cancelReason: 'E2E 校验超额还款后取消回退' })
      orderCanceled = true
      const afterCancelProduct = await api.getProduct(productId)
      expect(Number(afterCancelProduct.stockCount)).toBe(4)
    })
  } finally {
    cleanupItems.splice(
      0,
      cleanupItems.length,
      ...cleanupItems.filter((item) => {
        if (orderCanceled && item.label === `进货单 ${orderId}`) return false
        return true
      })
    )
    await attachCleanup(testInfo, cleanupItems, '超额还款用例无额外清理')
  }
})

defineShopCase(caseById.get('SHOP-PURCHASE-009'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let supplierId
  let categoryId
  let productId
  let orderId
  let initialPaymentId
  let orderCanceled = false

  try {
    await test.step('准备一笔带首付款的进货单', async () => {
      const supplier = await createSupplier(api, '取消后拦截')
      supplierId = supplier.id
      cleanupItems.push({ label: `供应商 ${supplierId}`, action: () => api.deleteSupplier(supplierId) })
      const category = await createCategory(api, '取消后拦截')
      categoryId = category.id
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      productId = await api.createProduct({
        name: uniqueName('E2E取消后拦截商品'),
        categoryId,
        salePrice: 22,
        stockCount: 5,
        warningStockCount: 1,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 取消后拦截商品'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      orderId = await api.createPurchaseOrder({
        supplierId,
        paidAmount: 5,
        items: [{ productId, purchasePrice: 10, count: 2 }],
        remark: 'E2E 取消后拦截进货单'
      })
      cleanupItems.push({
        label: `进货单 ${orderId}`,
        action: () => api.cancelPurchaseOrder({ id: orderId, cancelReason: 'E2E 自动清理取消后拦截进货单' })
      })
      const payments = await api.getPurchasePaymentPage({ pageNo: 1, pageSize: 10, purchaseOrderId: orderId })
      const initialPayment = payments.list.find((item) => Number(item.amount) === 5)
      expect(initialPayment).toBeTruthy()
      initialPaymentId = initialPayment.id
    })

    await test.step('取消进货单后库存和供应商金额应回退', async () => {
      await api.cancelPurchaseOrder({ id: orderId, cancelReason: 'E2E 校验取消后拦截' })
      orderCanceled = true
      const order = await api.getPurchaseOrder(orderId)
      expect(order.status).toBe(CANCELED)
      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(5)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.totalPurchaseAmount, 0)
      expectMoney(supplier.debtAmount, 0)
    })

    await test.step('已取消进货单重复取消和还款变更都应失败', async () => {
      const repeatCancel = await api.cancelPurchaseOrderRaw({ id: orderId, cancelReason: 'E2E 重复取消失败' })
      expect(repeatCancel.ok).toBeFalsy()
      expect(Number(repeatCancel.code)).toBe(1080007002)

      const createPayment = await api.createPurchasePaymentRaw({
        purchaseOrderId: orderId,
        amount: 1,
        paymentMethod: 10,
        remark: 'E2E 已取消进货单新增还款失败'
      })
      expect(createPayment.ok).toBeFalsy()
      expect(Number(createPayment.code)).toBe(1080007002)

      const deletePayment = await api.deletePurchasePaymentRaw(initialPaymentId)
      expect(deletePayment.ok).toBeFalsy()
      expect(Number(deletePayment.code)).toBe(1080007002)

      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(5)
      const supplier = await api.getSupplier(supplierId)
      expectMoney(supplier.totalPurchaseAmount, 0)
      expectMoney(supplier.debtAmount, 0)
    })
  } finally {
    cleanupItems.splice(
      0,
      cleanupItems.length,
      ...cleanupItems.filter((item) => {
        if (orderCanceled && item.label === `进货单 ${orderId}`) return false
        return true
      })
    )
    await attachCleanup(testInfo, cleanupItems, '取消后拦截用例无额外清理')
  }
})
