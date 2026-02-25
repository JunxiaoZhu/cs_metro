CREATE TABLE position_info (
id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID，自增',
target_type TINYINT NOT NULL DEFAULT 0 COMMENT '地址类型（0地铁站，1员工住址）',
target_message VARCHAR(200) COMMENT '地铁站名称 或 员工工号',
address VARCHAR(255) NOT NULL COMMENT '结构化地址信息',
country VARCHAR(100) COMMENT '国家',
province VARCHAR(100) COMMENT '省',
city VARCHAR(100) COMMENT '城市',
citycode VARCHAR(20) COMMENT '城市编码',
district VARCHAR(100) COMMENT '区',
street VARCHAR(100) COMMENT '街道',
number VARCHAR(50) COMMENT '门牌',
adcode VARCHAR(20) COMMENT '区域编码',
location POINT COMMENT '坐标点（经度,纬度）',
level VARCHAR(50) COMMENT '匹配级别',
created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
is_format INT DEFAULT 0 COMMENT '是否进行过格式化处理'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='位置信息表';

CREATE TABLE position_relation (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID，自增',
    source_position_id INT NOT NULL COMMENT '初始位置ID',
    target_position_id INT NOT NULL COMMENT '目标位置ID',
    duration INT NOT NULL COMMENT '用时（单位：秒）',
    distance INT COMMENT '距离（单位：米）',
    path_description TEXT COMMENT '路径说明',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='位置信息关联表';