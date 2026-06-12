package com.example.nhom18.database;

public class InitData {
    public static final String INSERT_USERS = "INSERT INTO users (username, email, password) VALUES " +
            "('tuannv', 'tuannv25@gmail.com', '123456'), " +
            "('haodq', 'haodq@gmail.com', '123456');";

    public static final String INSERT_CATEGORIES = "INSERT INTO categories (name, icon, color, user_id) VALUES " +
            "('Công việc',    'ic_work',     '#8687E7', 1), " +
            "('Cá nhân',      'ic_personal', '#FF9B57', 1), " +
            "('Học tập',      'ic_study',    '#5CD2E6', 1), " +
            "('Sức khoẻ',     'ic_health',   '#47D67B', 2), " +
            "('Mua sắm',      'ic_shopping', '#FF6B6B', 2);";

    public static final String INSERT_TAGS = "INSERT INTO tags (name, color, user_id) VALUES " +
            "('Quan trọng',  '#FF0000', 1), " +
            "('Khẩn cấp',    '#FF6B00', 1), " +
            "('Bình thường', '#0099FF', 1), " +
            "('Quan trọng',  '#FFD700', 2), " +
            "('Thấp',        '#00CC66', 2);";

    public static final String INSERT_TASKS = "INSERT INTO tasks (title, note, due_date, reminder_time, user_id, category_id, is_completed) VALUES " +
            "('Thi Android',         'Ôn tập chương 1-5',        '2025-06-10', '2025-06-09 07:00', 1, 1, 0), " +
            "('Thi KTPM',            'Ôn tập kiểm thử hộp đen',  '2025-06-12', '2025-06-11 07:00', 1, 3, 0), " +
            "('Nộp báo cáo thực tập','Hoàn thiện chương 3',      '2025-06-15', '2025-06-14 08:00', 1, 1, 0), " +
            "('Tập gym',             'Ngực + vai',                '2025-06-05', '2025-06-05 05:30', 2, 4, 1), " +
            "('Mua thực phẩm',       'Rau, thịt, trứng, sữa',    '2025-06-06', '2025-06-06 06:00', 2, 5, 0);";

    public static final String INSERT_TASKS_TAGS = "INSERT INTO tasks_tags (task_id, tag_id) VALUES " +
            "(1, 1), " +
            "(2, 1), " +
            "(3, 2), " +
            "(4, 3), " +
            "(5, 5);";
}
