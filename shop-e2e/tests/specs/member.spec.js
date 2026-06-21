const {
  cleanupShopData,
  clickMessageBoxConfirm,
  createShopApi,
  defineShopCase,
  expect,
  fillFormText,
  fillNumberInput,
  gotoShopPage,
  setupShopTest,
  test,
  uniqueName,
  waitForShopResponse
} = require('../shared/shop-test-helper.cjs')
const cases = require('../cases/member.json')

setupShopTest()

const caseById = new Map(cases.map((item) => [item.id, item]))
const ENABLED = 0
const DISABLED = 1

const pageMap = {
  'SHOP-MEMBER-001': {
    title: '会员管理',
    path: '/shop/member/management',
    columnHeaders: ['姓名', '手机号', '积分']
  },
  'SHOP-MEMBER-002': {
    title: '积分规则',
    path: '/shop/member/point-rule',
    columnHeaders: ['规则名称', '积分比例', '生效开始']
  },
  'SHOP-MEMBER-003': {
    title: '积分记录',
    path: '/shop/member/point-record',
    columnHeaders: ['会员姓名', '业务类型', '业务单号']
  }
}

const mobile = () => `13${`${Date.now()}${Math.floor(Math.random() * 1000)}`.slice(-9)}`
const alignToSecond = (time) => Math.floor(time / 1000) * 1000
const formatDateTime = (time) => {
  const date = new Date(time)
  const pad = (value) => String(value).padStart(2, '0')
  return `${date.getFullYear()}-${pad(date.getMonth() + 1)}-${pad(date.getDate())} ${pad(date.getHours())}:${pad(date.getMinutes())}:${pad(date.getSeconds())}`
}
const tableRow = (page, text) => page.locator('.el-table__body-wrapper tr').filter({ hasText: text }).first()
const visibleDialog = (page) => page.locator('.el-dialog').last()
const confirmDialog = async (page, apiPath, method) => {
  const dialog = visibleDialog(page)
  const responsePromise = waitForShopResponse(page, apiPath, method)
  await dialog.getByRole('button', { name: /确\s*定|确定/ }).click()
  return await responsePromise
}
const attachCleanup = async (testInfo, cleanupItems, emptyText) => {
  const cleanupResults = cleanupItems.length > 0 ? await cleanupShopData(cleanupItems) : [emptyText]
  await testInfo.attach('cleanup-results.txt', {
    body: cleanupResults.join('\n'),
    contentType: 'text/plain'
  })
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

defineShopCase(caseById.get('SHOP-MEMBER-004'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const memberName = uniqueName('E2E会员')
  const updatedName = `${memberName}-编辑`
  const memberMobile = mobile()
  let memberId

  try {
    await test.step('通过页面新增会员', async () => {
      await gotoShopPage(page, '/shop/member/management')
      await page.getByRole('button', { name: '新增' }).first().click()
      const dialog = visibleDialog(page)
      await fillFormText(dialog, '姓名', memberName)
      await fillFormText(dialog, '手机号', memberMobile)
      await fillFormText(dialog, '备注', 'E2E 新增会员')
      memberId = await confirmDialog(page, '/shop/member/create', 'POST')
      cleanupItems.push({ label: `会员 ${memberId}`, action: () => api.deleteMember(memberId) })
      await expect(page.getByText(memberName).first()).toBeVisible()
    })

    await test.step('通过页面编辑会员并校验接口数据', async () => {
      await tableRow(page, memberName).getByRole('button', { name: '编辑' }).click()
      const dialog = visibleDialog(page)
      await fillFormText(dialog, '姓名', updatedName)
      await fillFormText(dialog, '备注', 'E2E 编辑会员')
      await confirmDialog(page, '/shop/member/update', 'PUT')
      const member = await api.getMember(memberId)
      expect(member.name).toBe(updatedName)
      expect(member.mobile).toBe(memberMobile)
      expect(member.remark).toBe('E2E 编辑会员')
    })

    await test.step('按手机号搜索会员后删除', async () => {
      await page.getByPlaceholder('姓名或手机号').fill(memberMobile)
      await page.getByRole('button', { name: '搜索' }).first().click()
      await expect(tableRow(page, updatedName)).toBeVisible()
      const deletePromise = waitForShopResponse(page, '/shop/member/delete', 'DELETE')
      await tableRow(page, updatedName).getByRole('button', { name: '删除' }).click()
      await clickMessageBoxConfirm(page)
      await deletePromise
      cleanupItems.pop()
      const pageData = await api.getMemberPage({ pageNo: 1, pageSize: 10, keyword: memberMobile })
      expect(pageData.total).toBe(0)
    })
  } finally {
    await attachCleanup(testInfo, cleanupItems, '会员 CRUD 用例无需额外清理')
  }
})

defineShopCase(caseById.get('SHOP-MEMBER-006'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const mobileA = mobile()
  const mobileB = mobile()
  let memberAId
  let memberBId

  try {
    await test.step('准备两个不同手机号会员', async () => {
      memberAId = await api.createMember({
        name: uniqueName('E2E唯一会员A'),
        mobile: mobileA,
        status: ENABLED,
        remark: 'E2E 手机号唯一 A'
      })
      cleanupItems.push({ label: `会员 ${memberAId}`, action: () => api.deleteMember(memberAId) })
      memberBId = await api.createMember({
        name: uniqueName('E2E唯一会员B'),
        mobile: mobileB,
        status: ENABLED,
        remark: 'E2E 手机号唯一 B'
      })
      cleanupItems.push({ label: `会员 ${memberBId}`, action: () => api.deleteMember(memberBId) })
    })

    await test.step('新增重复手机号会员应失败', async () => {
      const failed = await api.createMemberRaw({
        name: uniqueName('E2E重复手机号会员'),
        mobile: mobileA,
        status: ENABLED,
        remark: 'E2E 重复手机号新增'
      })
      expect(failed.ok).toBeFalsy()
      expect(String(failed.msg || '')).toContain('已经存在')
    })

    await test.step('编辑为重复手机号应失败且原数据保持不变', async () => {
      const memberB = await api.getMember(memberBId)
      const failed = await api.updateMemberRaw({
        id: memberBId,
        name: memberB.name,
        mobile: mobileA,
        status: ENABLED,
        remark: 'E2E 重复手机号编辑'
      })
      expect(failed.ok).toBeFalsy()
      expect(String(failed.msg || '')).toContain('已经存在')
      const latestMemberB = await api.getMember(memberBId)
      expect(latestMemberB.mobile).toBe(mobileB)
      expect(latestMemberB.remark).toBe('E2E 手机号唯一 B')
    })
  } finally {
    await attachCleanup(testInfo, cleanupItems, '会员手机号唯一用例无需额外清理')
  }
})

defineShopCase(caseById.get('SHOP-MEMBER-007'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  let categoryId
  let productId
  let memberId

  try {
    await test.step('准备启用商品和禁用会员', async () => {
      categoryId = await api.createCategory({
        name: uniqueName('E2E禁用会员分类'),
        parentId: 0,
        sort: 81,
        status: ENABLED,
        remark: 'E2E 禁用会员分类'
      })
      cleanupItems.push({ label: `分类 ${categoryId}`, action: () => api.deleteCategory(categoryId) })
      productId = await api.createProduct({
        name: uniqueName('E2E禁用会员商品'),
        categoryId,
        salePrice: 11,
        stockCount: 4,
        warningStockCount: 1,
        status: ENABLED,
        sort: 1,
        remark: 'E2E 禁用会员商品'
      })
      cleanupItems.push({ label: `商品 ${productId}`, action: () => api.deleteProduct(productId) })
      memberId = await api.createMember({
        name: uniqueName('E2E禁用会员'),
        mobile: mobile(),
        status: DISABLED,
        remark: 'E2E 禁用会员'
      })
      cleanupItems.push({ label: `会员 ${memberId}`, action: () => api.deleteMember(memberId) })
    })

    await test.step('禁用会员不能创建出售订单且库存不变', async () => {
      const failed = await api.createSaleOrderRaw({
        memberId,
        items: [{ productId, count: 1, actualPrice: 10 }]
      })
      expect(failed.ok).toBeFalsy()
      expect(String(failed.msg || '')).toContain('已停用')
      const product = await api.getProduct(productId)
      expect(Number(product.stockCount)).toBe(4)
    })
  } finally {
    await attachCleanup(testInfo, cleanupItems, '禁用会员结算拦截用例无需额外清理')
  }
})

defineShopCase(caseById.get('SHOP-MEMBER-008'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const now = new Date()
  const startTime = alignToSecond(now.getTime() + 60 * 1000)
  const endTime = alignToSecond(now.getTime() + 3600 * 1000)
  let originalEnabledRule
  let disabledRuleId
  let enabledRuleId
  let uiRuleId

  const saveShape = (rule, status = rule.status) => ({
    id: rule.id,
    name: rule.name,
    rate: rule.rate,
    roundingMode: rule.roundingMode,
    status,
    effectiveStartTime: rule.effectiveStartTime,
    effectiveEndTime: rule.effectiveEndTime,
    remark: rule.remark
  })

  try {
    await test.step('记录原启用规则并新增停用积分规则', async () => {
      const enabledRules = await api.getPointRulePage({ pageNo: 1, pageSize: 10, status: ENABLED })
      originalEnabledRule = enabledRules.list[0]
      disabledRuleId = await api.createPointRule({
        name: uniqueName('E2E停用积分规则'),
        rate: 1.1,
        roundingMode: 10,
        status: DISABLED,
        effectiveStartTime: startTime,
        effectiveEndTime: endTime,
        remark: 'E2E 停用积分规则'
      })
      cleanupItems.push({ label: `积分规则 ${disabledRuleId}`, action: () => api.deletePointRule(disabledRuleId) })
      await api.updatePointRule({
        id: disabledRuleId,
        name: uniqueName('E2E编辑后积分规则'),
        rate: 1.2,
        roundingMode: 20,
        status: DISABLED,
        effectiveStartTime: startTime,
        effectiveEndTime: endTime,
        remark: 'E2E 编辑积分规则'
      })
      const rule = await api.getPointRule(disabledRuleId)
      expect(Number(rule.rate)).toBeCloseTo(1.2, 2)
      expect(rule.roundingMode).toBe(20)
      expect(rule.status).toBe(DISABLED)
    })

    await test.step('通过页面新增带生效时间的积分规则应按时间戳落库', async () => {
      const ruleName = uniqueName('E2E页面积分规则')
      await gotoShopPage(page, '/shop/member/point-rule')
      await page.getByRole('button', { name: '新增' }).first().click()
      const dialog = visibleDialog(page)
      await fillFormText(dialog, '规则名称', ruleName)
      await fillNumberInput(dialog.locator('.el-input-number input').first(), 1.5)
      await dialog.getByPlaceholder('开始时间').fill(formatDateTime(startTime))
      await dialog.getByPlaceholder('结束时间').fill(formatDateTime(endTime))
      await fillFormText(dialog, '备注', 'E2E 页面新增积分规则')
      const createPromise = waitForShopResponse(page, '/shop/point-rule/create', 'POST')
      await dialog.getByRole('button', { name: /确\s*定|确定/ }).click()
      uiRuleId = await createPromise
      cleanupItems.push({ label: `积分规则 ${uiRuleId}`, action: () => api.deletePointRule(uiRuleId) })
      const rule = await api.getPointRule(uiRuleId)
      expect(Number(rule.effectiveStartTime)).toBe(startTime)
      expect(Number(rule.effectiveEndTime)).toBe(endTime)
    })

    await test.step('启用另一条规则时旧启用规则应自动停用', async () => {
      enabledRuleId = await api.createPointRule({
        name: uniqueName('E2E启用积分规则'),
        rate: 2,
        roundingMode: 10,
        status: ENABLED,
        remark: 'E2E 启用积分规则'
      })
      cleanupItems.push({ label: `积分规则 ${enabledRuleId}`, action: () => api.deletePointRule(enabledRuleId) })
      await api.updatePointRule({
        id: disabledRuleId,
        name: uniqueName('E2E改为启用积分规则'),
        rate: 3,
        roundingMode: 30,
        status: ENABLED,
        effectiveStartTime: startTime,
        effectiveEndTime: endTime,
        remark: 'E2E 改为启用'
      })
      const latestEnabled = await api.getPointRule(disabledRuleId)
      const previousEnabled = await api.getPointRule(enabledRuleId)
      expect(latestEnabled.status).toBe(ENABLED)
      expect(previousEnabled.status).toBe(DISABLED)
    })

    await test.step('结束时间早于开始时间应被拦截', async () => {
      const failed = await api.createPointRuleRaw({
        name: uniqueName('E2E非法时间积分规则'),
        rate: 1,
        roundingMode: 10,
        status: DISABLED,
        effectiveStartTime: endTime,
        effectiveEndTime: startTime,
        remark: 'E2E 非法时间'
      })
      expect(failed.ok).toBeFalsy()
      expect(Number(failed.code)).toBe(1080004002)
    })
  } finally {
    if (originalEnabledRule?.id) {
      try {
        await api.updatePointRule(saveShape(originalEnabledRule, ENABLED))
      } catch {}
    }
    await attachCleanup(testInfo, cleanupItems, '积分规则 CRUD 用例无需额外清理')
  }
})

defineShopCase(caseById.get('SHOP-MEMBER-005'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupItems = []
  const memberName = uniqueName('E2E积分会员')
  const memberMobile = mobile()
  let memberId

  try {
    await test.step('准备会员并打开会员管理页', async () => {
      memberId = await api.createMember({
        name: memberName,
        mobile: memberMobile,
        status: ENABLED,
        remark: 'E2E 手工积分'
      })
      cleanupItems.push({ label: `会员 ${memberId}`, action: () => api.deleteMember(memberId) })
      await gotoShopPage(page, '/shop/member/management')
      await page.getByPlaceholder('姓名或手机号').fill(memberMobile)
      await page.getByRole('button', { name: '搜索' }).first().click()
      await expect(tableRow(page, memberName)).toBeVisible()
    })

    await test.step('通过页面手动增加积分并生成流水', async () => {
      await tableRow(page, memberName).getByRole('button', { name: '操作积分' }).click()
      const dialog = visibleDialog(page)
      await fillNumberInput(dialog.locator('.el-input-number input').first(), 12)
      await dialog.getByPlaceholder('请输入调整原因').fill('E2E 增加积分')
      await confirmDialog(page, '/shop/member/adjust-point', 'POST')
      const member = await api.getMember(memberId)
      expect(Number(member.point)).toBe(12)
      const records = await api.getMemberPointRecordPage({ pageNo: 1, pageSize: 20, memberId })
      expect(records.list.some((item) => item.bizType === 30 && Number(item.pointDelta) === 12 && item.reason === 'E2E 增加积分')).toBeTruthy()
    })

    await test.step('通过页面手动减少积分并生成流水', async () => {
      await tableRow(page, memberName).getByRole('button', { name: '操作积分' }).click()
      const dialog = visibleDialog(page)
      await dialog.getByText('减少', { exact: true }).click()
      await fillNumberInput(dialog.locator('.el-input-number input').first(), 5)
      await dialog.getByPlaceholder('请输入调整原因').fill('E2E 减少积分')
      await confirmDialog(page, '/shop/member/adjust-point', 'POST')
      const member = await api.getMember(memberId)
      expect(Number(member.point)).toBe(7)
      const records = await api.getMemberPointRecordPage({ pageNo: 1, pageSize: 20, memberId })
      expect(records.list.some((item) => item.bizType === 40 && Number(item.pointDelta) === -5 && item.reason === 'E2E 减少积分')).toBeTruthy()
    })

    await test.step('积分不足时扣减应失败且积分不变', async () => {
      const failed = await api.adjustMemberPointRaw({
        memberId,
        pointDelta: -100,
        reason: 'E2E 超额扣减'
      })
      expect(failed.ok).toBeFalsy()
      expect(String(failed.msg || '')).toContain('会员积分不足')
      const member = await api.getMember(memberId)
      expect(Number(member.point)).toBe(7)
    })

    await test.step('会员积分记录弹窗能看到手工调整记录', async () => {
      await tableRow(page, memberName).getByRole('button', { name: '积分记录' }).click()
      const dialog = visibleDialog(page)
      await expect(dialog.getByText('手动增加').first()).toBeVisible()
      await expect(dialog.getByText('手动减少').first()).toBeVisible()
      await expect(dialog.getByText('E2E 增加积分').first()).toBeVisible()
      await expect(dialog.getByText('E2E 减少积分').first()).toBeVisible()
    })
  } finally {
    await attachCleanup(testInfo, cleanupItems, '会员手工积分用例无需额外清理')
  }
})
