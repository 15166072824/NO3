-- 药品库存智能预警功能数据库升级脚本
-- 添加最低库存阈值字段

-- 为药品信息表添加最低库存阈值字段
ALTER TABLE `yaopinxinxi` ADD COLUMN `zuidikucunyuzhi` int(11) NULL DEFAULT 0 COMMENT '最低库存阈值' AFTER `kucun`;

-- 更新现有记录，设置默认最低库存阈值为库存的20%（可根据实际需求调整）
UPDATE `yaopinxinxi` SET `zuidikucunyuzhi` = FLOOR(`kucun` * 0.2) WHERE `zuidikucunyuzhi` = 0 AND `kucun` > 0;
