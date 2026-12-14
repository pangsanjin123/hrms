-- 集成测试用 H2 内存库建表脚本（与 MySQL 中 employee 表结构一致）
DROP TABLE IF EXISTS employee;

CREATE TABLE employee (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    name    VARCHAR(50) NOT NULL,
    gender  VARCHAR(10),
    age     INT,
    phone   VARCHAR(20),
    address VARCHAR(100)
);
