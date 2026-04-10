-- 创建数据库
CREATE DATABASE IF NOT EXISTS `footprint_system` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `footprint_system`;

-- 创建人员信息表
CREATE TABLE IF NOT EXISTS `personnel` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) NOT NULL COMMENT '姓名',
  `id_number` varchar(20) NOT NULL COMMENT '身份证号',
  `gender` tinyint(1) DEFAULT NULL COMMENT '性别(0:女,1:男)',
  `birth_date` date DEFAULT NULL COMMENT '出生日期',
  `ethnicity` varchar(20) DEFAULT NULL COMMENT '民族',
  `address` varchar(200) DEFAULT NULL COMMENT '住址',
  `contact_phone` varchar(20) DEFAULT NULL COMMENT '联系电话',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_id_number` (`id_number`),
  KEY `idx_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='人员基本信息表';

-- 创建足迹采集记录表
CREATE TABLE IF NOT EXISTS `footprint_record` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `personnel_id` int(11) NOT NULL COMMENT '关联人员ID',
  `collect_time` datetime NOT NULL COMMENT '采集时间',
  `collect_location` varchar(100) DEFAULT NULL COMMENT '采集地点',
  `collector` varchar(50) DEFAULT NULL COMMENT '采集人',
  `left_foot_image_path` varchar(255) DEFAULT NULL COMMENT '左脚足迹图片路径',
  `right_foot_image_path` varchar(255) DEFAULT NULL COMMENT '右脚足迹图片路径',
  `remark` varchar(200) DEFAULT NULL COMMENT '备注',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  KEY `idx_personnel_id` (`personnel_id`),
  KEY `idx_collect_time` (`collect_time`),
  CONSTRAINT `fk_footprint_personnel` FOREIGN KEY (`personnel_id`) REFERENCES `personnel` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='足迹采集记录表';

-- 创建测试数据
-- 插入人员信息
INSERT INTO `personnel` (`name`, `id_number`, `gender`, `birth_date`, `ethnicity`, `address`, `contact_phone`) VALUES
('张三', '110101199001011234', 1, '1990-01-01', '汉族', '北京市朝阳区', '13800138001'),
('李四', '110102199102022345', 1, '1991-02-02', '汉族', '北京市海淀区', '13800138002'),
('王五', '110103199203033456', 1, '1992-03-03', '汉族', '北京市西城区', '13800138003'),
('赵六', '110104199304044567', 1, '1993-04-04', '汉族', '北京市东城区', '13800138004'),
('钱七', '110105199405055678', 1, '1994-05-05', '汉族', '北京市丰台区', '13800138005'),
('孙八', '110106199506066789', 0, '1995-06-06', '汉族', '北京市石景山区', '13800138006'),
('周九', '110107199607077890', 0, '1996-07-07', '汉族', '北京市通州区', '13800138007'),
('吴十', '110108199708088901', 0, '1997-08-08', '汉族', '北京市昌平区', '13800138008');

-- 插入足迹采集记录
INSERT INTO `footprint_record` (`personnel_id`, `collect_time`, `collect_location`, `collector`, `left_foot_image_path`, `right_foot_image_path`, `remark`) VALUES
(1, '2023-01-01 10:00:00', '北京市公安局朝阳分局', '民警A', 'left_foot_1.jpg', 'right_foot_1.jpg', '正常采集'),
(2, '2023-01-02 11:00:00', '北京市公安局海淀分局', '民警B', 'left_foot_2.jpg', 'right_foot_2.jpg', '正常采集'),
(3, '2023-01-03 14:00:00', '北京市公安局西城分局', '民警C', 'left_foot_3.jpg', 'right_foot_3.jpg', '正常采集'),
(4, '2023-01-04 09:00:00', '北京市公安局东城分局', '民警D', 'left_foot_4.jpg', 'right_foot_4.jpg', '正常采集'),
(5, '2023-01-05 15:00:00', '北京市公安局丰台分局', '民警E', 'left_foot_5.jpg', 'right_foot_5.jpg', '正常采集'),
(6, '2023-01-06 10:30:00', '北京市公安局石景山分局', '民警F', 'left_foot_6.jpg', 'right_foot_6.jpg', '正常采集'),
(7, '2023-01-07 13:30:00', '北京市公安局通州分局', '民警G', 'left_foot_7.jpg', 'right_foot_7.jpg', '正常采集'),
(8, '2023-01-08 16:30:00', '北京市公安局昌平分局', '民警H', 'left_foot_8.jpg', 'right_foot_8.jpg', '正常采集'),
(1, '2023-02-01 10:00:00', '北京市公安局朝阳分局', '民警A', 'left_foot_1_2.jpg', 'right_foot_1_2.jpg', '二次采集'),
(2, '2023-02-02 11:00:00', '北京市公安局海淀分局', '民警B', 'left_foot_2_2.jpg', 'right_foot_2_2.jpg', '二次采集'),
(3, '2023-02-03 14:00:00', '北京市公安局西城分局', '民警C', 'left_foot_3_2.jpg', 'right_foot_3_2.jpg', '二次采集');