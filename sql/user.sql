CREATE TABLE user (
                      id BIGINT PRIMARY KEY AUTO_INCREMENT,
                      name VARCHAR(50) NOT NULL,
                      age INT,
                      deleted TINYINT DEFAULT 0,
                      create_time DATETIME DEFAULT CURRENT_TIMESTAMP
);