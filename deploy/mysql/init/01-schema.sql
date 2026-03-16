SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

CREATE TABLE IF NOT EXISTS sys_dept (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    parent_id BIGINT DEFAULT 0,
    dept_name VARCHAR(100) NOT NULL,
    leader VARCHAR(50),
    phone VARCHAR(30),
    sort INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_name VARCHAR(100) NOT NULL,
    role_code VARCHAR(100) NOT NULL,
    data_scope VARCHAR(50),
    status TINYINT DEFAULT 1,
    sort INT DEFAULT 0,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS sys_menu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    parent_id BIGINT DEFAULT 0,
    menu_name VARCHAR(100) NOT NULL,
    menu_type VARCHAR(20) NOT NULL,
    route_path VARCHAR(200),
    component VARCHAR(200),
    permission VARCHAR(100),
    icon VARCHAR(100),
    sort INT DEFAULT 0,
    visible TINYINT DEFAULT 1,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL,
    nickname VARCHAR(100),
    phone VARCHAR(30),
    email VARCHAR(100),
    gender VARCHAR(10),
    avatar VARCHAR(255),
    dept_id BIGINT,
    status TINYINT DEFAULT 1,
    deleted TINYINT DEFAULT 0,
    last_login_time DATETIME,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255),
    UNIQUE KEY uk_sys_user_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS sys_user_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    KEY idx_sys_user_role_user (user_id),
    KEY idx_sys_user_role_role (role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS sys_role_menu (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    role_id BIGINT NOT NULL,
    menu_id BIGINT NOT NULL,
    KEY idx_sys_role_menu_role (role_id),
    KEY idx_sys_role_menu_menu (menu_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS sys_dict_type (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    dict_name VARCHAR(100) NOT NULL,
    dict_type VARCHAR(100) NOT NULL,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS sys_dict_data (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    dict_type VARCHAR(100) NOT NULL,
    dict_label VARCHAR(100) NOT NULL,
    dict_value VARCHAR(100) NOT NULL,
    dict_sort INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS sys_notice (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    content TEXT,
    publish_status TINYINT DEFAULT 0,
    publish_time DATETIME,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS sys_log_login (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    login_ip VARCHAR(64),
    login_location VARCHAR(100),
    browser VARCHAR(255),
    os VARCHAR(100),
    status TINYINT DEFAULT 1,
    message VARCHAR(255),
    login_time DATETIME,
    KEY idx_sys_log_login_time (login_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS sys_log_operation (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    module VARCHAR(100),
    operation_type VARCHAR(50),
    operator VARCHAR(50),
    request_uri VARCHAR(255),
    request_method VARCHAR(20),
    cost_millis INT,
    status TINYINT DEFAULT 1,
    error_message VARCHAR(255),
    operate_time DATETIME,
    KEY idx_sys_log_operation_time (operate_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS asset_device_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    parent_id BIGINT DEFAULT 0,
    category_name VARCHAR(100) NOT NULL,
    category_code VARCHAR(100),
    sort INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS asset_device (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    asset_no VARCHAR(100) NOT NULL,
    device_name VARCHAR(100) NOT NULL,
    category_id BIGINT,
    category_name VARCHAR(100),
    model VARCHAR(100),
    specification VARCHAR(255),
    manufacturer VARCHAR(100),
    serial_number VARCHAR(100),
    location VARCHAR(100),
    status VARCHAR(50),
    lifecycle_stage VARCHAR(50),
    owner_dept_id BIGINT,
    responsible_person VARCHAR(50),
    install_date DATE,
    warranty_date DATE,
    next_maintain_date DATE,
    asset_value DECIMAL(12,2),
    running_hours INT DEFAULT 0,
    deleted TINYINT DEFAULT 0,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255),
    UNIQUE KEY uk_asset_device_no (asset_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS asset_device_file (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL,
    file_name VARCHAR(255),
    file_url VARCHAR(255),
    file_type VARCHAR(100),
    file_size BIGINT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS asset_device_status_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL,
    from_status VARCHAR(50),
    to_status VARCHAR(50),
    reason VARCHAR(255),
    operator VARCHAR(50),
    occur_time DATETIME,
    KEY idx_asset_status_device (device_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS maintain_fault_type (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    fault_type_name VARCHAR(100) NOT NULL,
    fault_code VARCHAR(100),
    status TINYINT DEFAULT 1,
    sort INT DEFAULT 0,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS maintain_repair_order (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_no VARCHAR(100) NOT NULL,
    source_type VARCHAR(50),
    source_id BIGINT,
    report_title VARCHAR(200),
    device_id BIGINT,
    device_name VARCHAR(100),
    device_category_name VARCHAR(100),
    fault_type_id BIGINT,
    fault_type_name VARCHAR(100),
    fault_desc TEXT,
    urgency VARCHAR(20),
    status VARCHAR(30),
    reporter_id BIGINT,
    reporter_name VARCHAR(50),
    assignee_id BIGINT,
    assignee_name VARCHAR(50),
    reported_time DATETIME,
    dispatched_time DATETIME,
    response_time DATETIME,
    finish_time DATETIME,
    accept_time DATETIME,
    evaluate_score INT,
    evaluate_comment VARCHAR(255),
    work_hours DECIMAL(10,2),
    downtime_hours DECIMAL(10,2),
    spare_cost DECIMAL(10,2),
    root_cause TEXT,
    solution TEXT,
    archived TINYINT DEFAULT 0,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255),
    UNIQUE KEY uk_maintain_order_no (order_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS maintain_repair_order_flow (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    node_name VARCHAR(100),
    action_name VARCHAR(100),
    operator VARCHAR(50),
    status VARCHAR(30),
    comment VARCHAR(255),
    operate_time DATETIME,
    KEY idx_maintain_order_flow_order (order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS maintain_acceptance (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    order_id BIGINT NOT NULL,
    result VARCHAR(50),
    score INT,
    comment VARCHAR(255),
    accept_by VARCHAR(50),
    accept_time DATETIME,
    KEY idx_maintain_acceptance_order (order_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS inspect_route (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    route_name VARCHAR(100) NOT NULL,
    route_code VARCHAR(100),
    area_name VARCHAR(100),
    sort INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS inspect_point (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    route_id BIGINT NOT NULL,
    device_id BIGINT,
    device_name VARCHAR(100),
    point_name VARCHAR(100) NOT NULL,
    standard_value VARCHAR(100),
    unit VARCHAR(50),
    sort INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS inspect_plan (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    plan_name VARCHAR(100) NOT NULL,
    route_id BIGINT,
    route_name VARCHAR(100),
    cycle_type VARCHAR(20),
    cycle_value INT,
    inspector_id BIGINT,
    inspector_name VARCHAR(50),
    next_execute_time DATETIME,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS inspect_task (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    task_no VARCHAR(100) NOT NULL,
    plan_id BIGINT,
    route_id BIGINT,
    route_name VARCHAR(100),
    task_date DATETIME,
    inspector_id BIGINT,
    inspector_name VARCHAR(50),
    status VARCHAR(30),
    start_time DATETIME,
    finish_time DATETIME,
    abnormal_count INT DEFAULT 0,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255),
    UNIQUE KEY uk_inspect_task_no (task_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS inspect_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    task_id BIGINT NOT NULL,
    point_id BIGINT,
    point_name VARCHAR(100),
    result VARCHAR(50),
    actual_value VARCHAR(100),
    abnormal TINYINT DEFAULT 0,
    description VARCHAR(255),
    photo_url VARCHAR(255),
    record_time DATETIME,
    KEY idx_inspect_record_task (task_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS inspect_exception (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    task_id BIGINT,
    record_id BIGINT,
    device_id BIGINT,
    title VARCHAR(200),
    description TEXT,
    severity VARCHAR(20),
    status VARCHAR(30),
    transfer_order_id BIGINT,
    report_time DATETIME,
    KEY idx_inspect_exception_task (task_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS pm_template (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    template_name VARCHAR(100) NOT NULL,
    device_category_id BIGINT,
    device_category_name VARCHAR(100),
    items_json TEXT,
    standard_duration INT,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS pm_plan (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    plan_name VARCHAR(100) NOT NULL,
    template_id BIGINT,
    template_name VARCHAR(100),
    device_id BIGINT,
    device_name VARCHAR(100),
    cycle_type VARCHAR(20),
    cycle_value INT,
    last_generate_time DATETIME,
    next_generate_time DATETIME,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS pm_task (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    task_no VARCHAR(100) NOT NULL,
    plan_id BIGINT,
    template_id BIGINT,
    device_id BIGINT,
    device_name VARCHAR(100),
    scheduled_time DATETIME,
    status VARCHAR(30),
    executor_id BIGINT,
    executor_name VARCHAR(50),
    execute_time DATETIME,
    summary TEXT,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255),
    UNIQUE KEY uk_pm_task_no (task_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS pm_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    task_id BIGINT NOT NULL,
    item_name VARCHAR(100),
    result VARCHAR(50),
    note VARCHAR(255),
    record_time DATETIME,
    KEY idx_pm_record_task (task_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS spare_part_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    parent_id BIGINT DEFAULT 0,
    category_name VARCHAR(100) NOT NULL,
    category_code VARCHAR(100),
    sort INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS spare_part (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    part_no VARCHAR(100) NOT NULL,
    part_name VARCHAR(100) NOT NULL,
    category_id BIGINT,
    category_name VARCHAR(100),
    model VARCHAR(100),
    unit VARCHAR(20),
    safety_stock INT DEFAULT 0,
    shelf_location VARCHAR(100),
    supplier VARCHAR(100),
    price DECIMAL(10,2),
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255),
    UNIQUE KEY uk_spare_part_no (part_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS spare_stock (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    part_id BIGINT NOT NULL,
    current_qty INT DEFAULT 0,
    frozen_qty INT DEFAULT 0,
    available_qty INT DEFAULT 0,
    warning_flag TINYINT DEFAULT 0,
    last_in_time DATETIME,
    last_out_time DATETIME,
    UNIQUE KEY uk_spare_stock_part (part_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS spare_stock_in (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    part_id BIGINT NOT NULL,
    qty INT NOT NULL,
    supplier VARCHAR(100),
    batch_no VARCHAR(100),
    operator VARCHAR(50),
    in_time DATETIME,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS spare_stock_out (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    part_id BIGINT NOT NULL,
    qty INT NOT NULL,
    out_type VARCHAR(30),
    order_id BIGINT,
    operator VARCHAR(50),
    out_time DATETIME,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS spare_apply (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    apply_no VARCHAR(100) NOT NULL,
    part_id BIGINT NOT NULL,
    part_name VARCHAR(100),
    qty INT NOT NULL,
    applicant_name VARCHAR(50),
    apply_dept VARCHAR(100),
    status VARCHAR(30),
    approve_by VARCHAR(50),
    approve_time DATETIME,
    order_id BIGINT,
    reason VARCHAR(255),
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255),
    UNIQUE KEY uk_spare_apply_no (apply_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS kb_tag (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    tag_name VARCHAR(100) NOT NULL,
    tag_color VARCHAR(30),
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS kb_article (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL,
    category VARCHAR(100),
    content LONGTEXT,
    tags VARCHAR(255),
    view_count INT DEFAULT 0,
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS kb_fault_case (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    case_title VARCHAR(200) NOT NULL,
    device_type VARCHAR(100),
    fault_symptom TEXT,
    cause_analysis TEXT,
    solution TEXT,
    tags VARCHAR(255),
    status TINYINT DEFAULT 1,
    create_by VARCHAR(64),
    create_time DATETIME,
    update_by VARCHAR(64),
    update_time DATETIME,
    remark VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS ai_chat_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT,
    scene VARCHAR(50),
    question TEXT,
    answer LONGTEXT,
    create_time DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS ai_recommend_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT,
    biz_type VARCHAR(50),
    biz_id BIGINT,
    request_payload LONGTEXT,
    response_payload LONGTEXT,
    create_time DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

SET FOREIGN_KEY_CHECKS = 1;
