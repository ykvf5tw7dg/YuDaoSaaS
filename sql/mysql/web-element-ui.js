// ========================================
// 🎯 超简单菜单提取和自动访问脚本 (修复版)
// 使用方法：在浏览器控制台粘贴并运行
// ========================================

// 1️⃣ 提取所有菜单项和路由
function extractAllMenuRoutes() {
    const menuItems = [];

    // 查找所有菜单项的 a 标签
    const links = document.querySelectorAll('.el-menu a[href]');

    links.forEach((link, index) => {
        try {
            const href = link.getAttribute('href');
            const text = link.querySelector('span')?.innerText.trim() || link.innerText.trim();

            // 获取父级菜单路径
            const parents = [];
            let currentElement = link.closest('li');

            if (currentElement) {
                let parent = currentElement.parentElement;

                while (parent) {
                    const submenu = parent.closest('.el-submenu');
                    if (submenu) {
                        const title = submenu.querySelector('.el-submenu__title span')?.innerText.trim();
                        if (title) parents.unshift(title);
                        parent = submenu.parentElement;
                    } else {
                        break;
                    }
                }
            }

            menuItems.push({
                index: index + 1,
                text: text,
                href: href,
                fullPath: [...parents, text].join(' > '),
                parents: parents,
                element: link
            });
        } catch (error) {
            console.warn(`跳过菜单项 ${index + 1}:`, error.message);
        }
    });

    return menuItems;
}

// 2️⃣ 自动访问所有页面（带延迟）
async function visitAllPages(delay = 3000) {
    const routes = extractAllMenuRoutes();

    console.log(`📋 共找到 ${routes.length} 个菜单页面`);
    console.log('---');

    for (let i = 0; i < routes.length; i++) {
        const route = routes[i];

        console.log(`\n[${i + 1}/${routes.length}] 正在访问: ${route.fullPath}`);
        console.log(`📍 路由: ${route.href}`);

        // 点击链接
        route.element.click();

        // 等待页面加载
        await sleep(delay);

        console.log(`✅ 已加载，请截图！`);
        console.log(`💾 建议文件名: ${route.fullPath.replace(/\s+/g, '_').replace(/>/g, '-')}.png`);
        console.log('---');
    }

    console.log('\n🎉 全部访问完成！');
    return routes;
}

// 3️⃣ 导出为 Excel/CSV 格式的数据
function exportToCSV() {
    const routes = extractAllMenuRoutes();

    let csv = '序号,菜单路径,路由地址,父级菜单\n';

    routes.forEach(route => {
        csv += `${route.index},"${route.fullPath}","${route.href}","${route.parents.join(' > ')}"\n`;
    });

    // 下载 CSV
    const blob = new Blob(['\ufeff' + csv], { type: 'text/csv;charset=utf-8;' });
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = `菜单列表_${new Date().toISOString().slice(0, 10)}.csv`;
    a.click();
    URL.revokeObjectURL(url);

    console.log('✅ CSV 文件已导出');
    return routes;
}

// 4️⃣ 生成截图清单（Markdown 格式）
function generateScreenshotChecklist() {
    const routes = extractAllMenuRoutes();

    let markdown = '# 网站截图清单\n\n';
    markdown += `> 生成时间: ${new Date().toLocaleString('zh-CN')}\n`;
    markdown += `> 总页面数: ${routes.length}\n\n`;

    markdown += '| 序号 | 菜单路径 | 路由地址 | 截图状态 |\n';
    markdown += '|------|----------|----------|----------|\n';

    routes.forEach(route => {
        markdown += `| ${route.index} | ${route.fullPath} | \`${route.href}\` | ⬜ 待截图 |\n`;
    });

    // 下载 Markdown
    const blob = new Blob([markdown], { type: 'text/markdown' });
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = `截图清单_${new Date().toISOString().slice(0, 10)}.md`;
    a.click();
    URL.revokeObjectURL(url);

    console.log('✅ 截图清单已导出');
    console.log(markdown);
    return markdown;
}

// 5️⃣ 更精确的提取方法（基于您的截图）
function extractMenuRoutesV2() {
    const menuItems = [];

    // 直接查找所有包含 router-link 的元素
    const menuLinks = document.querySelectorAll('li[role="menuitem"] a, .el-menu-item a');

    menuLinks.forEach((link, index) => {
        const href = link.getAttribute('href');
        if (!href || href === '#') return;

        const text = link.innerText.trim();

        menuItems.push({
            index: menuItems.length + 1,
            text: text,
            href: href,
            fullPath: text,
            element: link
        });
    });

    console.log(`✅ 找到 ${menuItems.length} 个菜单项`);
    return menuItems;
}

// 辅助函数：延迟
function sleep(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
}

// ========================================
// 🚀 快速使用指南
// ========================================

console.log(`
╔════════════════════════════════════════╗
║   📸 网站菜单截图工具已加载 (修复版)   ║
╚════════════════════════════════════════╝

🔧 可用命令:

1️⃣ 查看所有菜单 (方法1):
   const menus = extractAllMenuRoutes();
   console.table(menus);

1️⃣-B 查看所有菜单 (方法2 - 更简单):
   const menus = extractMenuRoutesV2();
   console.table(menus);

2️⃣ 自动访问所有页面 (每页停留3秒):
   await visitAllPages(3000);

3️⃣ 导出菜单列表为 CSV:
   exportToCSV();

4️⃣ 生成截图清单 (Markdown):
   generateScreenshotChecklist();

💡 推荐流程:
   1. 先运行: const menus = extractAllMenuRoutes();
   2. 查看结果: console.table(menus);
   3. 如果正常，运行: await visitAllPages(3000);
   4. 如果有问题，试试: extractMenuRoutesV2();
`);

// 自动提取并显示菜单预览
try {
    const preview = extractAllMenuRoutes();
    console.log(`\n✅ 已检测到 ${preview.length} 个菜单页面\n`);
    if (preview.length > 0) {
        console.log('前5个菜单预览:');
        console.table(preview.slice(0, 5));
    }
} catch (error) {
    console.warn('⚠️ 自动提取失败，请手动运行命令');
    console.log('尝试运行: extractMenuRoutesV2()');
}