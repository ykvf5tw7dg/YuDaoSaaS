-- 菜单 SQL

INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status, component_name
)
VALUES (
    '生产发货', '', 2, 0, 3022,
    'orders', '', 'haoka/orderProd/index', 0, 'orderProd'
);

SELECT @parentId1 := LAST_INSERT_ID();
-- 按钮 SQL
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '订单查询', 'haoka:orderProd:query', 3, 1, @parentId1,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '订单更新', 'haoka:orderProd:update', 3, 2, @parentId1,
    '', '', '', 0
);
INSERT INTO system_menu(
    name, permission, type, sort, parent_id,
    path, icon, component, status
)
VALUES (
    '订单导出', 'haoka:orderProd:export', 3, 3, @parentId1,
    '', '', '', 0
);
INSERT INTO system_menu ( name, permission, type, sort, parent_id, path, icon, component, component_name, status)
VALUES ( '订单详情', 'haoka:orders:query', 2, 6, 3016, 'orders-deal/detail', 'ep:comment', 'haoka/orders/components/OrderDetail.vue', 'OrdersDetail', 0);
