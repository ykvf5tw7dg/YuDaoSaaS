<template>
  <div class="test-container">
    <h1>FilePreview 组件测试</h1>
    
    <div class="test-section">
      <h2>测试 1: 使用 URL 显示 PDF</h2>
      <div class="preview-container">
        <FilePreview 
          src="https://www.w3.org/WAI/ER/tests/xhtml/testfiles/resources/pdf/dummy.pdf"
          :show-toolbar="true"
        />
      </div>
    </div>

    <div class="test-section">
      <h2>测试 2: 使用 Blob 显示 PDF</h2>
      <div class="preview-container">
        <FilePreview 
          v-if="testBlob"
          :blob="testBlob"
          :show-toolbar="true"
        />
        <div v-else>
          <button @click="createTestBlob">生成测试 PDF Blob</button>
        </div>
      </div>
    </div>

    <div class="test-section">
      <h2>测试 3: 无工具栏</h2>
      <div class="preview-container">
        <FilePreview 
          src="https://www.w3.org/WAI/ER/tests/xhtml/testfiles/resources/pdf/dummy.pdf"
          :show-toolbar="false"
        />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from 'vue'
import FilePreview from '@/components/FilePreview.vue'

const testBlob = ref<Blob | null>(null)

const createTestBlob = () => {
  // 创建一个简单的 PDF 内容
  const pdfContent = `%PDF-1.4
1 0 obj
<<
/Type /Catalog
/Pages 2 0 R
>>
endobj
2 0 obj
<<
/Type /Pages
/Kids [3 0 R]
/Count 1
>>
endobj
3 0 obj
<<
/Type /Page
/Parent 2 0 R
/MediaBox [0 0 612 792]
/Contents 4 0 R
/Resources <<
/Font <<
/F1 5 0 R
>>
>>
>>
endobj
4 0 obj
<<
/Length 44
>>
stream
BT
/F1 24 Tf
100 700 Td
(Hello World!) Tj
ET
endstream
endobj
5 0 obj
<<
/Type /Font
/Subtype /Type1
/BaseFont /Helvetica
>>
endobj
xref
0 6
0000000000 65535 f 
0000000010 00000 n 
0000000053 00000 n 
0000000106 00000 n 
0000000179 00000 n 
0000000364 00000 n 
trailer
<<
/Size 6
/Root 1 0 R
>>
startxref
492
%%EOF`

  const blob = new Blob([pdfContent], { type: 'application/pdf' })
  testBlob.value = blob
}
</script>

<style scoped>
.test-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.test-section {
  margin-bottom: 40px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  padding: 20px;
  background: #f9f9f9;
}

.preview-container {
  height: 500px;
  border: 1px solid #ccc;
  border-radius: 4px;
  overflow: hidden;
  background: white;
}

h1 {
  color: #333;
  margin-bottom: 30px;
}

h2 {
  color: #555;
  margin-bottom: 15px;
}

button {
  padding: 10px 20px;
  background: #409eff;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
}

button:hover {
  background: #66b1ff;
}
</style>
