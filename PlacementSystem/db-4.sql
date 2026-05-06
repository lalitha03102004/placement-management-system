ALTER TABLE students ADD password VARCHAR(100);

CREATE TABLE admin (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    password VARCHAR(50)
);

INSERT INTO admin(username,password) VALUES('admin','admin123');