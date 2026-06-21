const fs = require('fs')
const path = require('path')
const {
  clickMessageBoxConfirm,
  createShopApi,
  defineShopCase,
  expect,
  gotoShopPage,
  setupShopTest,
  test,
  uniqueName,
  waitForShopResponse
} = require('../shared/shop-test-helper.cjs')
const cases = require('../cases/security.json')

setupShopTest()

const caseById = new Map(cases.map((item) => [item.id, item]))
const BACKUP_SUCCESS = 20
const SYSTEM_CLEANUP_DELETE_SOURCE = 20
const DELETE_ONLY_MANUAL_CODE = 1080008007
const RECENT_MANUAL_NEEDS_PASSWORD_CODE = 1080008008
const RESTORE_FAILED_CODE = 1080008004
const SYSTEM_BACKUP_PERMISSION_DENIED_CODE = 1080008011
const BACKUP_JOB_POLL_TIMEOUT = 60000
const TENANT_NAME = process.env.E2E_TENANT_NAME || '测试'
const TEMP_USER_PASSWORD = 'E2eTemp123!'
const SHOP_ROOT_MENU_ID = 800000
const SHOP_SECURITY_MENU_ID = 800040
const SHOP_BACKUP_MENU_ID = 800041
const SHOP_RESTORE_MENU_ID = 800042
const SHOP_BACKUP_CREATE_MENU_ID = 800171
const SHOP_BACKUP_DELETE_MENU_ID = 800172
const SHOP_RESTORE_CREATE_MENU_ID = 800181
const FULL_SYSTEM_BACKUP_PERMISSION = 'shop:backup:create-system'
const FULL_SYSTEM_RESTORE_PERMISSION = 'shop:restore:create-system'
const apiBaseUrl = process.env.E2E_API_BASE_URL || 'http://127.0.0.1:48080/admin-api'
const SUCCESS_CODES = new Set([0, 200])

const backupRootDir = () => process.env.E2E_SHOP_BACKUP_DIR || path.resolve(__dirname, '../../..', 'shop-backups')

const appendParams = (targetUrl, params = {}) => {
  for (const [key, value] of Object.entries(params)) {
    if (value === undefined || value === null || value === '') continue
    targetUrl.searchParams.set(key, String(value))
  }
}

const directApiRequest = async (page, method, apiPath, options = {}) => {
  const targetUrl = new URL(apiPath.replace(/^\//, ''), `${apiBaseUrl.replace(/\/$/, '')}/`)
  appendParams(targetUrl, options.params)
  const headers = {}
  if (options.token) {
    headers.Authorization = `Bearer ${options.token}`
  }
  if (options.tenantId != null) {
    headers['tenant-id'] = String(options.tenantId)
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

const findBackupRecord = async (api, backupId, fileName) => {
  const pageData = await api.getBackupPage({ pageNo: 1, pageSize: 50, fileName })
  return pageData.list.find((item) => item.id === backupId)
}

const findShopJob = async (api, handlerName) => {
  const pageData = await api.getShopJobPage({ pageNo: 1, pageSize: 20, handlerName })
  const job = pageData.list.find((item) => item.handlerName === handlerName)
  expect(job, `未找到 Shop 定时任务 ${handlerName}`).toBeTruthy()
  return job
}

const tableRow = (page, text) => page.locator('.el-table__body-wrapper tr').filter({ hasText: text }).first()

const updateProductSnapshot = (product, overrides = {}) => ({
  id: product.id,
  name: product.name,
  categoryId: product.categoryId,
  salePrice: product.salePrice,
  stockCount: product.stockCount,
  warningStockCount: product.warningStockCount,
  status: product.status,
  sort: product.sort,
  imageUrl: product.imageUrl,
  remark: product.remark,
  ...overrides
})

const assertProductVisibleInPage = async (page, productName, expectedStock) => {
  await gotoShopPage(page, '/shop/product/info')
  await page.getByPlaceholder('请输入商品名称').fill(productName)
  await page.getByRole('button', { name: '搜索' }).first().click()
  const row = tableRow(page, productName)
  await expect(row).toBeVisible()
  await expect(row.locator('td').nth(3)).toContainText(String(expectedStock))
}

const isSwitchChecked = async (switchLocator) => {
  const className = (await switchLocator.getAttribute('class')) || ''
  const ariaChecked = await switchLocator.getAttribute('aria-checked')
  return ariaChecked === 'true' || className.split(/\s+/).includes('is-checked')
}

const setSwitchChecked = async (switchLocator, expected) => {
  if ((await isSwitchChecked(switchLocator)) !== expected) {
    await switchLocator.click()
  }
  await expect.poll(() => isSwitchChecked(switchLocator)).toBe(expected)
}

const selectRestoreModulesByTables = async (dialog, tableMatchers, missingMessage) => {
  const customRadio = dialog.locator('input[value="custom"]').first()
  await expect(customRadio).toBeAttached()
  await customRadio.check({ force: true })
  await expect(customRadio).toBeChecked()

  const moduleList = dialog.locator('.shop-backup-module-list').first()
  await expect(moduleList).toBeVisible()
  const foundMatcherIndexes = new Set()
  for (let pageIndex = 0; pageIndex < 5; pageIndex += 1) {
    const rows = moduleList.locator('.module-row')
    const rowCount = await rows.count()
    for (let index = 0; index < rowCount; index += 1) {
      const row = rows.nth(index)
      const text = await row.innerText()
      const matcherIndex = tableMatchers.findIndex((matcher) => matcher.some((tableName) => text.includes(tableName)))
      const selected = matcherIndex >= 0
      if (selected) {
        foundMatcherIndexes.add(matcherIndex)
      }
      await setSwitchChecked(row.locator('.el-switch').first(), selected)
    }

    const nextButton = moduleList.locator('.el-pagination .btn-next').first()
    if ((await nextButton.count()) === 0) {
      break
    }
    const className = (await nextButton.getAttribute('class')) || ''
    const disabled = (await nextButton.getAttribute('disabled')) !== null || className.includes('is-disabled')
    if (disabled) {
      break
    }
    await nextButton.click()
  }
  expect(foundMatcherIndexes.size, missingMessage).toBe(tableMatchers.length)
}

const selectOnlyShopBusinessRestoreModule = async (dialog) =>
  selectRestoreModulesByTables(
    dialog,
    [['shop_product', 'shop_sale_order', 'shop_member_point_record']],
    '未在恢复模块列表中找到 Shop 业务数据模块'
  )

const selectShopSystemAndDictRestoreModules = async (dialog) =>
  selectRestoreModulesByTables(
    dialog,
    [
      ['system_menu'],
      ['system_dict_type']
    ],
    '未在恢复模块列表中找到 Shop 底座配置和系统字典模块'
  )

const firstExistingBackupFile = async (api, encryptedOnly = false) => {
  const filePage = await api.getBackupFilePage({ pageNo: 1, pageSize: 50 })
  return filePage.list.find((item) => item.fileExists && item.filePath && (!encryptedOnly || item.encrypted))
}

const createBackupOrReuseRecent = async (api, remark, databasePassword) => {
  const created = await api.createBackupRaw({ remark, databasePassword })
  if (created.ok) {
    const backupId = created.data
    let backupRecord
    await expect
      .poll(
        async () => {
          backupRecord = await findBackupRecord(api, backupId)
          return backupRecord?.status
        },
        { timeout: 30000 }
      )
      .toBe(BACKUP_SUCCESS)
    backupRecord = await findBackupRecord(api, backupId, backupRecord?.fileName)
    expect(backupRecord?.fileExists).toBeTruthy()
    return { owned: true, backupRecord, filePath: backupRecord.filePath, fileName: backupRecord.fileName }
  }
  if (Number(created.code) === RECENT_MANUAL_NEEDS_PASSWORD_CODE || String(created.msg || '').includes('6')) {
    const fileRecord = await firstExistingBackupFile(api, true)
    expect(fileRecord, created.msg || JSON.stringify(created.body)).toBeTruthy()
    return { owned: false, backupRecord: fileRecord, filePath: fileRecord.filePath, fileName: fileRecord.fileName }
  }
  expect(created.ok, created.msg || JSON.stringify(created.body)).toBeTruthy()
  return undefined
}

defineShopCase(caseById.get('SHOP-SECURITY-001'), async (page) => {
  await test.step('打开数据备份页并检查三类区域', async () => {
    await gotoShopPage(page, '/shop/security/backup')
    await expect(page.getByText('备份文件列表')).toBeVisible()
    await expect(page.getByText('备份记录日志')).toBeVisible()
    await expect(page.getByText('备份文件删除日志')).toBeVisible()
    await expect(page.getByText('备份范围')).toBeVisible()
    await expect(page.getByText('.shopbak 文件')).toBeVisible()
  })
})

defineShopCase(caseById.get('SHOP-SECURITY-002'), async (page) => {
  await test.step('打开数据恢复页并检查文件恢复入口', async () => {
    await gotoShopPage(page, '/shop/security/restore')
    await expect(page.getByText('备份文件列表')).toBeVisible()
    await expect(page.getByText('恢复记录日志')).toBeVisible()
    await expect(page.getByText('备份范围')).toBeVisible()
    await expect(page.getByRole('button', { name: '恢复到此数据库' }).first()).toBeVisible()
  })
})

defineShopCase(caseById.get('SHOP-SECURITY-009'), async (page) => {
  await test.step('创建备份弹窗应展示备份模式、分页模块和模块表名', async () => {
    await gotoShopPage(page, '/shop/security/backup')
    await page.getByRole('button', { name: '用户主动备份' }).click()
    const dialog = page.locator('.el-dialog').filter({ hasText: '创建数据备份' }).last()
    await expect(dialog).toBeVisible()
    await expect(dialog.getByRole('radio', { name: 'Shop 系统数据' })).toBeChecked()
    await expect(dialog.getByRole('radio', { name: '完整系统数据' })).toBeVisible()
    await expect(dialog.getByRole('radio', { name: 'Shop 系统数据' })).toBeVisible()
    await expect(dialog.getByRole('radio', { name: '自定义模块' })).toBeVisible()
    await dialog.locator('.el-radio-button').filter({ hasText: 'Shop 系统数据' }).click()
    await expect(dialog.getByText('Shop 业务数据')).toBeVisible()
    await expect(dialog.getByText('Shop 安全审计数据')).toBeVisible()
    await expect(dialog.getByText('shop_product')).toBeVisible()
    await expect(dialog.getByText('shop_stock_record')).toBeVisible()
    await expect(dialog.getByText('shop_backup_record')).toBeVisible()
    await expect(dialog.locator('.module-pagination').first()).toBeVisible()
  })
})

defineShopCase(caseById.get('SHOP-SECURITY-010'), async (page) => {
  await test.step('执行恢复弹窗应展示恢复模式、分页模块和模块表名', async () => {
    await gotoShopPage(page, '/shop/security/restore')
    await page.getByRole('button', { name: '恢复到此数据库' }).first().click()
    const dialog = page.locator('.el-dialog').filter({ hasText: '执行数据恢复' }).last()
    await expect(dialog).toBeVisible()
    await expect(dialog.getByRole('radio', { name: 'Shop 系统数据' })).toBeChecked()
    await expect(dialog.getByRole('radio', { name: 'Shop 系统数据' })).toBeVisible()
    await expect(dialog.getByRole('radio', { name: '完整系统数据' })).toBeVisible()
    await expect(dialog.getByRole('radio', { name: '自定义模块' })).toBeVisible()
    await dialog.locator('.el-radio-button').filter({ hasText: '完整系统数据' }).click()
    await expect(dialog.getByText('Shop 恢复租户')).toBeVisible()
    await dialog.getByPlaceholder('搜索租户名称，或选择全部租户').click()
    await expect(page.getByRole('option', { name: '全部租户' })).toBeVisible()
    await page.getByRole('option', { name: '全部租户' }).click()
    await expect(dialog.getByText('当前恢复将恢复备份内所有租户的 Shop 数据')).toBeVisible()
    await dialog.locator('.el-radio-button').filter({ hasText: '自定义模块' }).click()
    await expect(dialog.getByText('Shop 恢复租户')).toBeVisible()
    await expect(dialog.getByText('当前恢复将恢复备份内所有租户的 Shop 数据')).toBeVisible()
    await dialog.locator('.el-radio-button').filter({ hasText: 'Shop 系统数据' }).click()
    await expect(dialog.getByText('恢复租户')).toBeVisible()
    await expect(dialog.getByText(/测试（ID：\d+）/)).toBeVisible()
    await expect(dialog.getByText('Shop 恢复租户')).toHaveCount(0)
    await expect(dialog.getByText('Shop 业务数据')).toBeVisible()
    await expect(dialog.getByText('Shop 底座配置')).toBeVisible()
    await expect(dialog.getByText('shop_product')).toBeVisible()
    await expect(dialog.getByText('infra_job')).toBeVisible()
    await expect(dialog.locator('.module-pagination').first()).toBeVisible()
  })
})

defineShopCase(caseById.get('SHOP-SECURITY-013'), async (page, testInfo) => {
  const api = createShopApi(page)
  const cleanupResults = []
  const suffix = `${Date.now()}${Math.random().toString(36).slice(2, 6)}`
  const roleCode = `e2e_shop_sec_${suffix}`
  const userName = `e2esec${suffix}`.slice(0, 30)
  let roleId
  let userId

  try {
    const tenantId = await test.step('Create a role with normal backup and restore permissions only', async () => {
      const id = await api.get('/system/tenant/get-id-by-name', { name: TENANT_NAME })
      roleId = await api.post('/system/role/create', {
        name: `E2E Shop SEC ${suffix}`.slice(0, 30),
        code: roleCode,
        sort: 99,
        status: 0,
        remark: 'E2E role without full system backup and restore permissions'
      })
      await api.post('/system/permission/assign-role-menu', {
        roleId,
        menuIds: [
          SHOP_ROOT_MENU_ID,
          SHOP_SECURITY_MENU_ID,
          SHOP_BACKUP_MENU_ID,
          SHOP_RESTORE_MENU_ID,
          SHOP_BACKUP_CREATE_MENU_ID,
          SHOP_BACKUP_DELETE_MENU_ID,
          SHOP_RESTORE_CREATE_MENU_ID
        ]
      })
      return id
    })

    await test.step('Create a temporary user and assign the limited security role', async () => {
      userId = await api.post('/system/user/create', {
        username: userName,
        nickname: `E2E SEC ${suffix}`.slice(0, 30),
        password: TEMP_USER_PASSWORD,
        remark: 'E2E user without full system backup and restore permissions'
      })
      await api.post('/system/permission/assign-user-role', {
        userId,
        roleIds: [roleId]
      })
    })

    const token = await test.step('Login as the limited user and verify full system permissions are absent', async () => {
      const loginToken = await loginByApi(page, tenantId, userName, TEMP_USER_PASSWORD)
      const permissionInfo = await getPermissionInfoByToken(page, tenantId, loginToken.accessToken)
      const permissions = new Set(permissionInfo.permissions || [])
      const menuIds = new Set(findMenuIds(permissionInfo.menus || []))
      expect(menuIds.has(SHOP_BACKUP_MENU_ID)).toBeTruthy()
      expect(menuIds.has(SHOP_RESTORE_MENU_ID)).toBeTruthy()
      expect(permissions.has('shop:backup:create')).toBeTruthy()
      expect(permissions.has('shop:backup:delete')).toBeTruthy()
      expect(permissions.has('shop:restore:create')).toBeTruthy()
      expect(permissions.has(FULL_SYSTEM_BACKUP_PERMISSION)).toBeFalsy()
      expect(permissions.has(FULL_SYSTEM_RESTORE_PERMISSION)).toBeFalsy()
      return loginToken
    })

    await test.step('Limited security role should not receive full-system module metadata', async () => {
      const modules = await directApiRequest(page, 'GET', '/shop/backup/modules', {
        tenantId,
        token: token.accessToken
      })
      expect(modules.ok, modules.msg || JSON.stringify(modules.body)).toBeTruthy()
      const moduleKeys = new Set((modules.data || []).map((item) => item.key))
      expect(moduleKeys.has('shop_business')).toBeTruthy()
      expect(moduleKeys.has('shop_security')).toBeTruthy()
      expect(moduleKeys.has('full_system')).toBeFalsy()
      expect(moduleKeys.has('system_identity')).toBeFalsy()
      expect(moduleKeys.has('shop_system')).toBeFalsy()

      const schemaVersion = await directApiRequest(page, 'GET', '/shop/backup/current-schema-version', {
        tenantId,
        token: token.accessToken
      })
      expect(schemaVersion.ok, schemaVersion.msg || JSON.stringify(schemaVersion.body)).toBeTruthy()

      const filePage = await directApiRequest(page, 'GET', '/shop/backup/file-page', {
        tenantId,
        token: token.accessToken,
        params: { pageNo: 1, pageSize: 10 }
      })
      expect(filePage.ok, filePage.msg || JSON.stringify(filePage.body)).toBeTruthy()
    })

    await test.step('Full system backup request must be rejected by backend permission check', async () => {
      const created = await directApiRequest(page, 'POST', '/shop/backup/create', {
        tenantId,
        token: token.accessToken,
        data: {
          backupScope: 'full_system',
          moduleKeys: ['full_system'],
          remark: 'E2E full system backup should be denied'
        }
      })
      expect(created.ok).toBeFalsy()
      expect(Number(created.code)).toBe(SYSTEM_BACKUP_PERMISSION_DENIED_CODE)
    })
  } finally {
    if (userId) {
      try {
        await api.delete('/system/user/delete', { id: userId })
        cleanupResults.push(`user ${userId}: 已清理`)
      } catch (error) {
        cleanupResults.push(`user ${userId}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (roleId) {
      try {
        await api.delete('/system/role/delete', { id: roleId })
        cleanupResults.push(`role ${roleId}: 已清理`)
      } catch (error) {
        cleanupResults.push(`role ${roleId}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (cleanupResults.length === 0) {
      cleanupResults.push('完整系统权限用例未创建需要清理的数据')
    }
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-SECURITY-011'), async (page, testInfo) => {
  testInfo.setTimeout(120000)
  const api = createShopApi(page)
  const backupPassword = process.env.E2E_SHOP_BACKUP_PASSWORD
  test.skip(!backupPassword, '需要通过 -BackupPassword 或 E2E_SHOP_BACKUP_PASSWORD 提供备份/数据库密码后执行恢复成功闭环')

  const cleanupResults = []
  const categoryName = uniqueName('E2E恢复分类')
  const productName = uniqueName('E2E恢复商品')
  const changedProductName = `${productName}-已改乱`
  const backupRemark = uniqueName('E2E恢复成功备份')
  const restoreRemark = uniqueName('E2E恢复成功执行')
  let categoryId
  let productId
  let backupId
  let backupRecord
  let restoreId

  try {
    await test.step('准备测试分类和商品并创建手动备份', async () => {
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 51,
        status: 0,
        remark: 'E2E 恢复成功分类'
      })
      productId = await api.createProduct({
        name: productName,
        categoryId,
        salePrice: 18.8,
        stockCount: 7,
        warningStockCount: 2,
        status: 0,
        sort: 1,
        remark: 'E2E 恢复成功商品'
      })

      const created = await api.createBackupRaw({
        remark: backupRemark,
        databasePassword: backupPassword,
        backupScope: 'custom',
        moduleKeys: ['shop_business']
      })
      expect(created.ok, created.msg || JSON.stringify(created.body)).toBeTruthy()
      backupId = created.data
      await expect
        .poll(
          async () => {
            backupRecord = await findBackupRecord(api, backupId)
            return backupRecord?.status
          },
          { timeout: 30000 }
        )
        .toBe(BACKUP_SUCCESS)
      backupRecord = await findBackupRecord(api, backupId, backupRecord?.fileName)
      expect(backupRecord?.fileExists).toBeTruthy()
      expect(backupRecord?.fileName).toMatch(/\.shopbak$/)
    })

    await test.step('修改商品数据并确认商品信息页显示修改后的状态', async () => {
      const product = await api.getProduct(productId)
      await api.updateProduct(
        updateProductSnapshot(product, {
          name: changedProductName,
          stockCount: 1,
          remark: 'E2E 已改乱，等待恢复'
        })
      )
      await assertProductVisibleInPage(page, changedProductName, 1)
    })

    await test.step('从数据恢复页选择备份文件并只恢复 Shop 业务数据模块', async () => {
      await gotoShopPage(page, '/shop/security/restore')
      await page.getByPlaceholder('请输入文件名称').fill(backupRecord.fileName)
      await page.getByRole('button', { name: '搜索' }).first().click()
      const row = tableRow(page, backupRecord.fileName)
      await expect(row).toBeVisible()
      await row.getByRole('button', { name: '恢复到此数据库' }).click()

      const dialog = page.locator('.el-dialog').filter({ hasText: '执行数据恢复' }).last()
      await expect(dialog).toBeVisible()
      await expect(dialog.getByRole('radio', { name: 'Shop 系统数据' })).toBeVisible()
      await selectOnlyShopBusinessRestoreModule(dialog)
      await dialog.getByPlaceholder('加密备份需要输入数据库密码').fill(backupPassword)
      await dialog.getByPlaceholder('请输入恢复备注').fill(restoreRemark)

      const restorePromise = waitForShopResponse(page, '/shop/restore/create', 'POST')
      await dialog.getByRole('button', { name: '确定恢复' }).click()
      await clickMessageBoxConfirm(page)
      const restoreResp = await restorePromise
      restoreId = restoreResp?.id
      expect(restoreId).toBeTruthy()
    })

    await test.step('恢复记录应成功且业务数据回到备份快照', async () => {
      await expect
        .poll(
          async () => {
            const restorePage = await api.getRestorePage({ pageNo: 1, pageSize: 50 })
            return (restorePage.list || []).find((item) => Number(item.id) === Number(restoreId))?.status
          },
          { timeout: 30000 }
        )
        .toBe(BACKUP_SUCCESS)

      const restorePage = await api.getRestorePage({ pageNo: 1, pageSize: 50 })
      const restoreRecord = (restorePage.list || []).find((item) => Number(item.id) === Number(restoreId))
      expect(restoreRecord).toBeTruthy()
      expect(restoreRecord.beforeBackupRecordId).toBeTruthy()
      expect(String(restoreRecord.filePath || '')).toContain(backupRecord.fileName)

      const restoredProduct = await api.getProduct(productId)
      expect(restoredProduct.name).toBe(productName)
      expect(Number(restoredProduct.stockCount)).toBe(7)
      expect(restoredProduct.remark).toBe('E2E 恢复成功商品')
      await assertProductVisibleInPage(page, productName, 7)
    })
  } finally {
    if (backupRecord?.filePath) {
      try {
        await api.deleteBackupFile(backupRecord.filePath)
        cleanupResults.push(`手动备份文件 ${backupRecord.fileName}: 已清理`)
      } catch (error) {
        cleanupResults.push(`手动备份文件 ${backupRecord.fileName}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (productId) {
      try {
        await api.deleteProduct(productId)
        cleanupResults.push(`商品 ${productId}: 已清理`)
      } catch (error) {
        cleanupResults.push(`商品 ${productId}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (categoryId) {
      try {
        await api.deleteCategory(categoryId)
        cleanupResults.push(`分类 ${categoryId}: 已清理`)
      } catch (error) {
        cleanupResults.push(`分类 ${categoryId}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (cleanupResults.length === 0) {
      cleanupResults.push('恢复成功闭环用例未创建需清理的数据')
    }
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-SECURITY-014'), async (page, testInfo) => {
  testInfo.setTimeout(120000)
  const api = createShopApi(page)
  const backupPassword = process.env.E2E_SHOP_BACKUP_PASSWORD
  test.skip(!backupPassword, '需要通过 -BackupPassword 或 E2E_SHOP_BACKUP_PASSWORD 提供备份/数据库密码后执行当前租户恢复边界用例')

  const cleanupResults = []
  const categoryName = uniqueName('E2E当前租户恢复分类')
  const productName = uniqueName('E2E当前租户恢复商品')
  const changedProductName = `${productName}-已改租户边界`
  const backupRemark = uniqueName('E2E当前租户恢复备份')
  const restoreRemark = uniqueName('E2E当前租户恢复执行')
  let categoryId
  let productId
  let backupId
  let backupRecord
  let restoreId

  try {
    await test.step('准备当前租户测试数据并创建 Shop 业务备份', async () => {
      categoryId = await api.createCategory({
        name: categoryName,
        parentId: 0,
        sort: 53,
        status: 0,
        remark: 'E2E 当前租户恢复分类'
      })
      productId = await api.createProduct({
        name: productName,
        categoryId,
        salePrice: 21.6,
        stockCount: 9,
        warningStockCount: 2,
        status: 0,
        sort: 1,
        remark: 'E2E 当前租户恢复商品'
      })

      const created = await api.createBackupRaw({
        remark: backupRemark,
        databasePassword: backupPassword,
        backupScope: 'custom',
        moduleKeys: ['shop_business']
      })
      expect(created.ok, created.msg || JSON.stringify(created.body)).toBeTruthy()
      backupId = created.data
      await expect
        .poll(
          async () => {
            backupRecord = await findBackupRecord(api, backupId)
            return backupRecord?.status
          },
          { timeout: 30000 }
        )
        .toBe(BACKUP_SUCCESS)
      backupRecord = await findBackupRecord(api, backupId, backupRecord?.fileName)
      expect(backupRecord?.fileExists).toBeTruthy()
    })

    await test.step('修改商品并在恢复弹窗确认显示当前租户名称和 ID', async () => {
      const product = await api.getProduct(productId)
      await api.updateProduct(
        updateProductSnapshot(product, {
          name: changedProductName,
          stockCount: 2,
          remark: 'E2E 当前租户恢复前已修改'
        })
      )
      await assertProductVisibleInPage(page, changedProductName, 2)

      await gotoShopPage(page, '/shop/security/restore')
      await page.getByPlaceholder('请输入文件名称').fill(backupRecord.fileName)
      await page.getByRole('button', { name: '搜索' }).first().click()
      const row = tableRow(page, backupRecord.fileName)
      await expect(row).toBeVisible()
      await row.getByRole('button', { name: '恢复到此数据库' }).click()
      const dialog = page.locator('.el-dialog').filter({ hasText: '执行数据恢复' }).last()
      await expect(dialog).toBeVisible()
      await expect(dialog.getByText('恢复租户')).toBeVisible()
      await expect(dialog.getByText(/测试（ID：\d+）/)).toBeVisible()
      await expect(dialog.getByText('Shop 恢复租户')).toHaveCount(0)
      await dialog.getByRole('button', { name: '取消' }).click()
    })

    await test.step('请求中带其他租户 ID 时仍只恢复当前租户 Shop 数据', async () => {
      const restoreResp = await api.createRestoreRaw({
        filePath: backupRecord.filePath,
        databasePassword: backupPassword,
        restoreMode: 'shop_system',
        restoreTenantId: 999999,
        moduleKeys: ['shop_business'],
        remark: restoreRemark
      })
      expect(restoreResp.ok, restoreResp.msg || JSON.stringify(restoreResp.body)).toBeTruthy()
      restoreId = restoreResp.data?.id || restoreResp.data
      expect(restoreId).toBeTruthy()

      await expect
        .poll(
          async () => {
            const restorePage = await api.getRestorePage({ pageNo: 1, pageSize: 50 })
            return (restorePage.list || []).find((item) => Number(item.id) === Number(restoreId))?.status
          },
          { timeout: 30000 }
        )
        .toBe(BACKUP_SUCCESS)

      const restoredProduct = await api.getProduct(productId)
      expect(restoredProduct.name).toBe(productName)
      expect(Number(restoredProduct.stockCount)).toBe(9)
      expect(restoredProduct.remark).toBe('E2E 当前租户恢复商品')
      await assertProductVisibleInPage(page, productName, 9)
    })
  } finally {
    if (backupRecord?.filePath) {
      try {
        await api.deleteBackupFile(backupRecord.filePath)
        cleanupResults.push(`手动备份文件 ${backupRecord.fileName}: 已清理`)
      } catch (error) {
        cleanupResults.push(`手动备份文件 ${backupRecord.fileName}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (productId) {
      try {
        await api.deleteProduct(productId)
        cleanupResults.push(`商品 ${productId}: 已清理`)
      } catch (error) {
        cleanupResults.push(`商品 ${productId}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (categoryId) {
      try {
        await api.deleteCategory(categoryId)
        cleanupResults.push(`分类 ${categoryId}: 已清理`)
      } catch (error) {
        cleanupResults.push(`分类 ${categoryId}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (cleanupResults.length === 0) {
      cleanupResults.push('当前租户恢复边界用例未创建需清理的数据')
    }
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-SECURITY-012'), async (page, testInfo) => {
  testInfo.setTimeout(120000)
  const api = createShopApi(page)
  const backupPassword = process.env.E2E_SHOP_BACKUP_PASSWORD
  test.skip(!backupPassword, '需要通过 -BackupPassword 或 E2E_SHOP_BACKUP_PASSWORD 提供备份/数据库密码后执行 scoped 恢复成功闭环')

  const cleanupResults = []
  const backupRemark = uniqueName('E2E完整备份Scoped恢复')
  const restoreRemark = uniqueName('E2EShop系统Scoped恢复')
  let backupId
  let backupRecord
  let restoreId

  try {
    await test.step('创建完整系统手动备份并确认真实文件存在', async () => {
      const created = await api.createBackupRaw({
        remark: backupRemark,
        databasePassword: backupPassword,
        backupScope: 'full_system',
        moduleKeys: ['full_system']
      })
      expect(created.ok, created.msg || JSON.stringify(created.body)).toBeTruthy()
      backupId = created.data
      await expect
        .poll(
          async () => {
            backupRecord = await findBackupRecord(api, backupId)
            return backupRecord?.status
          },
          { timeout: 30000 }
        )
        .toBe(BACKUP_SUCCESS)
      backupRecord = await findBackupRecord(api, backupId, backupRecord?.fileName)
      expect(backupRecord?.fileExists).toBeTruthy()
      expect(backupRecord?.fileName).toMatch(/\.shopbak$/)
      const filePage = await api.getBackupFilePage({ pageNo: 1, pageSize: 50, fileName: backupRecord.fileName })
      const fileRow = (filePage.list || []).find((item) => item.filePath === backupRecord.filePath)
      expect(fileRow?.backupScope).toBe('full_system')
    })

    await test.step('从恢复页选择完整备份文件并只恢复 Shop 底座配置和系统字典模块', async () => {
      await gotoShopPage(page, '/shop/security/restore')
      await page.getByPlaceholder('请输入文件名称').fill(backupRecord.fileName)
      await page.getByRole('button', { name: '搜索' }).first().click()
      const row = tableRow(page, backupRecord.fileName)
      await expect(row).toBeVisible()
      await row.getByRole('button', { name: '恢复到此数据库' }).click()

      const dialog = page.locator('.el-dialog').filter({ hasText: '执行数据恢复' }).last()
      await expect(dialog).toBeVisible()
      await selectShopSystemAndDictRestoreModules(dialog)
      await dialog.getByPlaceholder('加密备份需要输入数据库密码').fill(backupPassword)
      await dialog.getByPlaceholder('请输入恢复备注').fill(restoreRemark)

      const restorePromise = waitForShopResponse(page, '/shop/restore/create', 'POST')
      await dialog.getByRole('button', { name: '确定恢复' }).click()
      await clickMessageBoxConfirm(page)
      const restoreResp = await restorePromise
      restoreId = restoreResp?.id
      expect(restoreId).toBeTruthy()
    })

    await test.step('恢复记录成功且未因全库字典行主键冲突失败', async () => {
      await expect
        .poll(
          async () => {
            const restorePage = await api.getRestorePage({ pageNo: 1, pageSize: 50 })
            return (restorePage.list || []).find((item) => Number(item.id) === Number(restoreId))?.status
          },
          { timeout: 30000 }
        )
        .toBe(BACKUP_SUCCESS)

      const restorePage = await api.getRestorePage({ pageNo: 1, pageSize: 50 })
      const restoreRecord = (restorePage.list || []).find((item) => Number(item.id) === Number(restoreId))
      expect(restoreRecord).toBeTruthy()
      expect(restoreRecord.beforeBackupRecordId).toBeTruthy()
      expect(String(restoreRecord.filePath || '')).toContain(backupRecord.fileName)
      expect(String(restoreRecord.failReason || '')).not.toContain('Duplicate entry')
    })
  } finally {
    if (backupRecord?.filePath) {
      try {
        await api.deleteBackupFile(backupRecord.filePath)
        cleanupResults.push(`完整系统手动备份文件 ${backupRecord.fileName}: 已清理`)
      } catch (error) {
        cleanupResults.push(`完整系统手动备份文件 ${backupRecord.fileName}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (cleanupResults.length === 0) {
      cleanupResults.push('完整备份 scoped 恢复用例未创建需要清理的手动备份文件')
    }
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-SECURITY-003'), async (page, testInfo) => {
  const api = createShopApi(page)
  const remark = uniqueName('E2E手动备份')
  const backupPassword = process.env.E2E_SHOP_BACKUP_PASSWORD
  let backupId
  let backupRecord
  let fileDeleted = false
  const cleanupResults = []

  const findBackupRecord = async () => {
    const pageData = await api.getBackupPage({ pageNo: 1, pageSize: 50, fileName: backupRecord?.fileName })
    return pageData.list.find((item) => item.id === backupId)
  }

  try {
    await test.step('创建手动备份并处理 6 小时重复备份密码分支', async () => {
      let created = await api.createBackupRaw({ remark, databasePassword: backupPassword })
      if (!created.ok && (Number(created.code) === 1080008008 || String(created.msg || '').includes('6 小时内'))) {
        test.skip(!backupPassword, '6 小时内已有未删除手动备份，未提供 E2E_SHOP_BACKUP_PASSWORD，跳过真实备份创建场景')
        created = await api.createBackupRaw({ remark, databasePassword: backupPassword })
      }
      expect(created.ok, created.msg || JSON.stringify(created.body)).toBeTruthy()
      backupId = created.data
      expect(backupId).toBeTruthy()
    })

    await test.step('备份记录应成功、加密、包含真实文件路径和当前版本', async () => {
      await expect
        .poll(
          async () => {
            backupRecord = await findBackupRecord()
            return backupRecord?.status
          },
          { timeout: 30000 }
        )
        .toBe(20)
      backupRecord = await findBackupRecord()
      expect(backupRecord).toBeTruthy()
      expect(backupRecord.fileName).toMatch(/\.shopbak$/)
      expect(backupRecord.filePath).toContain(backupRecord.fileName)
      expect(backupRecord.encrypted).toBeTruthy()
      expect(backupRecord.fileExists).toBeTruthy()
      expect(Number(backupRecord.fileSize)).toBeGreaterThan(0)
      expect(backupRecord.remark).toBe(remark)
      const currentSchemaVersion = await api.getCurrentSchemaVersion()
      expect(backupRecord.schemaVersion).toBe(currentSchemaVersion)
    })

    await test.step('备份文件列表应展示该真实 .shopbak 文件', async () => {
      const filePage = await api.getBackupFilePage({ pageNo: 1, pageSize: 50, fileName: backupRecord.fileName })
      const fileRecord = filePage.list.find(
        (item) => item.fileName === backupRecord.fileName && item.filePath === backupRecord.filePath
      )
      expect(fileRecord).toBeTruthy()
      expect(fileRecord.recordId).toBe(backupId)
      expect(fileRecord.encrypted).toBeTruthy()
      expect(fileRecord.fileExists).toBeTruthy()
      expect(fileRecord.backupScope).toBe('shop_system')
      expect(fileRecord.backupFormatVersion).toBe(backupRecord.backupFormatVersion)
      expect(fileRecord.schemaVersion).toBe(backupRecord.schemaVersion)
    })

    await test.step('删除真实备份文件后文件列表消失、备份记录 fileExists 回落并写入备份文件删除日志', async () => {
      await api.deleteBackupFile(backupRecord.filePath)
      fileDeleted = true
      await expect
        .poll(async () => {
          const filePage = await api.getBackupFilePage({ pageNo: 1, pageSize: 50, fileName: backupRecord.fileName })
          return filePage.list.some((item) => item.filePath === backupRecord.filePath)
        })
        .toBeFalsy()

      const afterDeleteRecord = await findBackupRecord()
      expect(afterDeleteRecord).toBeTruthy()
      expect(afterDeleteRecord.fileExists).toBeFalsy()

      const deleteRecordPage = await api.getBackupDeleteRecordPage({ pageNo: 1, pageSize: 20 })
      const deleteRecord = deleteRecordPage.list.find((item) => String(item.fileList || '').includes(backupRecord.fileName))
      expect(deleteRecord).toBeTruthy()
      expect(Number(deleteRecord.fileCount)).toBeGreaterThanOrEqual(1)
      expect(String(deleteRecord.remark || '')).toContain(backupRecord.fileName)
    })
  } finally {
    if (backupRecord?.filePath && !fileDeleted) {
      try {
        await api.deleteBackupFile(backupRecord.filePath)
        cleanupResults.push(`备份文件 ${backupRecord.fileName}: 已清理`)
      } catch (error) {
        cleanupResults.push(`备份文件 ${backupRecord.fileName}: 清理跳过或失败（${error.message || error}）`)
      }
    }
    if (cleanupResults.length === 0) {
      cleanupResults.push('备份生命周期用例保留备份记录和备份文件删除日志作为审计证据')
    }
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-SECURITY-004'), async (page, testInfo) => {
  const api = createShopApi(page)
  const remark = uniqueName('E2E重复备份密码保护')
  let ownedBackup
  let backupRecord
  const cleanupResults = []

  try {
    await test.step('准备或复用一个 6 小时内的手动备份文件', async () => {
      const created = await api.createBackupRaw({ remark })
      if (created.ok) {
        ownedBackup = true
        const backupId = created.data
        await expect
          .poll(
            async () => {
              backupRecord = await findBackupRecord(api, backupId)
              return backupRecord?.status
            },
            { timeout: 30000 }
          )
          .toBe(BACKUP_SUCCESS)
        backupRecord = await findBackupRecord(api, backupId, backupRecord?.fileName)
      } else {
        expect(Number(created.code), created.msg || JSON.stringify(created.body)).toBe(RECENT_MANUAL_NEEDS_PASSWORD_CODE)
        backupRecord = await firstExistingBackupFile(api, true)
      }
      expect(backupRecord?.filePath).toBeTruthy()
      expect(backupRecord?.fileExists).toBeTruthy()
    })

    await test.step('已有未删除手动备份时再次不传数据库密码应失败且不破坏文件', async () => {
      const repeated = await api.createBackupRaw({ remark: uniqueName('E2E重复备份无密码') })
      expect(repeated.ok).toBeFalsy()
      expect(Number(repeated.code)).toBe(RECENT_MANUAL_NEEDS_PASSWORD_CODE)

      const filePage = await api.getBackupFilePage({ pageNo: 1, pageSize: 50, fileName: backupRecord.fileName })
      expect(filePage.list.some((item) => item.filePath === backupRecord.filePath && item.fileExists)).toBeTruthy()
    })
  } finally {
    if (ownedBackup && backupRecord?.filePath) {
      try {
        await api.deleteBackupFile(backupRecord.filePath)
        cleanupResults.push(`备份文件 ${backupRecord.fileName}: 已清理`)
      } catch (error) {
        cleanupResults.push(`备份文件 ${backupRecord.fileName}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (cleanupResults.length === 0) {
      cleanupResults.push('重复备份密码保护用例未创建需清理的新备份文件')
    }
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-SECURITY-005'), async (page, testInfo) => {
  const api = createShopApi(page)
  const backupPassword = process.env.E2E_SHOP_BACKUP_PASSWORD
  let prepared
  const cleanupResults = []

  try {
    prepared = await test.step('准备真实存在的加密备份文件', async () => {
      return await createBackupOrReuseRecent(api, uniqueName('E2E恢复密码校验备份'), backupPassword)
    })
    test.skip(!prepared?.filePath, '未能准备真实备份文件，跳过恢复密码校验')

    await test.step('错误数据库密码不能通过恢复前校验且不会产生恢复记录', async () => {
      const beforeRestorePage = await api.getRestorePage({ pageNo: 1, pageSize: 1 })
      const failed = await api.validateRestorePasswordRaw({
        filePath: prepared.filePath,
        databasePassword: `wrong-e2e-password-${Date.now()}`,
        remark: 'E2E 错误恢复密码校验'
      })
      expect(failed.ok).toBeFalsy()
      expect(Number(failed.code)).toBe(RESTORE_FAILED_CODE)

      const afterRestorePage = await api.getRestorePage({ pageNo: 1, pageSize: 1 })
      expect(Number(afterRestorePage.total)).toBe(Number(beforeRestorePage.total))
    })
  } finally {
    if (prepared?.owned && prepared.filePath) {
      try {
        await api.deleteBackupFile(prepared.filePath)
        cleanupResults.push(`备份文件 ${prepared.fileName}: 已清理`)
      } catch (error) {
        cleanupResults.push(`备份文件 ${prepared.fileName}: 清理失败或跳过（${error.message || error}）`)
      }
    }
    if (cleanupResults.length === 0) {
      cleanupResults.push('恢复密码校验用例未创建需清理的新备份文件')
    }
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-SECURITY-006'), async (page, testInfo) => {
  testInfo.setTimeout(90000)
  const api = createShopApi(page)
  let triggerStartedAt = 0
  let autoBackupFile

  await test.step('触发 Shop 数据定时备份任务', async () => {
    const job = await findShopJob(api, 'shopAutoBackupJob')
    triggerStartedAt = Date.now()
    await api.triggerShopJob(job.id)
  })

  await test.step('磁盘应生成系统级自动备份文件', async () => {
    await expect
      .poll(
        async () => {
          const autoDir = path.join(backupRootDir(), 'auto')
          if (!fs.existsSync(autoDir)) return ''
          const candidates = []
          for (const month of fs.readdirSync(autoDir)) {
            const monthDir = path.join(autoDir, month)
            if (!fs.statSync(monthDir).isDirectory()) continue
            for (const fileName of fs.readdirSync(monthDir)) {
              if (!fileName.endsWith('.shopbak')) continue
              const filePath = path.join(monthDir, fileName)
              const stat = fs.statSync(filePath)
              if (stat.mtimeMs >= triggerStartedAt - 5000) {
                candidates.push({ fileName, filePath, mtimeMs: stat.mtimeMs, size: stat.size })
              }
            }
          }
          candidates.sort((left, right) => right.mtimeMs - left.mtimeMs)
          autoBackupFile = candidates[0]
          return autoBackupFile?.fileName || ''
        },
        { timeout: BACKUP_JOB_POLL_TIMEOUT }
      )
      .toBeTruthy()

    expect(autoBackupFile.fileName).toMatch(/\.shopbak$/)
    expect(autoBackupFile.size).toBeGreaterThan(0)
  })

  await test.step('当前租户数据安全页不显示系统级自动备份记录和文件', async () => {
    const recordPage = await api.getBackupPage({ pageNo: 1, pageSize: 50, fileName: autoBackupFile.fileName })
    expect((recordPage.list || []).some((item) => item.fileName === autoBackupFile.fileName)).toBeFalsy()

    const filePage = await api.getBackupFilePage({ pageNo: 1, pageSize: 50, fileName: autoBackupFile.fileName })
    expect((filePage.list || []).some((item) => item.fileName === autoBackupFile.fileName)).toBeFalsy()
  })

  await test.step('用户删除接口必须拒绝删除系统自动备份文件', async () => {
    const deleted = await api.deleteBackupFileRaw(autoBackupFile.filePath)
    expect(deleted.ok).toBeFalsy()
    expect(Number(deleted.code)).toBe(DELETE_ONLY_MANUAL_CODE)
    expect(fs.existsSync(autoBackupFile.filePath)).toBeTruthy()
  })
})

defineShopCase(caseById.get('SHOP-SECURITY-007'), async (page, testInfo) => {
  testInfo.setTimeout(90000)
  const api = createShopApi(page)
  const expiredMonth = '2000-01'
  const expiredFileName = `e2e-expired-${Date.now()}-${Math.random().toString(36).slice(2, 7)}.shopbak`
  const expiredDir = path.join(backupRootDir(), 'auto', expiredMonth)
  const expiredFilePath = path.join(expiredDir, expiredFileName)
  const cleanupResults = []
  let cleanupJob

  try {
    await test.step('准备 auto 旧月份过期备份文件', async () => {
      fs.mkdirSync(expiredDir, { recursive: true })
      fs.writeFileSync(expiredFilePath, `E2E expired backup placeholder ${new Date().toISOString()}`)
      expect(fs.existsSync(expiredFilePath)).toBeTruthy()
    })

    await test.step('触发 Shop 过期备份清理任务', async () => {
      cleanupJob = await findShopJob(api, 'shopBackupCleanupJob')
      await api.triggerShopJob(cleanupJob.id)
    })

    await test.step('过期文件应被删除且租户删除日志不显示系统级清理记录', async () => {
      await expect.poll(async () => fs.existsSync(expiredFilePath), { timeout: BACKUP_JOB_POLL_TIMEOUT }).toBeFalsy()

      await expect
        .poll(
          async () => {
            const logPage = await api.getShopJobLogPage({ pageNo: 1, pageSize: 20, jobId: cleanupJob.id })
            return (logPage.list || []).some((item) => Number(item.jobId) === Number(cleanupJob.id))
          },
          { timeout: BACKUP_JOB_POLL_TIMEOUT }
        )
        .toBeTruthy()

      const deleteRecordPage = await api.getBackupDeleteRecordPage({
        pageNo: 1,
        pageSize: 100,
        source: SYSTEM_CLEANUP_DELETE_SOURCE
      })
      expect((deleteRecordPage.list || []).some((item) => String(item.fileList || '').includes(expiredFileName))).toBeFalsy()
    })
  } finally {
    if (fs.existsSync(expiredFilePath)) {
      fs.rmSync(expiredFilePath, { force: true })
      cleanupResults.push(`过期备份文件 ${expiredFileName}: 已清理`)
    } else {
      cleanupResults.push(`过期备份文件 ${expiredFileName}: 已由系统清理`)
    }
    await testInfo.attach('cleanup-results.txt', {
      body: cleanupResults.join('\n'),
      contentType: 'text/plain'
    })
  }
})

defineShopCase(caseById.get('SHOP-SECURITY-008'), async (page) => {
  const api = createShopApi(page)
  const job = await findShopJob(api, 'shopBackupCleanupJob')

  await test.step('预触发一次清理，消化历史过期备份文件', async () => {
    await api.triggerShopJob(job.id)
    await expect
      .poll(
        async () => {
          const logPage = await api.getShopJobLogPage({ pageNo: 1, pageSize: 20, jobId: job.id })
          return (logPage.list || []).some((item) => Number(item.jobId) === Number(job.id))
        },
        { timeout: BACKUP_JOB_POLL_TIMEOUT }
      )
      .toBeTruthy()
  })

  const beforePage = await api.getBackupDeleteRecordPage({
    pageNo: 1,
    pageSize: 20,
    source: SYSTEM_CLEANUP_DELETE_SOURCE
  })
  const beforeMaxId = Math.max(0, ...(beforePage.list || []).map((item) => Number(item.id) || 0))

  await test.step('无过期文件时再次触发清理', async () => {
    await api.triggerShopJob(job.id)
  })

  await test.step('应写入底座调度日志但当前租户删除日志不新增系统级记录', async () => {
    await expect
      .poll(
        async () => {
          const logPage = await api.getShopJobLogPage({ pageNo: 1, pageSize: 20, jobId: job.id })
          return (logPage.list || []).some((item) => Number(item.jobId) === Number(job.id))
        },
        { timeout: BACKUP_JOB_POLL_TIMEOUT }
      )
      .toBeTruthy()

    const deleteRecordPage = await api.getBackupDeleteRecordPage({
      pageNo: 1,
      pageSize: 20,
      source: SYSTEM_CLEANUP_DELETE_SOURCE
    })
    expect((deleteRecordPage.list || []).some((item) => Number(item.id) > beforeMaxId)).toBeFalsy()
  })
})
