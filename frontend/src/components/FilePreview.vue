<template>
  <div class="pdf-viewer">
    <!-- 工具栏 -->
    <div class="toolbar" v-if="showToolbar">
      <button @click="downloadPdf" title="下载PDF">
        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4" />
          <polyline points="7 10 12 15 17 10" />
          <line x1="12" y1="15" x2="12" y2="3" />
        </svg>
        下载
      </button>
      <button @click="printPdf" title="打印PDF">
        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <polyline points="6 9 6 2 18 2 18 9" />
          <path d="M6 18H4a2 2 0 0 1-2-2v-5a2 2 0 0 1 2-2h16a2 2 0 0 1 2 2v5a2 2 0 0 1-2 2h-2" />
          <rect x="6" y="14" width="12" height="8" />
        </svg>
        打印
      </button>
      <span class="page-info" v-if="totalPages > 0">共 {{ totalPages }} 页</span>
    </div>

    <!-- Iframe 区域 -->
    <div class="iframe-wrapper" :class="{ 'loading': loading }">
      <iframe
        ref="iframeRef"
        :src="pdfUrl"
        width="100%"
        height="100%"
        frameborder="0"
        @load="onIframeLoad"
        @error="onIframeError"
      >
        您的浏览器不支持 iframe，请升级浏览器或使用其他方式查看 PDF。
      </iframe>
    </div>

    <div v-if="loading" class="loading">加载中...</div>
    <div v-if="error" class="error">加载失败: {{ error }}</div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted, watch, onUnmounted } from "vue";

// ========== Props ==========
const props = defineProps<{
  src?: string; // PDF 文件 URL
  blob?: Blob; // PDF blob 数据
  showToolbar?: boolean; // 是否显示工具栏
}>();

// ========== State ==========
const iframeRef = ref<HTMLIFrameElement | null>(null);
const loading = ref(false);
const error = ref<string | null>(null);
const totalPages = ref(0);
const pdfUrl = ref<string | null>(null);

// ========== Computed ==========
const showToolbar = computed(() => props.showToolbar !== false);

// ========== Methods ==========
// 创建 blob URL
const createBlobUrl = (blob: Blob): string => {
  return URL.createObjectURL(blob);
};

// 清理 blob URL
const revokeBlobUrl = (url: string) => {
  URL.revokeObjectURL(url);
};

// 加载 PDF
const loadPdf = async () => {
  loading.value = true;
  error.value = null;

  try {
    // 清理之前的 blob URL
    if (pdfUrl.value) {
      revokeBlobUrl(pdfUrl.value);
      pdfUrl.value = null;
    }

    // 优先使用 blob，其次使用 src
    if (props.blob) {
      pdfUrl.value = createBlobUrl(props.blob);
    } else if (props.src) {
      pdfUrl.value = props.src;
    } else {
      throw new Error("未提供 PDF 数据源");
    }
  } catch (err) {
    error.value = err instanceof Error ? err.message : "加载 PDF 失败";
    console.error("加载 PDF 失败:", err);
  } finally {
    loading.value = false;
  }
};

// Iframe 加载完成
const onIframeLoad = () => {
  loading.value = false;
  // 尝试获取 PDF 页数（需要同源）
  try {
    const iframe = iframeRef.value;
    if (iframe && iframe.contentDocument) {
      // 对于 PDF 文档，可以通过 iframe 的 contentDocument 获取信息
      // 但浏览器内置的 PDF 查看器可能无法直接访问
      // 这里我们设置一个默认值，实际页数可能无法获取
      totalPages.value = 1;
    }
  } catch (e) {
    // 跨域限制，无法获取页数
    totalPages.value = 0;
  }
};

// Iframe 加载错误
const onIframeError = () => {
  loading.value = false;
  error.value = "无法加载 PDF 文件";
};

// 下载 PDF
const downloadPdf = () => {
  if (props.blob) {
    // 从 blob 下载
    const url = URL.createObjectURL(props.blob);
    const a = document.createElement("a");
    a.href = url;
    a.download = "document.pdf";
    document.body.appendChild(a);
    a.click();
    document.body.removeChild(a);
    URL.revokeObjectURL(url);
  } else if (props.src) {
    // 从 URL 下载
    const a = document.createElement("a");
    a.href = props.src;
    a.download = "document.pdf";
    document.body.appendChild(a);
    a.click();
    document.body.removeChild(a);
  }
};

// 打印 PDF
const printPdf = () => {
  const iframe = iframeRef.value;
  if (iframe && iframe.contentWindow) {
    iframe.contentWindow.print();
  }
};

// ========== 生命周期 ==========
onMounted(() => {
  loadPdf();
});

// 当 src 或 blob 变化时重新加载 PDF
watch(
  () => [props.src, props.blob],
  () => {
    loadPdf();
  },
  { deep: true }
);

// 组件卸载时清理 blob URL
onUnmounted(() => {
  if (pdfUrl.value) {
    revokeBlobUrl(pdfUrl.value);
  }
});
</script>

<style scoped>
.pdf-viewer {
  width: 100%;
  height: 100%;
  display: flex;
  flex-direction: column;
}

.toolbar {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 8px;
  padding: 8px;
  background: #f5f5f5;
  border-radius: 4px;
}

.toolbar button {
  display: flex;
  align-items: center;
  gap: 4px;
  padding: 6px 12px;
  background: white;
  border: 1px solid #ddd;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

.toolbar button:hover {
  background: #f0f0f0;
}

.toolbar button:active {
  background: #e0e0e0;
}

.page-info {
  margin-left: auto;
  font-size: 14px;
  color: #666;
}

.iframe-wrapper {
  flex: 1;
  width: 100%;
  border: 1px solid #eee;
  border-radius: 4px;
  overflow: hidden;
  background: #fafafa;
}

.iframe-wrapper.loading {
  opacity: 0.5;
}

iframe {
  width: 100%;
  height: 100%;
  border: none;
}

.loading, .error {
  text-align: center;
  padding: 20px;
  color: #999;
}

.error {
  color: #f56c6c;
}
</style>
