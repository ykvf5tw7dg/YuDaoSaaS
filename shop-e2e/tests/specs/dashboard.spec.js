const {
  cleanupShopData,
  createShopApi,
  defineShopCase,
  expect,
  gotoShopPage,
  setupShopTest,
  test,
  uniqueName
} = require('../shared/shop-test-helper.cjs')
const cases = require('../cases/dashboard.json')

setupShopTest()

const caseById = new Map(cases.map((item) => [item.id, item]))
const ENABLED = 0
const monthParams = () => {
  const now = new Date()
  return {
    scope: 'month',
    year: now.getFullYear(),
    month: now.getMonth() + 1
  }
}

defineShopCase(caseById.get('SHOP-DASHBOARD-001'), async (page) => {
  await test.step('打开仪表盘并检查关键指标', async () => {
    await gotoShopPage(page, '/shop/dashboard')
    await expect(page.getByText('仪表盘').last()).toBeVisible()
    await expect(page.getByText('商品数量')).toBeVisible()
    await expect(page.getByText('会员数量')).toBeVisible()
    await expect(page.getByText('销售趋势')).toBeVisible()
  })

  await test.step('点击刷新后检查库存预警区域', async () => {
    await page.getByRole('button', { name: '刷新' }).first().click()
    await expect(page.getByText('库存预警商品')).toBeVisible()
  })
})

defineShopCase(caseById.get('SHOP-DASHBOARD-002'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let categoryId
  let productId
  let orderId
  let order

  try {
    await test.step('准备会触发销售记录和库存预警的商品订单', async () => {
      categoryId = await api.createCategory({
        name: uniqueName('E2E仪表盘分类'),
        parentId: 0,
        sort: 51,
        status: ENABLED,
        remark: 'E2E 仪表盘分类'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      productId = await api.createProduct({
        name: uniqueName('E2E仪表盘商品'),
        categoryId,
        salePrice: 16,
        stockCount: 2,
        warningStockCount: 2,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 仪表盘商品'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      orderId = await api.createSaleOrder({
        items: [{ productId, count: 1, actualPrice: 15 }]
      })
      cleanupItems.push({
        label: `出售订单 ${orderId}`,
        action: () => api.cancelSaleOrder({ id: orderId, cancelReason: 'E2E 自动清理取消订单' })
      })
      order = await api.getSaleOrder(orderId)
    })

    await test.step('通过接口校验仪表盘数据源已包含测试订单和预警商品', async () => {
      const summary = await api.getDashboardSummary()
      expect(Number(summary.productCount)).toBeGreaterThan(0)
      expect(Number(summary.todaySaleAmount)).toBeGreaterThanOrEqual(15)
      const activeOrders = await api.getDashboardActiveSaleOrderPage({ pageNo: 1, pageSize: 10, no: order.no, ...monthParams() })
      expect(activeOrders.list.some((item) => item.no === order.no)).toBeTruthy()
      const warningProducts = await api.getDashboardWarningProductPage({ pageNo: 1, pageSize: 10, name: order.items[0].productNameSnapshot })
      expect(warningProducts.list.some((item) => item.id === productId)).toBeTruthy()
    })

    await test.step('通过页面校验仪表盘展示订单和预警商品', async () => {
      await gotoShopPage(page, '/shop/dashboard')
      const orderInput = page.getByPlaceholder('输入订单号')
      await orderInput.fill(order.no)
      await orderInput.locator('xpath=ancestor::form').getByRole('button', { name: '搜索' }).click()
      await expect(page.getByText(order.no).first()).toBeVisible()

      const warningInput = page.getByPlaceholder('输入商品名称')
      await warningInput.fill(order.items[0].productNameSnapshot)
      await warningInput.locator('xpath=ancestor::form').getByRole('button', { name: '搜索' }).click()
      await expect(page.getByText(order.items[0].productNameSnapshot).first()).toBeVisible()
    })
  } finally {
    const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : ['仪表盘联动用例无需额外清理']
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})
