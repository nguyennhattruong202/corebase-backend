-- Campuses
INSERT INTO campuses (id, code, name, address)
VALUES ('a1000000-0000-0000-0000-000000000001', 'PVT', 'Phan Văn Trị',
        'Tầng 1, tầng 3 và tầng 5, 672A28 Phan Văn Trị, phường Gò Vấp, thành phố Hồ Chí Minh'),
       ('a1000000-0000-0000-0000-000000000002', 'TK', 'Tô Ký',
        'Tầng 4, Công viên phần mềm Quang Trung, số 01 Tô Ký, phường Trung Mỹ Tây, thành phố Hồ Chí Minh'),
       ('a1000000-0000-0000-0000-000000000003', 'PXL', 'Phan Xích Long',
        'Tầng 8, Tòa nhà 261-263 Phan Xích Long, phường Cầu Kiệu, thành phố Hồ Chí Minh');

-- Teachers
INSERT INTO teachers (id, full_name, gender, email, phone)
VALUES ('b1000000-0000-0000-0000-000000000001', 'Nguyễn Nhật Trường',
        'MALE', 'nhattruongnguyen202@gmail.com', '0865761892');

-- Classes
INSERT INTO classes (name, type, method, status, campus_id, teacher_id)
VALUES ('PVT-Trial-Offline', 'TRIAL', 'OFFLINE', 'ACTIVE',
        'a1000000-0000-0000-0000-000000000001', 'b1000000-0000-0000-0000-000000000001'),
       ('TK-Trial-Offline', 'TRIAL', 'OFFLINE', 'ACTIVE',
        'a1000000-0000-0000-0000-000000000002', 'b1000000-0000-0000-0000-000000000001'),
       ('PVT-Trial-Online', 'TRIAL', 'ONLINE', 'ACTIVE',
        'a1000000-0000-0000-0000-000000000001', 'b1000000-0000-0000-0000-000000000001');

-- Students
INSERT INTO students (code, type, full_name, gender, birth_date)
VALUES ('26072602TN', 'TRIAL', 'Phạm Gia Hân', 'FEMALE', '2017-05-28'),
       ('26072601TN', 'TRIAL', 'Phạm Gia Huy', 'MALE', '2016-08-08');