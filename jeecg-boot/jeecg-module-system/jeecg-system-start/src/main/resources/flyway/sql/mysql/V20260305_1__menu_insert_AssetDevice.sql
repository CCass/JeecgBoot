-- 注意：该页面对应的前台目录为views/asset文件夹下
-- 如果你想更改到其他目录，请修改sql中component字段对应的值


-- 主菜单
INSERT INTO sys_permission(id, parent_id, name, url, component, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_route, is_leaf, keep_alive, hidden, hide_tab, description, status, del_flag, rule_flag, create_by, create_time, update_by, update_time, internal_or_external)
VALUES ('177269613790001', NULL, '设备信息表', '/asset/assetDeviceList', 'asset/AssetDeviceList', NULL, NULL, 0, NULL, '1', 0.00, 0, NULL, 1, 0, 0, 0, 0, NULL, '1', 0, 0, 'admin', '2026-03-05 15:35:37', NULL, NULL, 0);

-- 新增
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('177269613790002', '177269613790001', '添加设备信息表', NULL, NULL, 0, NULL, NULL, 2, 'asset:asset_device:add', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-03-05 15:35:37', NULL, NULL, 0, 0, '1', 0);

-- 编辑
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('177269613790003', '177269613790001', '编辑设备信息表', NULL, NULL, 0, NULL, NULL, 2, 'asset:asset_device:edit', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-03-05 15:35:37', NULL, NULL, 0, 0, '1', 0);

-- 删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('177269613790004', '177269613790001', '删除设备信息表', NULL, NULL, 0, NULL, NULL, 2, 'asset:asset_device:delete', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-03-05 15:35:37', NULL, NULL, 0, 0, '1', 0);

-- 批量删除
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('177269613790005', '177269613790001', '批量删除设备信息表', NULL, NULL, 0, NULL, NULL, 2, 'asset:asset_device:deleteBatch', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-03-05 15:35:37', NULL, NULL, 0, 0, '1', 0);

-- 导出excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('177269613790006', '177269613790001', '导出excel_设备信息表', NULL, NULL, 0, NULL, NULL, 2, 'asset:asset_device:exportXls', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-03-05 15:35:37', NULL, NULL, 0, 0, '1', 0);

-- 导入excel
INSERT INTO sys_permission(id, parent_id, name, url, component, is_route, component_name, redirect, menu_type, perms, perms_type, sort_no, always_show, icon, is_leaf, keep_alive, hidden, hide_tab, description, create_by, create_time, update_by, update_time, del_flag, rule_flag, status, internal_or_external)
VALUES ('177269613790007', '177269613790001', '导入excel_设备信息表', NULL, NULL, 0, NULL, NULL, 2, 'asset:asset_device:importExcel', '1', NULL, 0, NULL, 1, 0, 0, 0, NULL, 'admin', '2026-03-05 15:35:37', NULL, NULL, 0, 0, '1', 0);

-- 角色授权（以 admin 角色为例，role_id 可替换）
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('177269613790008', 'f6817f48af4fb3af11b9e8bf182f618b', '177269613790001', NULL, '2026-03-05 15:35:37', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('177269613790009', 'f6817f48af4fb3af11b9e8bf182f618b', '177269613790002', NULL, '2026-03-05 15:35:37', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('177269613790010', 'f6817f48af4fb3af11b9e8bf182f618b', '177269613790003', NULL, '2026-03-05 15:35:37', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('177269613790011', 'f6817f48af4fb3af11b9e8bf182f618b', '177269613790004', NULL, '2026-03-05 15:35:37', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('177269613790012', 'f6817f48af4fb3af11b9e8bf182f618b', '177269613790005', NULL, '2026-03-05 15:35:37', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('177269613790013', 'f6817f48af4fb3af11b9e8bf182f618b', '177269613790006', NULL, '2026-03-05 15:35:37', '127.0.0.1');
INSERT INTO sys_role_permission (id, role_id, permission_id, data_rule_ids, operate_date, operate_ip) VALUES ('177269613790014', 'f6817f48af4fb3af11b9e8bf182f618b', '177269613790007', NULL, '2026-03-05 15:35:37', '127.0.0.1');