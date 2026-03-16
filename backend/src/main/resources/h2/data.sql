DELETE FROM ai_recommend_log;
DELETE FROM ai_chat_log;
DELETE FROM kb_fault_case;
DELETE FROM kb_article;
DELETE FROM kb_tag;
DELETE FROM spare_apply;
DELETE FROM spare_stock_out;
DELETE FROM spare_stock_in;
DELETE FROM spare_stock;
DELETE FROM spare_part;
DELETE FROM spare_part_category;
DELETE FROM pm_record;
DELETE FROM pm_task;
DELETE FROM pm_plan;
DELETE FROM pm_template;
DELETE FROM inspect_exception;
DELETE FROM inspect_record;
DELETE FROM inspect_task;
DELETE FROM inspect_plan;
DELETE FROM inspect_point;
DELETE FROM inspect_route;
DELETE FROM maintain_acceptance;
DELETE FROM maintain_repair_order_flow;
DELETE FROM maintain_repair_order;
DELETE FROM maintain_fault_type;
DELETE FROM asset_device_status_log;
DELETE FROM asset_device_file;
DELETE FROM asset_device;
DELETE FROM asset_device_category;
DELETE FROM sys_log_operation;
DELETE FROM sys_log_login;
DELETE FROM sys_notice;
DELETE FROM sys_dict_data;
DELETE FROM sys_dict_type;
DELETE FROM sys_user_role;
DELETE FROM sys_role_menu;
DELETE FROM sys_user;
DELETE FROM sys_menu;
DELETE FROM sys_role;
DELETE FROM sys_dept;

INSERT INTO sys_dept (id, parent_id, dept_name, leader, phone, sort, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 0, 'Head Office', 'Zhao Lei', '13800000000', 1, 1, 'system', '2026-03-01 09:00:00', 'system', '2026-03-01 09:00:00', 'Root department'),
(2, 1, 'Equipment Dept', 'Li Ming', '13800000001', 2, 1, 'system', '2026-03-01 09:00:00', 'system', '2026-03-01 09:00:00', NULL),
(3, 1, 'Maintenance Dept', 'Wang Hao', '13800000002', 3, 1, 'system', '2026-03-01 09:00:00', 'system', '2026-03-01 09:00:00', NULL),
(4, 1, 'Inspection Center', 'Zhou Min', '13800000003', 4, 1, 'system', '2026-03-01 09:00:00', 'system', '2026-03-01 09:00:00', NULL),
(5, 1, 'Warehouse Dept', 'Sun Yu', '13800000004', 5, 1, 'system', '2026-03-01 09:00:00', 'system', '2026-03-01 09:00:00', NULL);

INSERT INTO sys_role (id, role_name, role_code, data_scope, status, sort, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'Super Admin', 'SUPER_ADMIN', 'ALL', 1, 1, 'system', '2026-03-01 09:00:00', 'system', '2026-03-01 09:00:00', 'Full access'),
(2, 'Org Admin', 'ORG_ADMIN', 'DEPT_AND_CHILD', 1, 2, 'system', '2026-03-01 09:00:00', 'system', '2026-03-01 09:00:00', 'Equipment manager'),
(3, 'Engineer', 'ENGINEER', 'SELF', 1, 3, 'system', '2026-03-01 09:00:00', 'system', '2026-03-01 09:00:00', NULL),
(4, 'Inspector', 'INSPECTOR', 'SELF', 1, 4, 'system', '2026-03-01 09:00:00', 'system', '2026-03-01 09:00:00', NULL),
(5, 'Warehouse', 'WAREHOUSE', 'SELF', 1, 5, 'system', '2026-03-01 09:00:00', 'system', '2026-03-01 09:00:00', NULL);

INSERT INTO sys_menu (id, parent_id, menu_name, menu_type, route_path, component, permission, icon, sort, visible, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 0, 'Dashboard', 'MENU', '/dashboard', 'dashboard/Index', 'dashboard:view', 'Odometer', 1, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(2, 0, 'System', 'DIR', '/system', 'layout', NULL, 'Setting', 2, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(3, 2, 'Users', 'MENU', '/system/users', 'system/UserManage', 'sys:user:list', 'User', 1, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(4, 2, 'Roles', 'MENU', '/system/roles', 'system/RoleManage', 'sys:role:list', 'Avatar', 2, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(5, 2, 'Menus', 'MENU', '/system/menus', 'system/MenuManage', 'sys:menu:list', 'Menu', 3, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(6, 2, 'Departments', 'MENU', '/system/depts', 'system/DeptManage', 'sys:dept:list', 'OfficeBuilding', 4, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(7, 2, 'Notice Log', 'MENU', '/system/notices', 'system/NoticeLogManage', 'sys:notice:list', 'Bell', 5, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(8, 0, 'Assets', 'MENU', '/asset/devices', 'asset/DeviceManage', 'asset:device:list', 'Cpu', 3, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(9, 0, 'Repair Orders', 'MENU', '/maintain/orders', 'maintain/RepairOrderManage', 'maintain:order:list', 'Tools', 4, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(10, 0, 'Inspection', 'MENU', '/inspect/tasks', 'inspect/InspectTaskManage', 'inspect:task:list', 'DocumentChecked', 5, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(11, 0, 'Preventive Maint', 'MENU', '/pm/tasks', 'pm/PmTaskManage', 'pm:task:list', 'Calendar', 6, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(12, 0, 'Spare Parts', 'MENU', '/spare/parts', 'spare/SpareManage', 'spare:part:list', 'Box', 7, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(13, 0, 'Knowledge Base', 'MENU', '/kb/articles', 'kb/KbManage', 'kb:article:list', 'Reading', 8, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(14, 0, 'AI Assistant', 'MENU', '/ai/assistant', 'ai/AiAssistant', 'ai:use', 'MagicStick', 9, 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL);

INSERT INTO sys_role_menu (id, role_id, menu_id) VALUES
(1, 1, 1),(2, 1, 2),(3, 1, 3),(4, 1, 4),(5, 1, 5),(6, 1, 6),(7, 1, 7),(8, 1, 8),(9, 1, 9),(10, 1, 10),(11, 1, 11),(12, 1, 12),(13, 1, 13),(14, 1, 14),
(15, 2, 1),(16, 2, 8),(17, 2, 9),(18, 2, 10),(19, 2, 11),(20, 2, 12),(21, 2, 13),(22, 2, 14),
(23, 3, 1),(24, 3, 8),(25, 3, 9),(26, 3, 11),(27, 3, 13),(28, 3, 14),
(29, 4, 1),(30, 4, 8),(31, 4, 9),(32, 4, 10),(33, 4, 13),(34, 4, 14),
(35, 5, 1),(36, 5, 9),(37, 5, 12),(38, 5, 13);

INSERT INTO sys_user (id, username, password, nickname, phone, email, gender, avatar, dept_id, status, deleted, last_login_time, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'admin', 'Admin@123', 'Super Admin', '13810000001', 'admin@demo.com', 'M', '', 1, 1, 0, '2026-03-10 08:30:00', 'system', '2026-03-01 09:00:00', 'system', '2026-03-10 08:30:00', 'Default administrator'),
(2, 'manager', 'Admin@123', 'Equipment Manager', '13810000002', 'manager@demo.com', 'F', '', 2, 1, 0, '2026-03-10 08:20:00', 'system', '2026-03-01 09:00:00', 'system', '2026-03-10 08:20:00', NULL),
(3, 'engineer1', 'Admin@123', 'Engineer Zhang', '13810000003', 'eng1@demo.com', 'M', '', 3, 1, 0, '2026-03-10 07:50:00', 'system', '2026-03-01 09:00:00', 'system', '2026-03-10 07:50:00', NULL),
(4, 'inspector1', 'Admin@123', 'Inspector Chen', '13810000004', 'inspector@demo.com', 'F', '', 4, 1, 0, '2026-03-10 08:10:00', 'system', '2026-03-01 09:00:00', 'system', '2026-03-10 08:10:00', NULL),
(5, 'store1', 'Admin@123', 'Warehouse Wu', '13810000005', 'store@demo.com', 'F', '', 5, 1, 0, '2026-03-10 08:00:00', 'system', '2026-03-01 09:00:00', 'system', '2026-03-10 08:00:00', NULL);

INSERT INTO sys_user_role (id, user_id, role_id) VALUES
(1, 1, 1), (2, 2, 2), (3, 3, 3), (4, 4, 4), (5, 5, 5);

INSERT INTO sys_dict_type (id, dict_name, dict_type, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'Device Status', 'device_status', 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(2, 'Repair Order Status', 'repair_order_status', 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(3, 'Inspection Task Status', 'inspect_task_status', 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL);

INSERT INTO sys_dict_data (id, dict_type, dict_label, dict_value, dict_sort, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'device_status', 'Running', 'RUNNING', 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(2, 'device_status', 'Repairing', 'REPAIRING', 2, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(3, 'device_status', 'Stopped', 'STOPPED', 3, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(4, 'repair_order_status', 'Reported', 'REPORTED', 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(5, 'repair_order_status', 'Dispatched', 'DISPATCHED', 2, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(6, 'repair_order_status', 'Completed', 'COMPLETED', 3, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(7, 'repair_order_status', 'Accepted', 'ACCEPTED', 4, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(8, 'inspect_task_status', 'Pending', 'PENDING', 1, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(9, 'inspect_task_status', 'Running', 'RUNNING', 2, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(10, 'inspect_task_status', 'Abnormal', 'ABNORMAL', 3, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(11, 'inspect_task_status', 'Done', 'DONE', 4, 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL);

INSERT INTO sys_notice (id, title, content, publish_status, publish_time, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'March inspection plan published', 'Please finish the key route inspection before 2026-03-12.', 1, '2026-03-08 10:00:00', 'admin', '2026-03-08 10:00:00', 'admin', '2026-03-08 10:00:00', NULL),
(2, 'Low stock alert', 'Servo fan and coupling cushion are close to safety stock.', 1, '2026-03-09 15:30:00', 'admin', '2026-03-09 15:30:00', 'admin', '2026-03-09 15:30:00', NULL);

INSERT INTO sys_log_login (id, username, login_ip, login_location, browser, os, status, message, login_time) VALUES
(1, 'admin', '127.0.0.1', 'Local Demo Environment', 'Chrome', 'Windows', 1, 'Login success', '2026-03-10 08:30:00'),
(2, 'manager', '127.0.0.1', 'Local Demo Environment', 'Chrome', 'Windows', 1, 'Login success', '2026-03-10 08:20:00'),
(3, 'engineer1', '127.0.0.1', 'Local Demo Environment', 'Edge', 'Windows', 1, 'Login success', '2026-03-10 07:50:00');

INSERT INTO sys_log_operation (id, module, operation_type, operator, request_uri, request_method, cost_millis, status, error_message, operate_time) VALUES
(1, 'Asset Ledger', 'Create', 'manager', '/api/asset/devices', 'POST', 125, 1, NULL, '2026-03-09 14:20:00'),
(2, 'Repair Order', 'Dispatch', 'manager', '/api/maintain/orders/2/dispatch', 'PUT', 98, 1, NULL, '2026-03-09 15:10:00'),
(3, 'Inspection Exception', 'Transfer Order', 'inspector1', '/api/inspect/exceptions/1/transfer-order', 'PUT', 142, 1, NULL, '2026-03-10 09:15:00');

INSERT INTO asset_device_category (id, parent_id, category_name, category_code, sort, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 0, 'CNC Equipment', 'CNC', 1, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 0, 'Conveyor', 'CONVEYOR', 2, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(3, 0, 'Packaging', 'PACK', 3, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(4, 0, 'Power Equipment', 'POWER', 4, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO asset_device (id, asset_no, device_name, category_id, category_name, model, specification, manufacturer, serial_number, location, status, lifecycle_stage, owner_dept_id, responsible_person, install_date, warranty_date, next_maintain_date, asset_value, running_hours, deleted, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'EQ-2026001', 'CNC Center A1', 1, 'CNC Equipment', 'VMC-850', '3 axis vertical center', 'Haihu Machinery', 'SN-A1-001', 'Workshop 1', 'RUNNING', 'IN_USE', 2, 'Li Ming', '2024-05-10', '2027-05-10', '2026-03-18', 380000.00, 6520, 0, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, 'Core production equipment'),
(2, 'EQ-2026002', 'Conveyor Line B2', 2, 'Conveyor', 'CV-1200', 'Auto transfer line', 'Smart Move', 'SN-B2-002', 'Workshop 2', 'REPAIRING', 'IN_USE', 2, 'Li Ming', '2023-11-15', '2026-11-15', '2026-03-20', 126000.00, 8340, 0, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, 'Recent frequent alarms'),
(3, 'EQ-2026003', 'Pack Machine C1', 3, 'Packaging', 'PK-500', 'Auto shrink wrapper', 'Union Pack', 'SN-C1-003', 'Workshop 3', 'RUNNING', 'IN_USE', 2, 'Li Ming', '2025-01-12', '2028-01-12', '2026-03-25', 98000.00, 2180, 0, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(4, 'EQ-2026004', 'Air Compressor D1', 4, 'Power Equipment', 'AIR-90', '90kW screw compressor', 'DePower', 'SN-D1-004', 'Power Room', 'STOPPED', 'WAIT_REPAIR', 2, 'Li Ming', '2022-08-08', '2025-08-08', '2026-03-16', 268000.00, 12560, 0, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, 'Planned overhaul');

INSERT INTO asset_device_file (id, device_id, file_name, file_url, file_type, file_size) VALUES
(1, 1, 'A1-manual.pdf', '/uploads/demo/a1-manual.pdf', 'application/pdf', 1056240),
(2, 2, 'B2-maintain.xlsx', '/uploads/demo/b2-maintain.xlsx', 'application/vnd.ms-excel', 256120);

INSERT INTO asset_device_status_log (id, device_id, from_status, to_status, reason, operator, occur_time) VALUES
(1, 1, 'STOPPED', 'RUNNING', 'Annual inspection finished', 'manager', '2026-03-05 08:00:00'),
(2, 2, 'RUNNING', 'REPAIRING', 'Motor temperature alarm caused downtime', 'manager', '2026-03-09 14:35:00'),
(3, 4, 'RUNNING', 'STOPPED', 'Main unit vibration exceeded threshold', 'manager', '2026-03-08 11:20:00');

INSERT INTO maintain_fault_type (id, fault_type_name, fault_code, status, sort, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'Electrical Fault', 'ELEC', 1, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 'Mechanical Fault', 'MECH', 1, 2, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(3, 'Sensor Fault', 'SENSOR', 1, 3, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(4, 'PM Exception', 'PM', 1, 4, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO maintain_repair_order (id, order_no, source_type, source_id, report_title, device_id, device_name, device_category_name, fault_type_id, fault_type_name, fault_desc, urgency, status, reporter_id, reporter_name, assignee_id, assignee_name, reported_time, dispatched_time, response_time, finish_time, accept_time, evaluate_score, evaluate_comment, work_hours, downtime_hours, spare_cost, root_cause, solution, archived, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'WX202603080001', 'MANUAL', NULL, 'Photo sensor false trigger', 3, 'Pack Machine C1', 'Packaging', 3, 'Sensor Fault', 'Film position recognition is unstable and the machine stops intermittently.', 'MEDIUM', 'ACCEPTED', 2, 'Equipment Manager', 3, 'Engineer Zhang', '2026-03-08 09:40:00', '2026-03-08 09:55:00', '2026-03-08 10:10:00', '2026-03-08 11:00:00', '2026-03-08 11:20:00', 5, 'Fast response and stable result', 1.20, 0.50, 120.00, 'Sensor bracket shifted and became loose', 'Recalibrated the sensor and tightened the bracket', 1, 'manager', CURRENT_TIMESTAMP, 'manager', CURRENT_TIMESTAMP, NULL),
(2, 'WX202603090001', 'MANUAL', NULL, 'Conveyor motor overheat alarm', 2, 'Conveyor Line B2', 'Conveyor', 1, 'Electrical Fault', 'After 2 hours of running the motor cabinet alarmed and the line stopped.', 'HIGH', 'COMPLETED', 2, 'Equipment Manager', 3, 'Engineer Zhang', '2026-03-09 14:30:00', '2026-03-09 14:40:00', '2026-03-09 14:55:00', '2026-03-09 16:20:00', NULL, NULL, NULL, 2.50, 1.80, 680.00, 'Cooling fan failed and dust blocked air flow', 'Replaced the fan and cleaned the electrical cabinet', 0, 'manager', CURRENT_TIMESTAMP, 'manager', CURRENT_TIMESTAMP, NULL),
(3, 'WX202603090002', 'INSPECT', 1, 'Air compressor vibration abnormal', 4, 'Air Compressor D1', 'Power Equipment', 2, 'Mechanical Fault', 'Inspection found abnormal vibration and noise on the main unit.', 'HIGH', 'DISPATCHED', 4, 'Inspector Chen', 3, 'Engineer Zhang', '2026-03-09 10:10:00', '2026-03-09 10:25:00', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 0, 'inspector1', CURRENT_TIMESTAMP, 'manager', CURRENT_TIMESTAMP, NULL);

INSERT INTO maintain_repair_order_flow (id, order_id, node_name, action_name, operator, status, comment, operate_time) VALUES
(1, 1, 'Report', 'Create Order', 'manager', 'REPORTED', 'Packaging machine issue reported', '2026-03-08 09:40:00'),
(2, 1, 'Dispatch', 'Assign Engineer', 'manager', 'DISPATCHED', 'Assigned to Engineer Zhang', '2026-03-08 09:55:00'),
(3, 1, 'Process', 'Repair Complete', 'engineer1', 'COMPLETED', 'Sensor recalibrated and bracket tightened', '2026-03-08 11:00:00'),
(4, 1, 'Acceptance', 'Accept Order', 'manager', 'ACCEPTED', 'Equipment returned to stable running', '2026-03-08 11:20:00'),
(5, 2, 'Report', 'Create Order', 'manager', 'REPORTED', 'Conveyor line alarm', '2026-03-09 14:30:00'),
(6, 2, 'Dispatch', 'Assign Engineer', 'manager', 'DISPATCHED', 'Assigned to Engineer Zhang', '2026-03-09 14:40:00'),
(7, 2, 'Process', 'Repair Complete', 'engineer1', 'COMPLETED', 'Cooling fan replaced and cabinet cleaned', '2026-03-09 16:20:00'),
(8, 3, 'Report', 'Create Order', 'inspector1', 'REPORTED', 'Inspection exception transferred to repair order', '2026-03-09 10:10:00'),
(9, 3, 'Dispatch', 'Assign Engineer', 'manager', 'DISPATCHED', 'Assigned to Engineer Zhang', '2026-03-09 10:25:00');

INSERT INTO maintain_acceptance (id, order_id, result, score, comment, accept_by, accept_time) VALUES
(1, 1, 'PASS', 5, 'Equipment runs normally after verification.', 'manager', '2026-03-08 11:20:00');

INSERT INTO inspect_route (id, route_name, route_code, area_name, sort, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'Workshop Daily Route', 'R-001', 'Workshop', 1, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 'Power Room Route', 'R-002', 'Power Room', 2, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO inspect_point (id, route_id, device_id, device_name, point_name, standard_value, unit, sort, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 1, 1, 'CNC Center A1', 'Spindle temperature', '<=65', 'C', 1, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 1, 2, 'Conveyor Line B2', 'Motor temperature rise', '<=70', 'C', 2, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(3, 2, 4, 'Air Compressor D1', 'Main unit vibration', '<=4.5', 'mm/s', 1, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(4, 2, 4, 'Air Compressor D1', 'Exhaust temperature', '<=80', 'C', 2, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO inspect_plan (id, plan_name, route_id, route_name, cycle_type, cycle_value, inspector_id, inspector_name, next_execute_time, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'Workshop daily inspection', 1, 'Workshop Daily Route', 'DAILY', 1, 4, 'Inspector Chen', '2026-03-11 08:00:00', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 'Power room daily inspection', 2, 'Power Room Route', 'DAILY', 1, 4, 'Inspector Chen', '2026-03-11 10:00:00', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO inspect_task (id, task_no, plan_id, route_id, route_name, task_date, inspector_id, inspector_name, status, start_time, finish_time, abnormal_count, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'XJ202603090001', 2, 2, 'Power Room Route', '2026-03-09 10:00:00', 4, 'Inspector Chen', 'ABNORMAL', '2026-03-09 10:05:00', '2026-03-09 10:18:00', 1, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(2, 'XJ202603100001', 1, 1, 'Workshop Daily Route', '2026-03-10 08:00:00', 4, 'Inspector Chen', 'DONE', '2026-03-10 08:05:00', '2026-03-10 08:25:00', 0, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL);

INSERT INTO inspect_record (id, task_id, point_id, point_name, result, actual_value, abnormal, description, photo_url, record_time) VALUES
(1, 1, 3, 'Main unit vibration', 'NG', '6.8', 1, 'Vibration exceeds threshold and noise is obvious.', '/uploads/demo/air-vibration.jpg', '2026-03-09 10:12:00'),
(2, 1, 4, 'Exhaust temperature', 'OK', '78', 0, 'Temperature normal.', '', '2026-03-09 10:15:00'),
(3, 2, 1, 'Spindle temperature', 'OK', '58', 0, 'Machine running normally.', '', '2026-03-10 08:10:00'),
(4, 2, 2, 'Motor temperature rise', 'OK', '62', 0, 'Machine running normally.', '', '2026-03-10 08:18:00');

INSERT INTO inspect_exception (id, task_id, record_id, device_id, title, description, severity, status, transfer_order_id, report_time) VALUES
(1, 1, 1, 4, 'Air compressor vibration abnormal', 'Measured vibration is 6.8 mm/s and exceeds the threshold. Immediate overhaul is recommended.', 'HIGH', 'TRANSFERRED', 3, '2026-03-09 10:16:00');

INSERT INTO pm_template (id, template_name, device_category_id, device_category_name, items_json, standard_duration, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'CNC monthly template', 1, 'CNC Equipment', '["Lubrication check","Guide rail clean","Safety interlock test"]', 120, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 'Power weekly template', 4, 'Power Equipment', '["Oil level check","Vibration retest","Cooling system check"]', 90, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO pm_plan (id, plan_name, template_id, template_name, device_id, device_name, cycle_type, cycle_value, last_generate_time, next_generate_time, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'CNC A1 monthly PM', 1, 'CNC monthly template', 1, 'CNC Center A1', 'MONTHLY', 1, '2026-02-10 08:00:00', '2026-03-10 08:00:00', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 'Air compressor weekly PM', 2, 'Power weekly template', 4, 'Air Compressor D1', 'WEEKLY', 1, '2026-03-03 08:00:00', '2026-03-10 08:00:00', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO pm_task (id, task_no, plan_id, template_id, device_id, device_name, scheduled_time, status, executor_id, executor_name, execute_time, summary, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'BY202603050001', 1, 1, 1, 'CNC Center A1', '2026-03-05 09:00:00', 'DONE', 3, 'Engineer Zhang', '2026-03-05 10:30:00', 'Completed lubrication, cleaning and safety interlock verification.', 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL),
(2, 'BY202603100002', 2, 2, 4, 'Air Compressor D1', '2026-03-10 09:00:00', 'PENDING', NULL, NULL, NULL, NULL, 'system', CURRENT_TIMESTAMP, 'system', CURRENT_TIMESTAMP, NULL);

INSERT INTO pm_record (id, task_id, item_name, result, note, record_time) VALUES
(1, 1, 'Guide rail clean', 'PASS', 'No visible oil dirt or debris.', '2026-03-05 10:00:00'),
(2, 1, 'Safety interlock test', 'PASS', 'Interlock works correctly.', '2026-03-05 10:20:00');

INSERT INTO spare_part_category (id, parent_id, category_name, category_code, sort, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 0, 'Electrical Parts', 'ELEC_PART', 1, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 0, 'Mechanical Parts', 'MECH_PART', 2, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(3, 0, 'Sensors', 'SENSOR_PART', 3, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO spare_part (id, part_no, part_name, category_id, category_name, model, unit, safety_stock, shelf_location, supplier, price, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'SP-0001', 'Servo cooling fan', 1, 'Electrical Parts', 'FAN-220', 'pcs', 5, 'A-01-01', 'Ningbo Control', 85.00, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 'SP-0002', 'Motor overload relay', 1, 'Electrical Parts', 'JR36-20', 'pcs', 3, 'A-01-02', 'Shanghai Electric', 120.00, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(3, 'SP-0003', 'Photoelectric sensor', 3, 'Sensors', 'E3Z-D61', 'pcs', 4, 'B-02-01', 'Omron', 260.00, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(4, 'SP-0004', 'Compressor coupling cushion', 2, 'Mechanical Parts', 'JQ-90', 'set', 2, 'C-03-02', 'DePower', 320.00, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO spare_stock (id, part_id, current_qty, frozen_qty, available_qty, warning_flag, last_in_time, last_out_time) VALUES
(1, 1, 8, 0, 8, 0, '2026-03-01 09:00:00', '2026-03-09 16:00:00'),
(2, 2, 2, 0, 2, 1, '2026-03-02 09:00:00', '2026-03-08 10:30:00'),
(3, 3, 6, 0, 6, 0, '2026-03-01 09:00:00', '2026-03-08 10:20:00'),
(4, 4, 1, 0, 1, 1, '2026-03-01 09:00:00', NULL);

INSERT INTO spare_stock_in (id, part_id, qty, supplier, batch_no, operator, in_time, create_by, create_time, update_by, update_time, remark) VALUES
(1, 1, 10, 'Ningbo Control', 'IN-20260301-01', 'store1', '2026-03-01 09:00:00', 'store1', CURRENT_TIMESTAMP, 'store1', CURRENT_TIMESTAMP, 'Monthly replenishment'),
(2, 3, 8, 'Omron', 'IN-20260301-02', 'store1', '2026-03-01 10:00:00', 'store1', CURRENT_TIMESTAMP, 'store1', CURRENT_TIMESTAMP, NULL);

INSERT INTO spare_stock_out (id, part_id, qty, out_type, order_id, operator, out_time, create_by, create_time, update_by, update_time, remark) VALUES
(1, 1, 2, 'REPAIR', 2, 'store1', '2026-03-09 16:00:00', 'store1', CURRENT_TIMESTAMP, 'store1', CURRENT_TIMESTAMP, 'Used for conveyor cabinet fan replacement'),
(2, 3, 1, 'REPAIR', 1, 'store1', '2026-03-08 10:20:00', 'store1', CURRENT_TIMESTAMP, 'store1', CURRENT_TIMESTAMP, 'Used for packaging sensor replacement');

INSERT INTO spare_apply (id, apply_no, part_id, part_name, qty, applicant_name, apply_dept, status, approve_by, approve_time, order_id, reason, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'LL202603090001', 1, 'Servo cooling fan', 2, 'Engineer Zhang', 'Maintenance Dept', 'APPROVED', 'Warehouse Wu', '2026-03-09 15:40:00', 2, 'Needed for conveyor cabinet cooling recovery', 'engineer1', CURRENT_TIMESTAMP, 'store1', CURRENT_TIMESTAMP, NULL),
(2, 'LL202603100001', 4, 'Compressor coupling cushion', 1, 'Engineer Zhang', 'Maintenance Dept', 'PENDING', NULL, NULL, 3, 'Prepare for compressor overhaul', 'engineer1', CURRENT_TIMESTAMP, 'engineer1', CURRENT_TIMESTAMP, NULL);

INSERT INTO kb_tag (id, tag_name, tag_color, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'Electrical', '#409EFF', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 'Mechanical', '#67C23A', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(3, 'Inspection', '#E6A23C', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(4, 'PM', '#909399', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO kb_article (id, title, category, content, tags, view_count, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'Conveyor motor overheating troubleshooting', 'Maintenance Experience', 'Check cabinet ventilation first, then verify fan status and cabinet dust accumulation. Finally measure motor current and insulation.', 'Electrical,Maintenance', 38, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 'Air compressor vibration diagnosis flow', 'Inspection Experience', 'Record the vibration value, listen for abnormal noise, then inspect lubrication, coupling, base bolts and bearing status.', 'Mechanical,Inspection', 26, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(3, 'CNC monthly PM checklist', 'Preventive Maintenance', 'Focus on lubrication, guide rail cleanliness, tool magazine movement and safety interlocks. Perform idle running verification after PM.', 'PM,CNC', 45, 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO kb_fault_case (id, case_title, device_type, fault_symptom, cause_analysis, solution, tags, status, create_by, create_time, update_by, update_time, remark) VALUES
(1, 'Packaging machine photo sensor false trigger case', 'Packaging', 'Film position detection is unstable and the machine stops intermittently.', 'Sensor bracket loosened and detection angle shifted.', 'Recalibrate the sensor, tighten the bracket and verify the cycle.', 'Sensor,Packaging', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(2, 'Conveyor cabinet overheat case', 'Conveyor', 'Cabinet alarm occurs after long running and the line stops.', 'Cooling fan failed and heavy dust reduced heat dissipation.', 'Replace the fan, clean the cabinet and test run.', 'Electrical,Conveyor', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL),
(3, 'Air compressor vibration case', 'Power Equipment', 'Vibration exceeds standard and abnormal noise appears.', 'Coupling cushion aged and alignment drifted.', 'Replace the cushion and realign the coupling.', 'Mechanical,Compressor', 1, 'admin', CURRENT_TIMESTAMP, 'admin', CURRENT_TIMESTAMP, NULL);

INSERT INTO ai_chat_log (id, user_id, scene, question, answer, create_time) VALUES
(1, 3, 'SUMMARY', 'Generate a repair summary for the conveyor overheating order.', 'The system generated a concise repair summary and suggested storing it in the knowledge base.', '2026-03-09 16:30:00');

INSERT INTO ai_recommend_log (id, user_id, biz_type, biz_id, request_payload, response_payload, create_time) VALUES
(1, 3, 'REPAIR_ORDER', 2, '{"symptom":"motor overheating"}', '{"similarOrders":["WX202603090001"],"suggestion":"Check cooling fan and ventilation first."}', '2026-03-09 16:25:00');

SET FOREIGN_KEY_CHECKS = 1;
