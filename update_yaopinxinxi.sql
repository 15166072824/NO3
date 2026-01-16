-- 更新yaopinxinxi表，添加最低库存阈值字段
ALTER TABLE `yaopinxinxi` ADD COLUMN `zuidikucun` int(11) NULL DEFAULT 10 COMMENT '最低库存阈值' AFTER `kucun`;

-- 初始化现有数据的最低库存阈值为10
UPDATE `yaopinxinxi` SET `zuidikucun` = 10 WHERE `zuidikucun` IS NULL;