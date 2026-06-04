<template>
  <ContentWrap>
    <Sticky
      v-if="pinEnabled && pinned"
      :offset="effectiveStickyOffset"
      :z-index="30"
      class-name="page-head-sticky-shell"
    >
      <div class="page-head page-head--pinned">
        <div class="page-head__title">{{ title }}</div>
        <div class="page-head__actions">
          <el-tooltip v-if="pinEnabled" :content="pinned ? '取消固定' : '固定工具栏'" placement="top">
            <el-button circle @click="emit('update:pinned', !pinned)">
              <Icon icon="ep:paperclip" />
            </el-button>
          </el-tooltip>
          <slot name="actions"></slot>
        </div>
      </div>
    </Sticky>

    <div v-else class="page-head-anchor">
      <div class="page-head">
        <div class="page-head__title">{{ title }}</div>
        <div class="page-head__actions">
          <el-tooltip v-if="pinEnabled" :content="pinned ? '取消固定' : '固定工具栏'" placement="top">
            <el-button circle @click="emit('update:pinned', !pinned)">
              <Icon icon="ep:paperclip" />
            </el-button>
          </el-tooltip>
          <slot name="actions"></slot>
        </div>
      </div>
    </div>

    <transition name="query-slide">
      <div v-show="!queryCollapsed" class="query-panel">
        <slot name="query"></slot>
      </div>
    </transition>
  </ContentWrap>
</template>

<script setup lang="ts">
defineOptions({ name: 'PageShell' })

const props = defineProps({
  title: {
    type: String,
    required: true
  },
  pinned: {
    type: Boolean,
    default: false
  },
  pinEnabled: {
    type: Boolean,
    default: true
  },
  stickyOffset: {
    type: Number,
    default: undefined
  },
  queryCollapsed: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits<{
  'update:pinned': [value: boolean]
}>()

const autoStickyOffset = ref(0)

const getCssVarPx = (name: string) => {
  if (typeof window === 'undefined') return 0
  const raw = getComputedStyle(document.documentElement).getPropertyValue(name).trim()
  const parsed = Number.parseFloat(raw.replace('px', ''))
  return Number.isNaN(parsed) ? 0 : parsed
}

const updateAutoStickyOffset = () => {
  autoStickyOffset.value =
    getCssVarPx('--top-tool-height') + getCssVarPx('--tags-view-height') + 4
}

const effectiveStickyOffset = computed(() => {
  if (props.stickyOffset === undefined || props.stickyOffset <= 0) {
    return autoStickyOffset.value
  }
  return props.stickyOffset
})

onMounted(() => {
  updateAutoStickyOffset()
  window.addEventListener('resize', updateAutoStickyOffset)
})

onBeforeUnmount(() => {
  window.removeEventListener('resize', updateAutoStickyOffset)
})
</script>

<style scoped>
.page-head-anchor,
:deep(.page-head-sticky-shell) {
  margin-bottom: 18px;
}

.page-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  flex-wrap: wrap;
  border-radius: 4px;
}

.page-head--pinned {
  padding: 12px 16px;
  border: 1px solid #e6edf5;
  background: rgb(255 255 255 / 96%);
  box-shadow: 0 8px 24px rgb(15 23 42 / 8%);
  backdrop-filter: blur(8px);
}

.page-head__title {
  font-size: 22px;
  font-weight: 700;
  line-height: 1.2;
  color: var(--el-text-color-primary);
}

.page-head__actions {
  display: flex;
  align-items: center;
  justify-content: flex-end;
  gap: 12px;
  flex-wrap: wrap;
}

.query-panel {
  padding: 18px 18px 4px;
  border: 1px solid #e6edf5;
  border-radius: 4px;
  background: #fff;
}

.query-slide-enter-active,
.query-slide-leave-active {
  transition: all 0.24s ease;
}

.query-slide-enter-from,
.query-slide-leave-to {
  opacity: 0;
  transform: translateY(-8px);
}

@media (max-width: 992px) {
  .page-head {
    flex-direction: column;
  }

  .page-head__actions {
    width: 100%;
  }
}
</style>
