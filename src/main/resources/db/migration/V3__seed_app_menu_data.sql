-- Level 1: root menus
INSERT INTO app_menu (id, code, name, description, icon, path, sort_order, parent_id)
VALUES (1, 'tai-chinh', 'Tài chính', 'Quản lý thu chi', 'wallet', '/finance', 1, NULL),
       (2, 'suc-khoe', 'Sức khoẻ', 'Theo dõi sức khoẻ', 'heart-rate', '/health', 2, NULL),
       (3, 'cong-viec', 'Công việc', 'Quản lý task dự án', 'checklist', '/tasks', 3, NULL);

-- Level 2: children of Tài chính
INSERT INTO app_menu (id, code, name, description, icon, path, sort_order, parent_id)
VALUES (10, 'thu-nhap', 'Thu nhập', 'Ghi nhận thu nhập', 'trending-up', '/finance/income', 1, 1),
       (11, 'chi-tieu', 'Chi tiêu', 'Theo dõi chi tiêu', 'trending-down', '/finance/expense', 2, 1),
       (12, 'ngan-sach', 'Ngân sách', 'Lập kế hoạch ngân sách', 'chart-pie', '/finance/budget', 3, 1);

-- Level 3: children of Chi tiêu
INSERT INTO app_menu (id, code, name, description, icon, path, sort_order, parent_id)
VALUES (20, 'an-uong', 'Ăn uống', 'Chi phí ăn uống', 'fork', '/finance/expense/food', 1, 11),
       (21, 'di-chuyen', 'Di chuyển', 'Xăng xe, taxi', 'car', '/finance/expense/transport', 2, 11);

SELECT setval('app_menu_id_seq', 100);