-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('每日考勤主', '2116', '1', 'main', 'attendance/main/index', 1, 0, 'C', '0', '0', 'attendance:main:list', '#', 'admin', sysdate(), '', null, '每日考勤主菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('每日考勤主查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'attendance:main:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('每日考勤主新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'attendance:main:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('每日考勤主修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'attendance:main:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('每日考勤主删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'attendance:main:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('每日考勤主导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'attendance:main:export',       '#', 'admin', sysdate(), '', null, '');