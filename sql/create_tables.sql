-- ====================================================
-- 需求管理系统数据库表结构
-- ====================================================

-- ----------------------------
-- 1. 需求表
-- ----------------------------
DROP TABLE IF EXISTS `tb_demand`;
CREATE TABLE `tb_demand` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `demand_date` DATE NOT NULL COMMENT '需求日期',
  `demand_no` VARCHAR(50) NOT NULL COMMENT '需求编号',
  `customer_name` VARCHAR(100) NOT NULL COMMENT '客户名称',
  `contact_name` VARCHAR(50) NOT NULL COMMENT '联系人姓名',
  `contact_phone` VARCHAR(20) NOT NULL COMMENT '联系人电话',
  `delivery_address` VARCHAR(255) NOT NULL COMMENT '收货地址',
  `plan_delivery_date` DATE NOT NULL COMMENT '计划发货日期',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建人',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '修改人',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_demand_no` (`demand_no`) COMMENT '需求编号唯一索引'
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='需求表';

-- ----------------------------
-- 2. 商品表
-- ----------------------------
DROP TABLE IF EXISTS `tb_product`;
CREATE TABLE `tb_product` (
  `id` BIGINT(20) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `demand_id` BIGINT(20) NOT NULL COMMENT '需求ID（关联tb_demand表）',
  `product_name` VARCHAR(100) NOT NULL COMMENT '商品名称',
  `specification` VARCHAR(100) DEFAULT NULL COMMENT '规格型号',
  `unit` VARCHAR(20) NOT NULL COMMENT '单位',
  `quantity` DECIMAL(10,2) NOT NULL COMMENT '数量',
  `unit_price` DECIMAL(10,2) NOT NULL COMMENT '单价（元）',
  `amount` DECIMAL(12,2) NOT NULL COMMENT '金额（数量×单价）',
  `create_by` VARCHAR(64) DEFAULT '' COMMENT '创建人',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` VARCHAR(64) DEFAULT '' COMMENT '修改人',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  `remark` VARCHAR(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`),
  KEY `idx_demand_id` (`demand_id`) COMMENT '需求ID索引',
  CONSTRAINT `fk_product_demand` FOREIGN KEY (`demand_id`) REFERENCES `tb_demand` (`id`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='商品表';

-- ----------------------------
-- 插入示例数据（可选）
-- ----------------------------
-- INSERT INTO `tb_demand` (`demand_date`, `demand_no`, `customer_name`, `contact_name`, `contact_phone`, `delivery_address`, `plan_delivery_date`, `create_by`, `remark`) 
-- VALUES ('2025-12-24', 'XQ20251224001', '测试客户A', '张三', '13800138000', '北京市朝阳区xxx街道xxx号', '2025-12-30', 'admin', '测试需求');

-- INSERT INTO `tb_product` (`demand_id`, `product_name`, `specification`, `unit`, `quantity`, `unit_price`, `amount`, `create_by`, `remark`) 
-- VALUES (1, '测试商品A', '型号A-001', '件', 10.00, 100.00, 1000.00, 'admin', '测试商品');

