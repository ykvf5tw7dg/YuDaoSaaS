import fs from 'node:fs'
import path from 'node:path'
import { fileURLToPath } from 'node:url'
import { loadCases } from './cases.mjs'

const e2eRoot = path.resolve(path.dirname(fileURLToPath(import.meta.url)), '..')
const cases = loadCases(e2eRoot)
const caseById = new Map(cases.map((item) => [item.id, item]))

const escapeHtml = (value) =>
  String(value ?? '')
    .replaceAll('&', '&amp;')
    .replaceAll('<', '&lt;')
    .replaceAll('>', '&gt;')
    .replaceAll('"', '&quot;')
    .replaceAll("'", '&#39;')

const statusText = (status) => {
  if (status === 'passed') return '成功'
  if (status === 'failed' || status === 'timedOut' || status === 'interrupted') return '失败'
  if (status === 'skipped') return '跳过'
  return status || '未知'
}

const normalizeStatus = (status) => {
  if (status === 'passed') return 'passed'
  if (status === 'skipped') return 'skipped'
  return 'failed'
}

const collectSpecs = (suites = [], result = []) => {
  for (const suite of suites) {
    for (const spec of suite.specs || []) {
      const testResult = spec.tests?.[0]?.results?.[0] || {}
      const id = spec.title.match(/^(SHOP-[A-Z]+-\d+)/)?.[1]
      const item = id ? caseById.get(id) : undefined
      result.push({
        id,
        title: item?.title || spec.title,
        module: item?.module || 'unknown',
        moduleName: item?.moduleName || '未分类',
        steps: item?.steps || [],
        expected: item?.expected || '',
        status: normalizeStatus(testResult.status),
        rawStatus: testResult.status || 'unknown',
        duration: testResult.duration || 0,
        error: testResult.error?.message || testResult.errors?.[0]?.message || '',
        attachments: testResult.attachments || []
      })
    }
    collectSpecs(suite.suites || [], result)
  }
  return result
}

const relativeLink = (reportDir, filePath) =>
  path.relative(reportDir, filePath).replaceAll(path.sep, '/')

const attachmentLinks = (reportDir, attachments) =>
  attachments
    .filter((attachment) => attachment.path)
    .map((attachment) => {
      const href = relativeLink(reportDir, attachment.path)
      return `<li><a href="${escapeHtml(href)}">${escapeHtml(attachment.name || path.basename(attachment.path))}</a></li>`
    })
    .join('')

export const generateReport = ({ reportDir, moduleKey, moduleLabel, startedAt, finishedAt, exitCode }) => {
  const rawPath = path.join(reportDir, 'playwright-results.json')
  const raw = JSON.parse(fs.readFileSync(rawPath, 'utf8'))
  const rows = collectSpecs(raw.suites || [])
  const total = rows.length
  const passed = rows.filter((row) => row.status === 'passed').length
  const skipped = rows.filter((row) => row.status === 'skipped').length
  const failed = rows.filter((row) => row.status === 'failed').length
  const cleanupText = '会写入业务数据的用例会在自身 finally 清理测试订单、会员、商品和分类，并把 cleanup-results.txt 作为附件写入报告；只读用例不产生业务测试数据。'

  const htmlRows = rows
    .map((row) => {
      const actual =
        row.status === 'passed'
          ? '实际结果符合预期。'
          : row.status === 'skipped'
            ? '用例被跳过，未执行断言。'
            : `实际结果未达到预期。${row.error ? `失败原因：${row.error}` : ''}`
      const attachments = attachmentLinks(reportDir, row.attachments)
      return `
        <article class="case-card" data-status="${row.status}">
          <div class="case-head">
            <div>
              <div class="case-id">${escapeHtml(row.id || '-')} · ${escapeHtml(row.moduleName)}</div>
              <h2>${escapeHtml(row.title)}</h2>
            </div>
            <span class="badge ${row.status}">${statusText(row.rawStatus)}</span>
          </div>
          <dl class="meta">
            <div><dt>耗时</dt><dd>${row.duration} ms</dd></div>
            <div><dt>模块</dt><dd>${escapeHtml(row.moduleName)}</dd></div>
          </dl>
          <details>
            <summary>查看步骤、预期、实际和证据</summary>
            <h3>测试步骤</h3>
            <ol>${row.steps.map((step) => `<li>${escapeHtml(step)}</li>`).join('')}</ol>
            <h3>预期结果</h3>
            <p>${escapeHtml(row.expected)}</p>
            <h3>实际结果</h3>
            <p>${escapeHtml(actual)}</p>
            <h3>失败原因</h3>
            <p>${row.error ? escapeHtml(row.error) : '无'}</p>
            <h3>附件</h3>
            ${attachments ? `<ul>${attachments}</ul>` : '<p>无附件。失败时这里会出现截图、trace 或 console 记录。</p>'}
          </details>
        </article>`
    })
    .join('\n')

  const html = `<!doctype html>
<html lang="zh-CN">
<head>
  <meta charset="utf-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Shop E2E 测试报告</title>
  <style>
    body { margin: 0; font-family: Arial, "Microsoft YaHei", sans-serif; background: #f5f7fb; color: #172033; }
    header { background: #172033; color: #fff; padding: 28px 40px; }
    main { max-width: 1180px; margin: 0 auto; padding: 24px; }
    h1 { margin: 0 0 12px; font-size: 28px; }
    h2 { margin: 4px 0 0; font-size: 18px; }
    h3 { margin: 18px 0 8px; font-size: 15px; }
    .summary { display: grid; grid-template-columns: repeat(5, minmax(0, 1fr)); gap: 12px; margin: 20px 0; }
    .summary-card, .case-card, .note { background: #fff; border: 1px solid #dde4f0; border-radius: 8px; padding: 18px; box-shadow: 0 1px 2px rgba(16, 24, 40, .04); }
    .summary-card strong { display: block; font-size: 26px; margin-top: 4px; }
    .filters { display: flex; gap: 10px; margin: 18px 0; }
    button { border: 1px solid #c6d1e1; background: #fff; border-radius: 6px; padding: 8px 14px; cursor: pointer; }
    button.active { background: #2563eb; border-color: #2563eb; color: #fff; }
    .case-card { margin-bottom: 14px; }
    .case-head { display: flex; justify-content: space-between; gap: 16px; align-items: flex-start; }
    .case-id { color: #5b6b86; font-size: 13px; }
    .badge { border-radius: 999px; padding: 5px 10px; font-size: 13px; white-space: nowrap; }
    .badge.passed { background: #dcfce7; color: #166534; }
    .badge.failed { background: #fee2e2; color: #991b1b; }
    .badge.skipped { background: #fef3c7; color: #92400e; }
    .meta { display: flex; gap: 28px; margin: 14px 0; }
    .meta div { display: grid; gap: 3px; }
    dt { color: #64748b; font-size: 12px; }
    dd { margin: 0; }
    summary { cursor: pointer; color: #2563eb; font-weight: 600; }
    li { margin: 6px 0; }
    .hidden { display: none; }
    .run-meta { color: #d6e0f0; line-height: 1.7; }
    a { color: #1d4ed8; }
  </style>
</head>
<body>
  <header>
    <h1>Shop 管理后台 E2E 测试报告</h1>
    <div class="run-meta">
      模块：${escapeHtml(moduleLabel)} ｜ 开始：${escapeHtml(startedAt)} ｜ 结束：${escapeHtml(finishedAt)} ｜ 退出码：${exitCode}
    </div>
  </header>
  <main>
    <section class="summary">
      <div class="summary-card">总用例<strong>${total}</strong></div>
      <div class="summary-card">成功<strong>${passed}</strong></div>
      <div class="summary-card">跳过<strong>${skipped}</strong></div>
      <div class="summary-card">失败<strong>${failed}</strong></div>
      <div class="summary-card">模块<strong>${escapeHtml(moduleKey)}</strong></div>
    </section>
    <section class="note">
      <strong>数据清理：</strong>${escapeHtml(cleanupText)}
    </section>
    <section class="filters">
      <button class="active" data-filter="all">全部</button>
      <button data-filter="passed">成功</button>
      <button data-filter="skipped">跳过</button>
      <button data-filter="failed">失败</button>
    </section>
    <section id="cases">
      ${htmlRows}
    </section>
  </main>
  <script>
    const buttons = [...document.querySelectorAll('button[data-filter]')]
    const cards = [...document.querySelectorAll('.case-card')]
    buttons.forEach((button) => {
      button.addEventListener('click', () => {
        buttons.forEach((item) => item.classList.remove('active'))
        button.classList.add('active')
        const filter = button.dataset.filter
        cards.forEach((card) => {
          card.classList.toggle('hidden', filter !== 'all' && card.dataset.status !== filter)
        })
      })
    })
  </script>
</body>
</html>`

  const summary = {
    module: moduleKey,
    moduleName: moduleLabel,
    startedAt,
    finishedAt,
    exitCode,
    total,
    passed,
    skipped,
    failed,
    cleanup: cleanupText,
    cases: rows
  }

  fs.writeFileSync(path.join(reportDir, 'index.html'), html, 'utf8')
  fs.writeFileSync(path.join(reportDir, 'summary.json'), JSON.stringify(summary, null, 2), 'utf8')
}
