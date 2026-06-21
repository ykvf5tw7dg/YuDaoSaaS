class ShopProgressReporter {
  constructor() {
    this.total = 0
    this.current = 0
    this.passed = 0
    this.skipped = 0
    this.failed = 0
    this.indexByTestId = new Map()
  }

  onBegin(config, suite) {
    this.total = suite.allTests().length
    console.log(`\nE2E 实时进度：共 ${this.total} 个用例`)
  }

  onTestBegin(test) {
    this.current += 1
    this.indexByTestId.set(test.id, this.current)
    const caseId = this.getCaseId(test.title)
    const title = this.getCleanTitle(test.title)
    console.log(`\n开始第 ${this.current}/${this.total} 个：${caseId} ${title}`)
  }

  onTestEnd(test, result) {
    const index = this.indexByTestId.get(test.id) || this.current
    const caseId = this.getCaseId(test.title)
    const title = this.getCleanTitle(test.title)
    const durationSeconds = (result.duration / 1000).toFixed(1)
    if (result.status === 'passed') {
      this.passed += 1
      console.log(`第 ${index}/${this.total} 个成功：${caseId} ${title}（${durationSeconds}s）`)
      return
    }
    if (result.status === 'skipped') {
      this.skipped += 1
      console.log(`第 ${index}/${this.total} 个跳过：${caseId} ${title}（${durationSeconds}s）`)
      return
    }

    this.failed += 1
    const reason = result.error?.message?.split('\n')[0] || '未捕获到失败原因'
    console.log(`第 ${index}/${this.total} 个失败：${caseId} ${title}（${durationSeconds}s）`)
    console.log(`  失败原因：${reason}`)
  }

  onEnd() {
    console.log(`\nE2E 执行完成：共 ${this.total} 个，成功 ${this.passed} 个，跳过 ${this.skipped} 个，失败 ${this.failed} 个`)
  }

  getCaseId(title) {
    return title.match(/^(SHOP-[A-Z]+-\d+)/)?.[1] || 'UNKNOWN'
  }

  getCleanTitle(title) {
    return title
      .replace(/^(SHOP-[A-Z]+-\d+)\s*/, '')
      .replace(/\s*@module:[^\s]+/g, '')
      .trim()
  }
}

module.exports = ShopProgressReporter
