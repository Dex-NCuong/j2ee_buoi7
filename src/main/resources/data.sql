-- =============================================
-- Course Registration App - Dữ liệu khởi tạo
-- File này chạy tự động khi ứng dụng khởi động
-- =============================================

-- ===== ROLES =====
INSERT IGNORE INTO role (name) VALUES ('ADMIN');
INSERT IGNORE INTO role (name) VALUES ('STUDENT');

-- ===== ADMIN ACCOUNT =====
-- Password: admin123 (BCrypt encoded)
INSERT IGNORE INTO student (username, password, email)
VALUES ('admin',
        '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.',
        'admin@courseapp.com');

-- Gán quyền ADMIN cho tài khoản admin
INSERT IGNORE INTO student_role (student_id, role_id)
SELECT s.student_id, r.role_id
FROM student s, role r
WHERE s.username = 'admin' AND r.name = 'ADMIN';

-- ===== DANH MỤC (Category) =====
INSERT IGNORE INTO category (name) VALUES ('Công nghệ thông tin');
INSERT IGNORE INTO category (name) VALUES ('Kinh tế');
INSERT IGNORE INTO category (name) VALUES ('Ngoại ngữ');
INSERT IGNORE INTO category (name) VALUES ('Khoa học tự nhiên');
INSERT IGNORE INTO category (name) VALUES ('Kỹ thuật');

-- ===== HỌC PHẦN (Course) =====
-- Thêm học phần theo từng danh mục
-- FORMAT: (name, image_url, credits, lecturer, category_id)

-- Công nghệ thông tin
INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Lập trình Java cơ bản',
       'https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=400',
       3, 'TS. Nguyễn Văn A', id FROM category WHERE name = 'Công nghệ thông tin';

INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Lập trình Web với Spring Boot',
       'https://images.unsplash.com/photo-1555066931-4365d14bab8c?w=400',
       4, 'ThS. Trần Thị B', id FROM category WHERE name = 'Công nghệ thông tin';

INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Cơ sở dữ liệu',
       'https://images.unsplash.com/photo-1544383835-bda2bc66a55d?w=400',
       3, 'PGS. Lê Văn C', id FROM category WHERE name = 'Công nghệ thông tin';

INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Mạng máy tính',
       'https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=400',
       3, 'TS. Vũ Văn G', id FROM category WHERE name = 'Công nghệ thông tin';

INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Trí tuệ nhân tạo',
       'https://images.unsplash.com/photo-1677442135703-1787eea5ce01?w=400',
       4, 'PGS. Đặng Thị H', id FROM category WHERE name = 'Công nghệ thông tin';

-- Kinh tế
INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Kinh tế vi mô',
       'https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?w=400',
       2, 'TS. Phạm Thị D', id FROM category WHERE name = 'Kinh tế';

INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Kinh tế vĩ mô',
       'https://images.unsplash.com/photo-1460925895917-afdab827c52f?w=400',
       2, 'ThS. Lý Thị K', id FROM category WHERE name = 'Kinh tế';

-- Ngoại ngữ
INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Tiếng Anh giao tiếp',
       'https://images.unsplash.com/photo-1546410531-bb4caa6b424d?w=400',
       2, 'ThS. Hoàng Văn E', id FROM category WHERE name = 'Ngoại ngữ';

-- Khoa học tự nhiên
INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Toán cao cấp',
       'https://images.unsplash.com/photo-1635070041078-e363dbe005cb?w=400',
       4, 'GS. Ngô Thị F', id FROM category WHERE name = 'Khoa học tự nhiên';

INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Xác suất thống kê',
       'https://images.unsplash.com/photo-1551288049-bebda4e38f71?w=400',
       2, 'TS. Bùi Văn I', id FROM category WHERE name = 'Khoa học tự nhiên';

-- Kỹ thuật
INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'Kỹ thuật phần mềm',
       'https://images.unsplash.com/photo-1504868584819-f8e8b4b6d7e3?w=400',
       3, 'TS. Mai Văn L', id FROM category WHERE name = 'Kỹ thuật';

INSERT IGNORE INTO course (name, image, credits, lecturer, category_id)
SELECT 'React & Frontend Dev',
       'https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=400',
       3, 'ThS. Cao Thị M', id FROM category WHERE name = 'Kỹ thuật';
