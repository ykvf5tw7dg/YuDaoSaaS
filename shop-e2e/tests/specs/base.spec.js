const { defineShopCase, expect, gotoShopPage, setupShopTest, test } = require('../shared/shop-test-helper.cjs')
const cases = require('../cases/base.json')

setupShopTest()

const caseById = new Map(cases.map((item) => [item.id, item]))

defineShopCase(caseById.get('SHOP-BASE-001'), async (page) => {
  await test.step('确认后台首页和菜单外壳已加载', async () => {
    await expect(page.getByText('首页').first()).toBeVisible()
    await expect(page.locator('.el-menu').first()).toBeVisible()
  })

  await test.step('打开 Shop 仪表盘确认模块路由可访问', async () => {
    await gotoShopPage(page, '/shop/dashboard')
    await expect(page.getByText('仪表盘').last()).toBeVisible()
  })
})

defineShopCase(caseById.get('SHOP-BASE-002'), async (page) => {
  await test.step('打开 Shop 仪表盘确认旧系统子菜单不再显示', async () => {
    await gotoShopPage(page, '/shop/dashboard')
    await expect(page.locator('#v-menu [index="/shop/document"]')).toHaveCount(0)
    await expect(page.locator('#v-menu [index="/shop/infra"]')).toHaveCount(0)
  })
})
