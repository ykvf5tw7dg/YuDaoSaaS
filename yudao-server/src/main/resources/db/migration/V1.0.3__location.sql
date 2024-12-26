CREATE TABLE `haoka_province`
(
    `code` VARCHAR(255) NOT NULL COMMENT '省编码',
    `name` VARCHAR(255) COMMENT '省名字',
    PRIMARY KEY (`code`)
) COMMENT  '省';

CREATE TABLE `haoka_city`
(
    `code`         VARCHAR(255) NOT NULL COMMENT '市编码',
    `name`         VARCHAR(255) COMMENT '市名字',
    `province_code` VARCHAR(255) COMMENT '省编码',
    PRIMARY KEY (`code`),
    FOREIGN KEY (`province_code`) REFERENCES `haoka_province` (`code`) ON DELETE SET NULL ON UPDATE CASCADE
) COMMENT  '市';



CREATE TABLE `haoka_area`
(
    `code`         VARCHAR(255) NOT NULL COMMENT '区县编码',
    `name`         VARCHAR(255) COMMENT '区县名字',
    `city_code`     VARCHAR(255) COMMENT '市编码',
    `province_code` VARCHAR(255) COMMENT '省编码',
    PRIMARY KEY (`code`),
    FOREIGN KEY (`city_code`) REFERENCES `haoka_city` (`code`) ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (`province_code`) REFERENCES `haoka_province` (`code`) ON DELETE SET NULL ON UPDATE CASCADE
) COMMENT  '区县';



CREATE TABLE `haoka_street`
(
    `code`         VARCHAR(255) NOT NULL COMMENT '街道编码',
    `name`         VARCHAR(255)COMMENT '街道名字',
    `area_code`     VARCHAR(255)COMMENT '区县编码',
    `province_code` VARCHAR(255)COMMENT '省编码',
    `city_code`     VARCHAR(255)COMMENT '市编码',
    PRIMARY KEY (`code`),
    FOREIGN KEY (`area_code`) REFERENCES `haoka_area` (`code`) ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (`province_code`) REFERENCES `haoka_province` (`code`) ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (`city_code`) REFERENCES `haoka_city` (`code`) ON DELETE SET NULL ON UPDATE CASCADE
) COMMENT '街道';


CREATE TABLE `haoka_village`
(
    `code`         VARCHAR(255) NOT NULL COMMENT '乡村编码',
    `name`         VARCHAR(255)COMMENT '乡村名字',
    `street_code`   VARCHAR(255)COMMENT '街道编码',
    `province_code` VARCHAR(255)COMMENT '省编码',
    `city_code`     VARCHAR(255)COMMENT '市区编码',
    `area_code`     VARCHAR(255)COMMENT '区县编码',
    PRIMARY KEY (`code`),
    FOREIGN KEY (`street_code`) REFERENCES `haoka_street` (`code`) ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (`province_code`) REFERENCES `haoka_province` (`code`) ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (`city_code`) REFERENCES `haoka_city` (`code`) ON DELETE SET NULL ON UPDATE CASCADE,
    FOREIGN KEY (`area_code`) REFERENCES `haoka_area` (`code`) ON DELETE SET NULL ON UPDATE CASCADE
) COMMENT '乡村';
