// ========================================
// 🎯 通用网站菜单提取工具
// 适用于任何网站结构
// ========================================

// 配置区 - 根据不同网站调整这些选择器
const CONFIG = {
    // 菜单容器选择器（可以是多个）
    menuContainers: [
        '.el-menu',           // Element UI
        '.ant-menu',          // Ant Design
        'nav',                // 通用导航
        '[role="navigation"]', // ARIA 标准
        '.sidebar',           // 侧边栏
        '.menu',              // 通用菜单
    ],

    // 链接选择器
    linkSelectors: [
        'a[href]',
        '[role="menuitem"] a',
        '.router-link',
    ],

    // 要排除的链接（正则表达式）
    excludePatterns: [
        /^#$/,              // 空锚点
        /^javascript:/,     // JavaScript 链接
        /^mailto:/,         // 邮件链接
        /^tel:/,            // 电话链接
        /logout/i,          // 登出链接
    ],
};

// 通用菜单提取函数
function extractAllLinks() {
    const links = [];
    const seen = new Set();

    // 尝试所有可能的选择器
    CONFIG.linkSelectors.forEach(selector => {
        const elements = document.querySelectorAll(selector);

        elements.forEach((link, index) => {
            try {
                const href = link.getAttribute('href');

                // 过滤无效链接
                if (!href) return;
                if (CONFIG.excludePatterns.some(pattern => pattern.test(href))) return;
                if (seen.has(href)) return; // 去重

                seen.add(href);

                // 提取文本
                const text = link.innerText?.trim() ||
                    link.textContent?.trim() ||
                    link.getAttribute('title') ||
                    href;

                // 获取完整 URL
                const fullUrl = link.href || href;

                links.push({
                    index: links.length + 1,
                    text: text,
                    href: href,
                    fullUrl: fullUrl,
                    element: link,
                });
            } catch (error) {
                console.warn(`跳过链接:`, error.message);
            }
        });
    });

    return links;
}

// 智能菜单提取（带层级关系）
function extractMenuWithHierarchy() {
    const menuItems = [];
    const processedLinks = new Set(); // 防止重复

    // 查找菜单容器
    let menuContainer = null;
    for (const selector of CONFIG.menuContainers) {
        menuContainer = document.querySelector(selector);
        if (menuContainer) {
            console.log(`找到菜单容器: ${selector}`);
            break;
        }
    }

    if (!menuContainer) {
        console.warn('未找到菜单容器，使用全局链接提取');
        return extractAllLinks();
    }

    // 递归提取菜单项
    function traverse(element, level = 0, parentPath = []) {
        // Element UI 菜单项选择器
        const elMenuItems = element.querySelectorAll(':scope > .el-menu-item, :scope > .el-submenu');

        // 通用菜单项选择器 (li 元素)
        const genericMenuItems = element.querySelectorAll(':scope > li');

        // 选择合适的菜单项列表
        let menuItemElements = elMenuItems.length > 0 ? elMenuItems : genericMenuItems;

        // 如果都没找到,尝试直接查找所有链接
        if (menuItemElements.length === 0) {
            console.log(`在层级 ${level} 未找到菜单项结构，尝试直接提取链接`);
            const allLinks = element.querySelectorAll('a[href]');
            allLinks.forEach(link => {
                if (processedLinks.has(link)) return;
                processLink(link, level, parentPath);
            });
            return;
        }

        console.log(`在层级 ${level} 找到 ${menuItemElements.length} 个菜单项`);

        // 处理每个菜单项
        menuItemElements.forEach(item => {
            // Element UI submenu 处理
            if (item.classList.contains('el-submenu')) {
                // 查找 submenu 的标题链接
                const titleLink = item.querySelector('.el-submenu__title');
                const titleText = titleLink?.innerText?.trim() || titleLink?.textContent?.trim() || '';

                // 查找 submenu 中的实际链接
                const link = item.querySelector('a[href]');
                if (link && !processedLinks.has(link)) {
                    processLink(link, level, parentPath, titleText);
                }

                // 递归处理子菜单
                const submenuContainer = item.querySelector('.el-menu, ul');
                if (submenuContainer) {
                    const currentPath = titleText ? [...parentPath, titleText] : parentPath;
                    traverse(submenuContainer, level + 1, currentPath);
                }
                return;
            }

            // Element UI menu-item 或普通 li 处理
            const link = item.querySelector('a[href]');
            if (!link) return;

            if (processedLinks.has(link)) return;
            processLink(link, level, parentPath);

            // 查找子菜单 (通用结构)
            const submenu = item.querySelector('ul, .submenu, [role="menu"], .el-menu');
            if (submenu) {
                const text = link.innerText?.trim() || link.textContent?.trim() || '';
                const currentPath = [...parentPath, text];
                traverse(submenu, level + 1, currentPath);
            }
        });
    }

    // 处理单个链接的辅助函数
    function processLink(link, level, parentPath, overrideText = null) {
        const href = link.getAttribute('href');
        if (!href || CONFIG.excludePatterns.some(p => p.test(href))) return;

        const text = overrideText || link.innerText?.trim() || link.textContent?.trim() || '';
        if (!text) return;

        processedLinks.add(link);

        const currentPath = [...parentPath, text];
        menuItems.push({
            index: menuItems.length + 1,
            text: text,
            href: href,
            fullUrl: link.href || href,
            level: level,
            fullPath: currentPath.join(' > '),
            parents: parentPath,
            element: link,
        });
    }

    traverse(menuContainer);

    console.log(`总共提取到 ${menuItems.length} 个菜单项`);
    return menuItems;
}

//  自动访问所有页面
async function visitAllPages(delay = 3000, useHierarchy = false) {
    const routes = useHierarchy ? extractMenuWithHierarchy() : extractAllLinks();

    console.log(`共找到 ${routes.length} 个页面`);
    console.log('---');

    for (let i = 0; i < routes.length; i++) {
        const route = routes[i];

        console.log(`\n[${i + 1}/${routes.length}] 正在访问: ${route.text}`);
        console.log(`路由: ${route.href}`);
        if (route.fullPath) {
            console.log(`路径: ${route.fullPath}`);
        }

        // 点击链接
        route.element.click();

        // 等待页面加载
        await sleep(delay);

        console.log(`已加载，请截图！`);
        const filename = (route.fullPath || route.text)
            .replace(/\s+/g, '_')
            .replace(/[>\/\\:*?"<>|]/g, '-');
        console.log(`建议文件名: ${filename}.png`);
        console.log('---');
    }

    console.log('\n 全部访问完成！');
    return routes;
}

// ️导出为 CSV
function exportToCSV(useHierarchy = false) {
    const routes = useHierarchy ? extractMenuWithHierarchy() : extractAllLinks();

    let csv = '序号,菜单名称,路由地址,完整路径,层级\n';

    routes.forEach(route => {
        const level = route.level !== undefined ? route.level : 0;
        const fullPath = route.fullPath || route.text;
        csv += `${route.index},"${route.text}","${route.href}","${fullPath}",${level}\n`;
    });

    const blob = new Blob(['\ufeff' + csv], { type: 'text/csv;charset=utf-8;' });
    const url = URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = `菜单列表_${new Date().toISOString().slice(0, 10)}.csv`;
    a.click();
    URL.revokeObjectURL(url);

    console.log('CSV 文件已导出');
    return routes;
}

// 调试工具 - 查看网站结构
function debugWebsiteStructure() {
    console.log('网站结构分析:\n');

    // 检查菜单容器
    console.log('菜单容器检测:');
    CONFIG.menuContainers.forEach(selector => {
        const element = document.querySelector(selector);
        if (element) {
            console.log(`  ${selector} - 找到`);
        } else {
            console.log(`  ${selector} - 未找到`);
        }
    });

    // 检查链接
    console.log('\n 链接检测:');
    CONFIG.linkSelectors.forEach(selector => {
        const count = document.querySelectorAll(selector).length;
        console.log(`  ${selector}: ${count} 个`);
    });

    // 显示所有可能的菜单相关元素
    console.log('\n 可能的菜单元素:');
    const possibleMenus = document.querySelectorAll('nav, [role="navigation"], .menu, .sidebar, aside');
    possibleMenus.forEach((el, i) => {
        console.log(`  ${i + 1}. ${el.tagName}.${el.className || '(无class)'}`);
    });
}

//  自定义选择器提取
function extractWithCustomSelector(selector) {
    const links = [];
    const elements = document.querySelectorAll(selector);

    elements.forEach((link, index) => {
        const href = link.getAttribute('href') || link.href;
        const text = link.innerText?.trim() || link.textContent?.trim();

        if (href && text) {
            links.push({
                index: index + 1,
                text: text,
                href: href,
                element: link,
            });
        }
    });

    console.log(`使用选择器 "${selector}" 找到 ${links.length} 个链接`);
    console.table(links);
    return links;
}

function sleep(ms) {
    return new Promise(resolve => setTimeout(resolve, ms));
}

// ========================================
//  使用指南
// ========================================

console.log(`
╔════════════════════════════════════════╗
║    通用网站截图工具已加载                  ║
╚════════════════════════════════════════╝

 基础命令:

⃣调试网站结构（先运行这个！）:
   debugWebsiteStructure();

提取所有链接:
   const links = extractAllLinks();
   console.table(links);

提取菜单（带层级）:
   const menus = extractMenuWithHierarchy();
   console.table(menus);

自动访问所有页面:
   await visitAllPages(3000);  // 简单模式
   await visitAllPages(3000, true);  // 层级模式

导出 CSV:
   exportToCSV();  // 简单模式
   exportToCSV(true);  // 层级模式

高级命令:

使用自定义选择器:
   extractWithCustomSelector('.your-menu a');

修改配置:
   CONFIG.menuContainers.push('.your-custom-menu');
   CONFIG.excludePatterns.push(/pattern/);

推荐流程:
   1. debugWebsiteStructure();  // 分析网站
   2. const menus = extractAllLinks();  // 提取链接
   3. console.table(menus);  // 查看结果
   4. await visitAllPages(3000);  // 自动遍历
`);

// 自动运行调试
console.log('\n 正在自动分析网站结构...\n');
debugWebsiteStructure();
