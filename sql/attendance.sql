-- 1. 班组配置表（RuoYi 单表模板生成）
CREATE TABLE `tb_group` (
                            `group_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '班组ID',
                            `group_name` VARCHAR(50) NOT NULL COMMENT '班组名称（唯一）',
                            `leader_name` VARCHAR(50) NOT NULL COMMENT '班长姓名',
                            `quota` INT(10) NOT NULL COMMENT '班组固定编制',
                            `status` CHAR(1) DEFAULT '0' COMMENT '状态（0正常 1停用，RuoYi状态字典）',
    -- RuoYi 公共字段（自动继承 BaseEntity，框架自动填充时间/操作人）
                            `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
                            `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
                            `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
                            `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
                            `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
                            PRIMARY KEY (`group_id`),
                            UNIQUE KEY `uk_group_name` (`group_name`) -- 唯一约束：避免重复班组
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='班组配置表';

-- 2. 考勤主表（RuoYi 主子表模板 - 主表）
CREATE TABLE `tb_attendance_main` (
                                      `main_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '考勤主记录ID',
                                      `date` DATE NOT NULL COMMENT '考勤日期（唯一）',
    -- RuoYi 公共字段
                                      `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
                                      `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
                                      `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
                                      `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
                                      `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
                                      PRIMARY KEY (`main_id`),
                                      UNIQUE KEY `uk_attendance_date` (`date`) -- 唯一约束：每日仅一条主记录
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='每日考勤主表';

-- 3. 考勤详情表（RuoYi 主子表模板 - 详情表）
CREATE TABLE `tb_attendance_detail` (
                                        `detail_id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '考勤详情ID',
                                        `main_id` BIGINT(20) NOT NULL COMMENT '关联考勤主记录ID（物理外键）',
                                        `group_id` BIGINT(20) NOT NULL COMMENT '关联班组ID（物理外键）',
                                        `quota` INT(10) NOT NULL COMMENT '当日班组编制快照（同步班组配置表的当日值）',
                                        `actual_count` INT(10) DEFAULT 0 COMMENT '应出勤人数（手动统计）',
                                        `leave_count` INT(10) DEFAULT 0 COMMENT '请假人数（手动统计）',
                                        `injury_count` INT(10) DEFAULT 0 COMMENT '工伤人数（手动统计）',
                                        `actual_attend_count` INT(10) DEFAULT 0 COMMENT '实出勤人数（自动计算：actual_count - leave_count - injury_count）',
                                        `attendance_rate` DECIMAL(5,2) DEFAULT 0.00 COMMENT '出勤率（自动计算：实出勤/应出勤*100，保留2位小数）',
                                        `lack_quota_count` INT(10) DEFAULT 0 COMMENT '人员缺口（自动计算：当日编制 - 应出勤人数）',
                                        `urgency_level` TINYINT UNSIGNED NOT NULL DEFAULT 0 COMMENT '紧急程度（0-5星，RuoYi字典配置）',
                                        `attendance_shift` CHAR(1) DEFAULT '0' COMMENT '班次（0=白班 1=夜班，RuoYi字典配置）',
    -- RuoYi 公共字段
                                        `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建者',
                                        `create_time` DATETIME DEFAULT NULL COMMENT '创建时间',
                                        `update_by` VARCHAR(64) DEFAULT '' COMMENT '更新者',
                                        `update_time` DATETIME DEFAULT NULL COMMENT '更新时间',
                                        `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
                                        PRIMARY KEY (`detail_id`),
    -- 物理外键：RuoYi 自动识别主从关系的核心
                                        FOREIGN KEY (`main_id`) REFERENCES `tb_attendance_main` (`main_id`) ON DELETE CASCADE, -- 主表删除，详情表自动删除
                                        FOREIGN KEY (`group_id`) REFERENCES `tb_group` (`group_id`) ON DELETE RESTRICT, -- 班组删除需先清理关联详情
    -- 检查约束：限制紧急程度为0-5星
                                        CHECK (`urgency_level` BETWEEN 0 AND 5)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='每日考勤详情表';

-- ==============================================================================
-- 自动计算触发器：实现考勤详情表的自动计算字段（数据库层面保障数据一致性，推荐启用）
-- ==============================================================================
DELIMITER //

-- 新增考勤详情时自动计算
CREATE TRIGGER `trg_attendance_detail_insert_calc` BEFORE INSERT ON `tb_attendance_detail`
    FOR EACH ROW
BEGIN
    -- 计算实出勤人数（兼容NULL值）
    SET NEW.actual_attend_count = COALESCE(NEW.actual_count, 0) - COALESCE(NEW.leave_count, 0) - COALESCE(NEW.injury_count, 0);
    -- 计算人员缺口
    SET NEW.lack_quota_count = NEW.quota - COALESCE(NEW.actual_count, 0);
    -- 计算出勤率（避免除数为0，保留2位小数）
    IF COALESCE(NEW.actual_count, 0) > 0 THEN
        SET NEW.attendance_rate = ROUND((NEW.actual_attend_count / NEW.actual_count) * 100, 2);
    ELSE
        SET NEW.attendance_rate = 0.00;
END IF;
END//

-- 更新考勤详情时自动计算
CREATE TRIGGER `trg_attendance_detail_update_calc` BEFORE UPDATE ON `tb_attendance_detail`
    FOR EACH ROW
BEGIN
    SET NEW.actual_attend_count = COALESCE(NEW.actual_count, 0) - COALESCE(NEW.leave_count, 0) - COALESCE(NEW.injury_count, 0);
    SET NEW.lack_quota_count = NEW.quota - COALESCE(NEW.actual_count, 0);
    IF COALESCE(NEW.actual_count, 0) > 0 THEN
        SET NEW.attendance_rate = ROUND((NEW.actual_attend_count / NEW.actual_count) * 100, 2);
    ELSE
        SET NEW.attendance_rate = 0.00;
END IF;
END//

DELIMITER ;

-- =============================================================
-- 1. 先插入【班组配置表】测试数据（手动指定group_id=1~4，覆盖正常/停用状态）
-- =============================================================
INSERT INTO `tb_group` (
    `group_id`, `group_name`, `leader_name`, `quota`, `status`,
    `create_by`, `create_time`, `remark`
) VALUES
-- 北车间穿串组相关
(1, '张静新人组', '张静', 24, '0', 'admin', '2025-12-27 00:00:00', '北车间穿串组下属班组'),
(2, '郭艳丽班组', '郭艳丽', 54, '0', 'admin', '2025-12-27 00:00:00', '北车间穿串组下属班组'),
(3, '吕艳芬班组', '吕艳芬', 54, '0', 'admin', '2025-12-27 00:00:00', '北车间穿串组下属班组'),
(4, '李景霞班组', '李景霞', 54, '0', 'admin', '2025-12-27 00:00:00', '北车间穿串组下属班组'),
(5, '北车间穿串组', '赵阳', 42, '0', 'admin', '2025-12-27 00:00:00', '一级班组'),
(6, '许江艳班组', '许江艳', 25, '0', 'admin', '2025-12-27 00:00:00', '北车间穿串组下属班组'),
(7, '质检组', '赵敬', 36, '0', 'admin', '2025-12-27 00:00:00', '北车间穿串组下属组'),
(8, '上料组', '郝亚峰', 7, '0', 'admin', '2025-12-27 00:00:00', '北车间穿串组下属组'),
(9, '内包组', '牛琪', 11, '0', 'admin', '2025-12-27 00:00:00', '北车间穿串组下属组'),
(10, '包装倒库', '牛琪', 4, '0', 'admin', '2025-12-27 00:00:00', '北车间穿串组下属组'),
(11, '外包组', '牛琪', 10, '0', 'admin', '2025-12-27 00:00:00', '北车间穿串组下属组'),
-- 预处理相关
(12, '预处理', '程少华', 36, '0', 'admin', '2025-12-27 00:00:00', '一级班组'),
(13, '金菇穿串机', '杨小芳1', 13, '0', 'admin', '2025-12-27 00:00:00', '预处理下属组'),
(14, '风琴穿串机', '李志红', 17, '0', 'admin', '2025-12-27 00:00:00', '预处理下属组'),
(15, '西4线', '杨泽龙', 18, '0', 'admin', '2025-12-27 00:00:00', '预处理下属组'),
(16, '夜班班组', '郭翠翠', 54, '0', 'admin', '2025-12-27 00:00:00', '预处理下属班组'),
(17, '拉伸膜1组', '赵金星', 11, '0', 'admin', '2025-12-27 00:00:00', '预处理下属组'),
(18, '拉伸膜2组', '张龙起', 13, '0', 'admin', '2025-12-27 00:00:00', '预处理下属组'),
(19, '拉伸膜3组', '胡泽明', 14, '0', 'admin', '2025-12-27 00:00:00', '预处理下属组'),
-- 其他班组
(20, '金菇卷卷机白班', '闫洪强', 15, '0', 'admin', '2025-12-27 00:00:00', '白班设备班组'),
(21, '夜班风琴机', '贾志燚', 13, '0', 'admin', '2025-12-27 00:00:00', '夜班设备班组'),
(22, '王笑娟组', '王笑娟', 18, '0', 'admin', '2025-12-27 00:00:00', '独立班组'),
(23, '包装隧道', '牛琪', 4, '0', 'admin', '2025-12-27 00:00:00', '包装相关班组');
-- =============================================================
-- 2. 再插入【考勤主表】测试数据（手动指定main_id=1~3，对应3天考勤）
-- =============================================================
INSERT INTO `tb_attendance_main` (
    `main_id`, `date`,
    `create_by`, `create_time`, `remark`
) VALUES
-- 2024-05-20 考勤主记录
(1, '2024-05-20', 'admin', '2024-05-20 09:00:00', '正常工作日考勤'),
-- 2024-05-21 考勤主记录
(2, '2024-05-21', 'admin', '2024-05-21 09:00:00', '正常工作日考勤'),
-- 2024-05-22 考勤主记录（周末加班）
(3, '2024-05-22', 'admin', '2024-05-22 09:00:00', '周末加班考勤');

-- =============================================================
-- 3. 最后插入【考勤详情表】测试数据（验证触发器自动计算）
-- 自动计算字段：actual_attend_count/attendance_rate/lack_quota_count 无需手动填写
-- =============================================================
INSERT INTO `tb_attendance_detail` (
    `main_id`, `group_id`, `quota`, `actual_count`, `leave_count`, `injury_count`,
    `urgency_level`, `attendance_shift`, `create_by`, `create_time`, `remark`
) VALUES
-- --------------------------
-- 场景1：2024-05-20 白班（0），装配一组（满员缺口小，低紧急）
-- 自动计算：actual_attend=18-1-0=17 | 出勤率=94.44 | 缺口=20-18=2
(1, 1, 20, 18, 1, 0, 1, '0', 'admin', '2024-05-20 10:00:00', '无异常'),

-- --------------------------
-- 场景2：2024-05-20 白班，焊接二组（满员无缺口，0星紧急）
-- 自动计算：actual_attend=25-0-0=25 | 出勤率=100.00 | 缺口=0
(1, 2, 25, 25, 0, 0, 0, '0', 'admin', '2024-05-20 10:00:00', '全勤'),

-- --------------------------
-- 场景3：2024-05-20 夜班（1），包装三组（缺口大+请假多，3星紧急）
-- 自动计算：actual_attend=22-3-0=19 | 出勤率=86.36 | 缺口=30-22=8
(1, 3, 30, 22, 3, 0, 3, '1', 'admin', '2024-05-20 10:00:00', '人员缺口较大'),

-- --------------------------
-- 场景4：2024-05-21 白班，装配一组（工伤1人，2星紧急）
-- 自动计算：actual_attend=19-0-1=18 | 出勤率=94.74 | 缺口=20-19=1
(2, 1, 20, 19, 0, 1, 2, '0', 'admin', '2024-05-21 10:00:00', '1人工伤'),

-- --------------------------
-- 场景5：2024-05-21 白班，包装三组（极端缺勤，应出勤=0，5星紧急）
-- 自动计算：actual_attend=0 | 出勤率=0.00 | 缺口=30-0=30（触发器自动处理除数为0）
(2, 3, 30, 0, 0, 0, 5, '0', 'admin', '2024-05-21 10:00:00', '全员缺勤'),

-- --------------------------
-- 场景6：2024-05-22 周末加班 白班，焊接二组（部分加班，低紧急）
-- 自动计算：actual_attend=15-2-0=13 | 出勤率=86.67 | 缺口=25-15=10
(3, 2, 25, 15, 2, 0, 1, '0', 'admin', '2024-05-22 10:00:00', '周末加班');

-- =============================================================
-- 4. 调整自增ID起始值（避免手动指定ID与自动生成ID冲突）
-- =============================================================
ALTER TABLE `tb_group` AUTO_INCREMENT = 5;
ALTER TABLE `tb_attendance_main` AUTO_INCREMENT = 4;
ALTER TABLE `tb_attendance_detail` AUTO_INCREMENT = 10;

