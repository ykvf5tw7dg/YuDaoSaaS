const request = require('./src/config/axios/index.ts').default
const fs = require('fs')
const { Buffer } = require('buffer')

async function testPosterGeneration() {
  console.log('🧪 开始测试海报生成...\n')
  
  // 1. 获取职位列表
  console.log('1️⃣  获取职位列表...')
  const jobsData = await request.get({ 
    url: '/recruit-api/job-requirements/page?page=1&limit=5'
  })
  console.log(`   ✅ 职位数量: ${jobsData.total}`)
  const jobId = jobsData.list[0].id
  console.log(`   使用职位ID: ${jobId}\n`)
  
  // 2. 获取模板列表
  console.log('2️⃣  获取模板列表...')
  const templatesData = await request.get({ 
    url: '/recruit-api/poster-template/list-all-simple'
  })
  console.log(`   ✅ 模板数量: ${templatesData.length}`)
  const templateId = templatesData[0]?.id || 1
  console.log(`   使用模板ID: ${templateId}\n`)
  
  // 3. 生成海报
  console.log('3️⃣  生成海报...')
  const posterUrl = await request.post({
    url: '/recruit-api/poster-template/generate',
    data: {
      jobId,
      generateType: 'template',
      templateId
    }
  })
  console.log(`   ✅ 海报URL: ${posterUrl}\n`)
  
  // 4. 下载海报图片
  if (posterUrl) {
    console.log('4️⃣  下载海报图片...')
    const objectName = posterUrl.includes('name=') ? posterUrl.split('name=')[1] : posterUrl
    console.log(`   objectName: ${objectName}`)
    
    // 使用request.download方法下载图片
    const imgBlob = await request.download({
      url: '/recruit-api/poster-template/generated-poster-image',
      params: { name: objectName },
      responseType: 'blob'
    })
    
    console.log(`   ✅ 图片Blob大小: ${imgBlob.size} bytes`)
    console.log(`   ✅ 图片Blob类型: ${imgBlob.type}`)
    
    // 保存图片到文件
    const arrayBuffer = await imgBlob.arrayBuffer()
    const buffer = Buffer.from(arrayBuffer)
    fs.writeFileSync('/tmp/generated_poster_download.png', buffer)
    console.log(`   ✅ 图片已保存到 /tmp/generated_poster_download.png\n`)
    
    console.log('🎉 测试完成！海报已成功生成并保存。')
    console.log('   文件位置: /tmp/generated_poster_download.png')
  }
}

testPosterGeneration().catch(error => {
  console.error('\n❌ 测试失败:', error.message)
  console.error(error.stack)
  process.exit(1)
})