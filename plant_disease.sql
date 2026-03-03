-- ======================================
-- FILE: plant_disease.sql
-- Database: plant_disease
-- ======================================

-- Xóa database nếu đã tồn tại
DROP DATABASE IF EXISTS plant_disease;

-- Tạo database mới
CREATE DATABASE plant_disease
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE plant_disease;

-- ======================================
-- TABLE: users
-- ======================================
CREATE TABLE users (
    id_user INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50),
    full_name VARCHAR(50),
    email VARCHAR(50),
    password VARCHAR(50),
    permisions INT -- 1: Admin, 0: User
);

INSERT INTO users (first_name, full_name, email, password, permisions) VALUES
('An', 'Nguyen Van An', 'an@gmail.com', MD5('123456'), 1),
('Binh', 'Tran Van Binh', 'binh@gmail.com', MD5('123456'), 0),
('Cuong', 'Le Van Cuong', 'cuong@gmail.com', MD5('123456'), 0),
('Dung', 'Pham Van Dung', 'dung@gmail.com', MD5('123456'), 0),
('Huy', 'Hoang Van Huy', 'huy@gmail.com', MD5('123456'), 0),
('Khanh', 'Do Van Khanh', 'khanh@gmail.com', MD5('123456'), 0),
('Lam', 'Bui Van Lam', 'lam@gmail.com', MD5('123456'), 0),
('Minh', 'Nguyen Gia Minh', 'minh@gmail.com', MD5('123456'), 1),
('Nam', 'Tran Van Nam', 'nam@gmail.com', MD5('123456'), 0),
('Phong', 'Le Van Phong', 'phong@gmail.com', MD5('123456'), 0);

-- ======================================
-- TABLE: diseases
-- ======================================
CREATE TABLE diseases (
    id_disease INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50),
    is_danger BOOLEAN,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO diseases (name, is_danger) VALUES
('Leaf Spot', 1),
('Powdery Mildew', 1),
('Root Rot', 1),
('Rust Disease', 0),
('Bacterial Blight', 1),
('Healthy', 0),
('Mosaic Virus', 1),
('Wilt Disease', 1),
('Anthracnose', 0),
('Scab Disease', 0);

-- ======================================
-- TABLE: images
-- ======================================
CREATE TABLE images (
    id_image INT AUTO_INCREMENT PRIMARY KEY,
    id_disease INT,
    file_name VARCHAR(50),
    path VARCHAR(50),
    description VARCHAR(50),
    is_verify INT,
    CONSTRAINT fk_images_disease
        FOREIGN KEY (id_disease)
        REFERENCES diseases(id_disease)
        ON DELETE CASCADE
);

INSERT INTO images (id_disease, file_name, path, description, is_verify) VALUES
(1, 'img1.jpg', '/images/img1.jpg', 'Leaf spot image', 1),
(2, 'img2.jpg', '/images/img2.jpg', 'Powdery mildew', 1),
(3, 'img3.jpg', '/images/img3.jpg', 'Root rot sample', 0),
(4, 'img4.jpg', '/images/img4.jpg', 'Rust disease', 1),
(5, 'img5.jpg', '/images/img5.jpg', 'Blight disease', 1),
(6, 'img6.jpg', '/images/img6.jpg', 'Healthy leaf', 1),
(7, 'img7.jpg', '/images/img7.jpg', 'Virus symptom', 0),
(8, 'img8.jpg', '/images/img8.jpg', 'Wilt symptom', 1),
(9, 'img9.jpg', '/images/img9.jpg', 'Anthracnose', 0),
(10, 'img10.jpg', '/images/img10.jpg', 'Scab disease', 1);

-- ======================================
-- TABLE: users_images
-- ======================================
CREATE TABLE users_images (
    id_image INT,
    id_user INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id_image, id_user),
    CONSTRAINT fk_users_images_image
        FOREIGN KEY (id_image)
        REFERENCES images(id_image)
        ON DELETE CASCADE,
    CONSTRAINT fk_users_images_user
        FOREIGN KEY (id_user)
        REFERENCES users(id_user)
        ON DELETE CASCADE
);

INSERT INTO users_images (id_image, id_user) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4),
(5, 5),
(6, 6),
(7, 7),
(8, 8),
(9, 9),
(10, 10);

-- ======================================
-- TABLE: sensors
-- ======================================
CREATE TABLE IF NOT EXISTS sensors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    temperature FLOAT,
    humidity FLOAT,
    light_intensity INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ======================================
-- END FILE
-- ======================================
