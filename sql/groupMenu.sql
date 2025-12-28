-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('班组配置', '2116', '1', 'group', 'attendance/group/index', 1, 0, 'C', '0', '0', 'attendance:group:list', '#', 'admin', sysdate(), '', null, '班组配置菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('班组配置查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'attendance:group:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('班组配置新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'attendance:group:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('班组配置修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'attendance:group:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('班组配置删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'attendance:group:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('班组配置导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'attendance:group:export',       '#', 'admin', sysdate(), '', null, '');