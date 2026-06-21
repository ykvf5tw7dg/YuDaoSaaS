const { expect, test } = require('@playwright/test')

const tenantName = process.env.E2E_TENANT_NAME || '测试'
const username = process.env.E2E_USERNAME || 'admin'
const password = process.env.E2E_PASSWORD || 'admin123'
const sensitivePassword = process.env.E2E_SHOP_SENSITIVE_PASSWORD
const apiBaseUrl = process.env.E2E_API_BASE_URL || 'http://127.0.0.1:48080/admin-api'
const issueMap = new WeakMap()

const successCodes = new Set([0, 200])

const attachConsoleCollector = (page) => {
  const issues = []
  issueMap.set(page, issues)
  page.on('console', (message) => {
    const type = message.type()
    if (type === 'error') {
      issues.push({ type: 'error', text: message.text() })
    }
    if (type === 'warning' || type === 'warn') {
      issues.push({ type: 'warning', text: message.text() })
    }
  })
  page.on('pageerror', (error) => {
    issues.push({ type: 'error', text: error.message })
  })
}

const attachEvidence = async (page, testInfo) => {
  const issues = issueMap.get(page) || []
  await testInfo.attach('console-issues.json', {
    body: JSON.stringify(issues, null, 2),
    contentType: 'application/json'
  })
}

const expectNoConsoleErrors = (page) => {
  const issues = issueMap.get(page) || []
  const errors = issues.filter(
    (issue) => issue.type === 'error' && !issue.text.startsWith('Failed to load resource:')
  )
  expect(errors, errors.map((issue) => issue.text).join('\n')).toEqual([])
}

const login = async (page) => {
  await test.step('打开登录页', async () => {
    await page.goto('/login', { waitUntil: 'domcontentloaded' })
    await expect(page.getByRole('heading', { name: '登录' })).toBeVisible()
  })

  await test.step('使用默认账号登录', async () => {
    const tenantInput = page.getByPlaceholder('请输入租户名称').first()
    if (await tenantInput.isVisible()) {
      await tenantInput.fill(tenantName)
    }
    await page.getByPlaceholder('请输入用户名').first().fill(username)
    await page.getByPlaceholder('请输入密码').first().fill(password)
    await page.getByRole('button', { name: '登录' }).first().click()
  })

  await test.step('确认进入后台首页', async () => {
    await expect(page).toHaveURL(/\/index/, { timeout: 30000 })
    await expect(page.getByText('首页').first()).toBeVisible()
  })
}

const setupShopTest = () => {
  test.beforeEach(async ({ page }) => {
    attachConsoleCollector(page)
    await login(page)
  })

  test.afterEach(async ({ page }, testInfo) => {
    await attachEvidence(page, testInfo)
    expectNoConsoleErrors(page)
  })
}

const defineShopCase = (item, handler) => {
  if (!item?.id) {
    throw new Error('模块用例缺少 id')
  }
  test(`${item.id} ${item.title} @module:${item.module}`, async ({ page }, testInfo) => {
    testInfo.annotations.push({ type: 'caseId', description: item.id })
    testInfo.annotations.push({ type: 'module', description: item.module })
    await handler(page, testInfo)
  })
}

const gotoShopPage = async (page, pagePath) => {
  await page.goto(pagePath, { waitUntil: 'domcontentloaded' })
}

const unlockSensitiveAccess = async (page) => {
  if (!sensitivePassword) {
    throw new Error('缺少 E2E_SHOP_SENSITIVE_PASSWORD，请通过运行脚本输入进货/供应商访问密码')
  }
  await expect(page.getByText('数据访问验证')).toBeVisible()
  await page.locator('.el-message-box input[type="password"]').fill(sensitivePassword)
  await page.getByRole('button', { name: '确 定' }).click()
}

const uniqueName = (prefix) => `${prefix}-${Date.now()}-${Math.random().toString(36).slice(2, 7)}`

const waitForShopResponse = async (page, apiPath, method) => {
  const methodUpper = method.toUpperCase()
  const response = await page.waitForResponse(
    (item) => item.url().includes(apiPath) && item.request().method().toUpperCase() === methodUpper
  )
  const body = await response.json().catch(() => undefined)
  if (!response.ok()) {
    throw new Error(`${methodUpper} ${apiPath} HTTP ${response.status()}`)
  }
  if (body && body.code != null && !successCodes.has(Number(body.code))) {
    throw new Error(`${methodUpper} ${apiPath} 返回失败：${body.msg || body.code}`)
  }
  return body?.data ?? body
}

const clickMessageBoxConfirm = async (page) => {
  const messageBox = page.locator('.el-message-box').last()
  await expect(messageBox).toBeVisible()
  await messageBox.getByRole('button', { name: /确\s*定|确定/ }).click()
}

const fillNumberInput = async (input, value) => {
  await input.click()
  await input.fill(String(value))
  await input.press('Tab')
}

const getFormItem = (container, label) => container.locator('.el-form-item').filter({ hasText: label }).first()

const fillFormText = async (container, label, value) => {
  await getFormItem(container, label).locator('input,textarea').first().fill(String(value))
}

const fillFormNumber = async (container, label, value) => {
  await fillNumberInput(getFormItem(container, label).locator('input').first(), value)
}

const selectFormOption = async (page, container, label, optionText) => {
  await getFormItem(container, label).locator('.el-select').first().click()
  await page
    .locator('.el-select-dropdown:visible .el-select-dropdown__item')
    .filter({ hasText: optionText })
    .first()
    .click()
}

const parseCacheValue = (rawValue) => {
  if (!rawValue) return undefined
  try {
    const cacheItem = JSON.parse(rawValue)
    if (cacheItem && typeof cacheItem === 'object' && 'v' in cacheItem) {
      return JSON.parse(cacheItem.v)
    }
    return cacheItem
  } catch {
    return rawValue
  }
}

const getAuthHeaders = async (page) =>
  page.evaluate(() => {
    const parseCacheValueInBrowser = (rawValue) => {
      if (!rawValue) return undefined
      try {
        const cacheItem = JSON.parse(rawValue)
        if (cacheItem && typeof cacheItem === 'object' && 'v' in cacheItem) {
          return JSON.parse(cacheItem.v)
        }
        return cacheItem
      } catch {
        return rawValue
      }
    }
    const headers = {}
    const accessToken = parseCacheValueInBrowser(window.localStorage.getItem('ACCESS_TOKEN'))
    const tenantId = parseCacheValueInBrowser(window.localStorage.getItem('tenantId'))
    const visitTenantId = parseCacheValueInBrowser(window.localStorage.getItem('visitTenantId'))
    if (accessToken) {
      headers.Authorization = `Bearer ${accessToken}`
    }
    if (tenantId) {
      headers['tenant-id'] = String(tenantId)
    }
    if (visitTenantId) {
      headers['visit-tenant-id'] = String(visitTenantId)
    }
    return headers
  })

const appendParams = (targetUrl, params = {}) => {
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

const getSensitiveHeaders = () => {
  if (!sensitivePassword) {
    throw new Error('缺少 E2E_SHOP_SENSITIVE_PASSWORD，请通过运行脚本输入进货/供应商访问密码')
  }
  return { 'X-Shop-Sensitive-Password': sensitivePassword }
}

const apiRequest = async (page, method, apiPath, options = {}) => {
  const path = apiPath.startsWith('/') ? apiPath.slice(1) : apiPath
  const targetUrl = new URL(path, `${apiBaseUrl.replace(/\/$/, '')}/`)
  appendParams(targetUrl, options.params)
  const authHeaders = await getAuthHeaders(page)
  const headers = {
    ...authHeaders,
    ...(options.sensitive ? getSensitiveHeaders() : {}),
    ...(options.headers || {})
  }
  if (!options.multipart) {
    headers['Content-Type'] = 'application/json'
  }
  const response = await page.request.fetch(targetUrl.toString(), {
    method,
    headers,
    data: options.data,
    multipart: options.multipart
  })
  const responseText = await response.text()
  const body = responseText ? JSON.parse(responseText) : undefined
  if (options.allowFailure) {
    return {
      ok: response.ok() && (!body || body.code == null || successCodes.has(Number(body.code))),
      status: response.status(),
      body,
      data: body?.data,
      msg: body?.msg,
      code: body?.code
    }
  }
  if (!response.ok()) {
    throw new Error(`${method} ${apiPath} HTTP ${response.status()}：${responseText}`)
  }
  if (body && body.code != null && !successCodes.has(Number(body.code))) {
    throw new Error(`${method} ${apiPath} 返回失败：${body.msg || body.code}`)
  }
  return body?.data ?? body
}

const createShopApi = (page) => {
  const get = (apiPath, params, options = {}) => apiRequest(page, 'GET', apiPath, { ...options, params })
  const post = (apiPath, data, options = {}) => apiRequest(page, 'POST', apiPath, { ...options, data })
  const put = (apiPath, data, options = {}) => apiRequest(page, 'PUT', apiPath, { ...options, data })
  const del = (apiPath, params, options = {}) => apiRequest(page, 'DELETE', apiPath, { ...options, params })
  const raw = (method, apiPath, options = {}) => apiRequest(page, method, apiPath, { ...options, allowFailure: true })

  return {
    get,
    post,
    put,
    delete: del,
    raw,
    createCategory: (data) => post('/shop/category/create', data),
    createCategoryRaw: (data) => raw('POST', '/shop/category/create', { data }),
    updateCategory: (data) => put('/shop/category/update', data),
    updateCategoryRaw: (data) => raw('PUT', '/shop/category/update', { data }),
    deleteCategory: (id) => del('/shop/category/delete', { id }),
    deleteCategoryRaw: (id) => raw('DELETE', '/shop/category/delete', { params: { id } }),
    getCategory: (id) => get('/shop/category/get', { id }),
    getCategoryPage: (params) => get('/shop/category/page', params),
    createProduct: (data) => post('/shop/product/create', data),
    updateProduct: (data) => put('/shop/product/update', data),
    deleteProduct: (id) => del('/shop/product/delete', { id }),
    deleteProductList: (ids) => del('/shop/product/delete-list', { ids: ids.join(',') }),
    uploadProductPicture: (id, file) =>
      apiRequest(page, 'POST', '/shop/product/upload-picture', {
        multipart: {
          id: String(id),
          file
        }
      }),
    deleteProductPicture: (id) => del('/shop/product/delete-picture', { id }),
    getProduct: (id) => get('/shop/product/get', { id }),
    getProductPage: (params) => get('/shop/product/page', params),
    createMember: (data) => post('/shop/member/create', data),
    createMemberRaw: (data) => raw('POST', '/shop/member/create', { data }),
    updateMember: (data) => put('/shop/member/update', data),
    updateMemberRaw: (data) => raw('PUT', '/shop/member/update', { data }),
    deleteMember: (id) => del('/shop/member/delete', { id }),
    adjustMemberPoint: (data) => post('/shop/member/adjust-point', data),
    adjustMemberPointRaw: (data) => raw('POST', '/shop/member/adjust-point', { data }),
    getMember: (id) => get('/shop/member/get', { id }),
    getMemberPage: (params) => get('/shop/member/page', params),
    createPointRule: (data) => post('/shop/point-rule/create', data),
    createPointRuleRaw: (data) => raw('POST', '/shop/point-rule/create', { data }),
    updatePointRule: (data) => put('/shop/point-rule/update', data),
    updatePointRuleRaw: (data) => raw('PUT', '/shop/point-rule/update', { data }),
    deletePointRule: (id) => del('/shop/point-rule/delete', { id }),
    getPointRule: (id) => get('/shop/point-rule/get', { id }),
    getPointRulePage: (params) => get('/shop/point-rule/page', params),
    createSaleOrder: (data) => post('/shop/sale-order/create', data),
    createSaleOrderRaw: (data) => raw('POST', '/shop/sale-order/create', { data }),
    cancelSaleOrder: (data) => put('/shop/sale-order/cancel', data),
    cancelSaleOrderRaw: (data) => raw('PUT', '/shop/sale-order/cancel', { data }),
    getSaleOrder: (id) => get('/shop/sale-order/get', { id }),
    getSaleOrderPage: (params) => get('/shop/sale-order/page', params),
    getMemberPointRecordPage: (params) => get('/shop/member-point-record/page', params),
    getSetting: () => get('/shop/setting/get'),
    updateSetting: (data) => put('/shop/setting/update', data),
    createSupplier: (data) => post('/shop/supplier/create', data, { sensitive: true }),
    createSupplierRaw: (data) => raw('POST', '/shop/supplier/create', { data, sensitive: true }),
    updateSupplier: (data) => put('/shop/supplier/update', data, { sensitive: true }),
    updateSupplierRaw: (data) => raw('PUT', '/shop/supplier/update', { data, sensitive: true }),
    deleteSupplier: (id) => del('/shop/supplier/delete', { id }, { sensitive: true }),
    deleteSupplierList: (ids) => del('/shop/supplier/delete-list', { ids: ids.join(',') }, { sensitive: true }),
    getSupplier: (id) => get('/shop/supplier/get', { id }, { sensitive: true }),
    getSupplierPage: (params) => apiRequest(page, 'GET', '/shop/supplier/page', { params, sensitive: true }),
    createPurchaseOrder: (data) => post('/shop/purchase-order/create', data, { sensitive: true }),
    createPurchaseOrderRaw: (data) => raw('POST', '/shop/purchase-order/create', { data, sensitive: true }),
    cancelPurchaseOrder: (data) => put('/shop/purchase-order/cancel', data, { sensitive: true }),
    cancelPurchaseOrderRaw: (data) => raw('PUT', '/shop/purchase-order/cancel', { data, sensitive: true }),
    getPurchaseOrder: (id) => apiRequest(page, 'GET', '/shop/purchase-order/get', { params: { id }, sensitive: true }),
    getPurchaseOrderPage: (params) => apiRequest(page, 'GET', '/shop/purchase-order/page', { params, sensitive: true }),
    createPurchasePayment: (data) => post('/shop/purchase-order/payment/create', data, { sensitive: true }),
    createPurchasePaymentRaw: (data) => raw('POST', '/shop/purchase-order/payment/create', { data, sensitive: true }),
    updatePurchasePayment: (data) => put('/shop/purchase-order/payment/update', data, { sensitive: true }),
    updatePurchasePaymentRaw: (data) => raw('PUT', '/shop/purchase-order/payment/update', { data, sensitive: true }),
    deletePurchasePayment: (id) => del('/shop/purchase-order/payment/delete', { id }, { sensitive: true }),
    deletePurchasePaymentRaw: (id) => raw('DELETE', '/shop/purchase-order/payment/delete', { params: { id }, sensitive: true }),
    getPurchasePaymentPage: (params) =>
      apiRequest(page, 'GET', '/shop/purchase-order/payment/page', { params, sensitive: true }),
    getDashboardSummary: () => get('/shop/dashboard/summary'),
    getDashboardWarningProductPage: (params) => get('/shop/dashboard/warning-product-page', params),
    getDashboardActiveSaleOrderPage: (params) => get('/shop/dashboard/active-sale-order-page', params),
    createBackup: (data) => post('/shop/backup/create', data),
    createBackupRaw: (data) => raw('POST', '/shop/backup/create', { data }),
    deleteBackup: (id) => del('/shop/backup/delete', { id }),
    deleteBackupList: (ids) => del('/shop/backup/delete-list', { ids: ids.join(',') }),
    deleteBackupFile: (filePath) => del('/shop/backup/delete-file', { filePath }),
    deleteBackupFileRaw: (filePath) => raw('DELETE', '/shop/backup/delete-file', { params: { filePath } }),
    getBackupFilePage: (params) => get('/shop/backup/file-page', params),
    getBackupPage: (params) => get('/shop/backup/page', params),
    getBackupDeleteRecordPage: (params) => get('/shop/backup/delete-record-page', params),
    getCurrentSchemaVersion: () => get('/shop/backup/current-schema-version'),
    createRestore: (data) => post('/shop/restore/create', data),
    createRestoreRaw: (data) => raw('POST', '/shop/restore/create', { data }),
    validateRestorePasswordRaw: (data) => raw('POST', '/shop/restore/validate-password', { data }),
    getRestorePage: (params) => get('/shop/restore/page', params),
    getShopJobPage: (params) => get('/infra/job/page', params),
    getShopJobLogPage: (params) => get('/infra/job-log/page', params),
    triggerShopJob: (id) => apiRequest(page, 'PUT', '/infra/job/trigger', { params: { id } })
  }
}

const cleanupShopData = async (cleanupItems) => {
  const results = []
  for (const item of cleanupItems.reverse()) {
    try {
      await item.action()
      results.push(`${item.label}: 已清理`)
    } catch (error) {
      results.push(`${item.label}: 清理跳过或失败（${error.message || error}）`)
    }
  }
  return results
}

module.exports = {
  cleanupShopData,
  clickMessageBoxConfirm,
  createShopApi,
  defineShopCase,
  expect,
  fillFormNumber,
  fillFormText,
  fillNumberInput,
  getFormItem,
  gotoShopPage,
  parseCacheValue,
  selectFormOption,
  setupShopTest,
  test,
  uniqueName,
  unlockSensitiveAccess,
  waitForShopResponse
}
