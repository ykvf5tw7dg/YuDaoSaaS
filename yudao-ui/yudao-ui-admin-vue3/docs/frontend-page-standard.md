# 前端页面规范

适用范围：`yudao-ui-admin-vue3` 后台管理类页面，优先用于“搜索 + 操作 + 树/表格”页面。

基准页面：

- `src/views/baseData/dept/index.vue`
- `src/views/baseData/employee/index.vue`

## 1. 页面结构

推荐页面顺序：

1. 页面头部 `page-head`
2. 可收起搜索区 `query-panel`
3. 主工作区 `workspace`
4. 弹窗、抽屉、表单组件

推荐骨架：

```vue
<ContentWrap>
  <Sticky v-if="pageHeadPinned" :offset="pageHeadStickyOffset">
    <div class="page-head page-head--pinned">...</div>
  </Sticky>
  <div v-else class="page-head-anchor">
    <div class="page-head">...</div>
  </div>

  <transition name="query-slide">
    <div v-show="!queryCollapsed" class="query-panel">...</div>
  </transition>
</ContentWrap>

<ContentWrap>
  <div class="page-workspace">
    <aside v-show="!treeCollapsed" class="page-tree-panel">...</aside>
    <div class="page-card-panel">
      <div class="table-toolbar">...</div>
      <div class="page-table-body">...</div>
      <div class="pagination-wrap">...</div>
    </div>
  </div>
</ContentWrap>
```

共享样式基线：

- 通用样式文件：`src/views/phams/phams-page.css`
- 树表双栏页优先复用：`page-workspace / page-tree-panel / page-tree-panel__scroll / page-card-panel / page-table-body / pagination-wrap`
- 只有页面特有的日历、统计卡片、特殊列样式写在各自页面内

## 2. 页面头部

页面头部只保留标题和核心操作，不堆说明文字。

- 必须有中文标题
- 所有主按钮集中在同一操作区
- 支持图钉按钮固定工具栏
- 固定状态使用项目 `Sticky` 组件，不直接依赖普通 `position: sticky`

推荐按钮顺序：

1. 固定工具栏
2. 展开/收起筛选
3. 搜索
4. 重置
5. 新增
6. 批量操作
7. 同步 / 导入 / 导出等高优先级动作

## 3. 搜索区

搜索区只放筛选项，不放冗余说明文案。

- 默认支持收起
- 输入框宽度统一
- 支持 `Enter` 触发搜索
- 重置时同步清空树筛选、勾选状态和分页状态

建议宽度：

- 普通输入框：`220px`
- 稍宽关键字输入框：`260px`
- 小型下拉框：`160px` 到 `180px`

## 4. 主工作区

主工作区遵循“表格优先，树为辅助”。

- 左侧树面板宽度建议 `280px` 到 `300px`
- 树面板支持收起
- 右侧表格区始终占主要宽度
- 表格上方增加工具栏，展示当前范围和清空筛选入口

## 5. 说明信息

页面不直接铺大量辅助说明文字。

- 需要说明时使用 `WarningFilled` 提示图标
- 鼠标移入通过 `el-tooltip` 展示说明
- 提示图标只放在标题旁或关键交互旁

## 6. 分页规范

- 优先使用项目统一 `Pagination` 组件
- 总数信息在分页组件体现，不额外做顶部统计卡片
- 前端切片分页时，筛选、树切换后要重置到第一页

## 7. 视觉规范

- 容器圆角：`4px`
- 边框：`#e6edf5`
- 分隔线：`#eff3f8`
- 表头背景：`#f8fbfe`
- 固定工具栏状态可加轻阴影、半透明背景

避免：

- 英文眉标题
- 顶部统计卡片
- 多处零散按钮
- 大段灰色说明文字

## 8. 响应式规范

- `992px` 以下改为纵向堆叠
- 头部按钮区允许换行
- 左侧树面板在移动端占满宽度

## 9. 命名建议

- 页面头部：`page-head`
- 搜索区：`query-panel`
- 工作区：优先 `page-workspace`
- 左侧面板：优先 `page-tree-panel`
- 面板滚动区：`page-tree-panel__scroll`
- 右侧主卡片：优先 `page-card-panel`
- 表格滚动区：优先 `page-table-body`
- 工具栏：`table-toolbar`
- 分页容器：`pagination-wrap`
- 提示图标：`hint-icon`

## 10. 落地检查项

1. 标题和按钮是否已集中到同一头部
2. 搜索区是否支持收起
3. 页面说明是否已改成 tooltip 提示
4. 树面板是否支持收起
5. 是否统一使用 `Pagination`
6. 固定工具栏是否通过 `Sticky` 实现
7. 页面是否避免额外统计卡片和英文装饰文案
