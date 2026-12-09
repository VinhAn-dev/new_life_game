-- ==========================================================
-- NewLife MVP Schema & Seed Data (PostgreSQL)
-- ==========================================================

CREATE TABLE IF NOT EXISTS characters (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    gender VARCHAR(255) NOT NULL,
    age INTEGER NOT NULL DEFAULT 0,
    money BIGINT NOT NULL DEFAULT 0,
    health INTEGER NOT NULL DEFAULT 80,
    intelligence INTEGER NOT NULL DEFAULT 60,
    looks INTEGER NOT NULL DEFAULT 60,
    happiness INTEGER NOT NULL DEFAULT 80,
    is_alive BOOLEAN NOT NULL DEFAULT TRUE,
    death_reason VARCHAR(255),
    pending_event_id BIGINT
);

CREATE TABLE IF NOT EXISTS events (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    min_age INTEGER NOT NULL,
    max_age INTEGER NOT NULL,
    category VARCHAR(255) NOT NULL,
    required_stat VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS choices (
    id BIGSERIAL PRIMARY KEY,
    event_id BIGINT NOT NULL REFERENCES events(id) ON DELETE CASCADE,
    choice_text VARCHAR(255) NOT NULL,
    money_delta BIGINT NOT NULL DEFAULT 0,
    health_delta INTEGER NOT NULL DEFAULT 0,
    intelligence_delta INTEGER NOT NULL DEFAULT 0,
    looks_delta INTEGER NOT NULL DEFAULT 0,
    happiness_delta INTEGER NOT NULL DEFAULT 0,
    result_log TEXT NOT NULL
);

CREATE TABLE IF NOT EXISTS life_logs (
    id BIGSERIAL PRIMARY KEY,
    character_id BIGINT NOT NULL REFERENCES characters(id) ON DELETE CASCADE,
    age INTEGER NOT NULL,
    log_text TEXT NOT NULL
);

DO $$
DECLARE
    v_event_id BIGINT;
BEGIN
    IF (SELECT COUNT(*) FROM events) = 0 THEN
        -- Nhóm tuổi 0 - 5
        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Những bước đi đầu tiên', 'Bạn bắt đầu tập đi trong phòng khách trước sự cổ vũ của bố mẹ.', 0, 3, 'CHILDHOOD', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Mạnh dạn bước tới', 0, 3, 2, 0, 5, 'Bạn bước đi vững vàng và nhận được tràng pháo tay từ cả nhà.'),
            (v_event_id, 'Ngồi xuống chơi xếp hình', 0, 0, 4, 0, 3, 'Bạn say mê xếp các khối gỗ nhiều màu sắc.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Ngày đầu đi mẫu giáo', 'Hôm nay là ngày đầu tiên bạn đến trường mầm non và làm quen với bạn mới.', 4, 5, 'CHILDHOOD', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Chủ động chia sẻ đồ chơi', 0, 0, 2, 2, 6, 'Bạn nhanh chóng kết thân được với những người bạn đầu tiên.'),
            (v_event_id, 'Ngồi yên quan sát lớp học', 0, 1, 3, 0, -2, 'Bạn hơi rụt rè nhưng quan sát rất kỹ mọi thứ xung quanh.');

        -- Nhóm tuổi 6 - 17
        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Buổi tựu trường lớp 1', 'Bạn bước vào tiểu học với chiếc cặp sách mới toanh.', 6, 9, 'EDUCATION', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Chăm chú nghe cô giảng bài', 0, 0, 6, 0, 2, 'Bạn tiếp thu bài học rất nhanh và được cô giáo khen ngợi.'),
            (v_event_id, 'Chạy nhảy vui đùa giờ ra chơi', 0, 5, 1, 0, 6, 'Bạn tràn đầy năng lượng và có nhiều kỷ niệm vui cùng bạn bè.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Cuộc thi học sinh giỏi', 'Nhà trường tổ chức kỳ thi chọn đội tuyển học sinh giỏi cấp quận.', 10, 12, 'EDUCATION', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Đăng ký ôn luyện nghiêm túc', 500, -3, 8, 0, 3, 'Bạn đạt giải khuyến khích và nhận được phần thưởng nhỏ.'),
            (v_event_id, 'Dành thời gian đá bóng cùng nhóm bạn', 0, 6, 0, 1, 7, 'Thể lực của bạn cải thiện rõ rệt qua những buổi chiều trên sân cỏ.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Rung động đầu đời', 'Một người bạn cùng lớp thường xuyên mượn vở ghi chép của bạn.', 13, 15, 'RELATIONSHIP', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Giúp bạn ôn bài trước giờ kiểm tra', 0, 0, 4, 2, 8, 'Hai bạn cùng tiến bộ và trở thành đôi bạn thân thiết.'),
            (v_event_id, 'Tập trung vào mục tiêu học tập riêng', 0, 0, 6, 0, -1, 'Bạn giữ vững thành tích học tập đứng đầu lớp.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Áp lực kỳ thi tốt nghiệp', 'Kỳ thi cuối cấp đang đến gần với khối lượng kiến thức lớn.', 16, 17, 'EDUCATION', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Lập thời gian biểu ôn thi khoa học', 0, 2, 7, 0, 2, 'Bạn cân bằng tốt giữa học tập và nghỉ ngơi.'),
            (v_event_id, 'Thức khuya cày đề liên tục', 0, -8, 9, -2, -6, 'Điểm thi thử tăng cao nhưng sức khỏe của bạn bị ảnh hưởng.');

        -- Nhóm tuổi 18+
        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Bước ngoặt tuổi 18', 'Bạn đứng trước quyết định học đại học hay đi làm sớm.', 18, 20, 'CAREER', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Thi vào đại học', -5000, -2, 10, 0, 4, 'Bạn trúng tuyển đại học và mở ra chân trời tri thức mới.'),
            (v_event_id, 'Đi làm kiếm thu nhập ngay', 8000, -3, 3, 0, 2, 'Bạn sớm tự lập tài chính và tích lũy kinh nghiệm thực tế.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Cơ hội việc làm đầu tiên', 'Một công ty công nghệ mời bạn tham gia dự án mới với lịch làm việc dày đặc.', 21, 24, 'CAREER', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Nhận việc và nỗ lực hết mình', 12000, -5, 6, 0, 4, 'Bạn hoàn thành xuất sắc kỳ thử việc và nhận mức lương đầu tiên.'),
            (v_event_id, 'Chọn công việc nhẹ nhàng hơn', 5000, 3, 2, 1, 6, 'Bạn có nhiều thời gian chăm sóc bản thân và theo đuổi sở thích.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Khởi nghiệp hay ổn định', 'Bạn tích lũy được một khoản vốn và đứng trước cơ hội góp vốn mở cửa hàng.', 25, 29, 'FINANCE', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Mạo hiểm đầu tư khởi nghiệp', 20000, -6, 5, 0, 6, 'Dự án bước đầu có lãi giúp tài sản của bạn tăng lên đáng kể.'),
            (v_event_id, 'Gửi tiết kiệm và giữ công việc hiện tại', 6000, 2, 1, 0, 3, 'Cuộc sống của bạn duy trì ở mức ổn định và an toàn.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Mua tài sản lớn đầu tiên', 'Giá bất động sản đang biến động, bạn cân nhắc mua căn hộ trả góp.', 30, 35, 'FINANCE', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Ký hợp đồng mua nhà', -15000, -2, 3, 2, 8, 'Bạn sở hữu ngôi nhà đầu tiên, tạo nền tảng vững chắc cho tương lai.'),
            (v_event_id, 'Tiếp tục thuê nhà và đầu tư chứng khoán', 9000, 0, 4, 0, 2, 'Danh mục đầu tư của bạn sinh lời khá tốt trong năm nay.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Thăng tiến tuổi trung niên', 'Sếp đề xuất bạn đảm nhận vị trí quản lý cấp trung với nhiều trách nhiệm hơn.', 36, 44, 'CAREER', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Chấp nhận thử thách vị trí mới', 25000, -6, 4, 0, 5, 'Thu nhập tăng vọt nhưng áp lực công việc khiến bạn hay mệt mỏi.'),
            (v_event_id, 'Giữ vị trí chuyên môn để dành thời gian cho gia đình', 10000, 4, 2, 0, 8, 'Bạn có những bữa cơm ấm áp và tinh thần luôn phấn chấn.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Kiểm tra sức khỏe định kỳ', 'Bác sĩ khuyên bạn nên thay đổi thói quen sinh hoạt ở tuổi trung niên.', 45, 54, 'HEALTH', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Tập thể dục đều đặn và ăn uống lành mạnh', -2000, 12, 0, 3, 6, 'Các chỉ số sức khỏe của bạn cải thiện vượt bậc.'),
            (v_event_id, 'Bỏ qua lời khuyên và tiếp tục làm việc quá sức', 8000, -14, 0, -2, -5, 'Bạn kiếm thêm tiền nhưng cơ thể bắt đầu xuất hiện nhiều dấu hiệu mệt mỏi.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Kế hoạch trước tuổi nghỉ hưu', 'Bạn bắt đầu tính đến phương án tài chính cho những năm tháng hưu trí.', 55, 62, 'FINANCE', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Đầu tư vào quỹ hưu trí an toàn', 6000, 2, 2, 0, 5, 'Bạn yên tâm khi nguồn thu nhập thụ động đã được đảm bảo.'),
            (v_event_id, 'Chi tiền cho một chuyến du lịch vòng quanh đất nước', -8000, 4, 1, 2, 12, 'Chuyến đi mang lại cho bạn niềm vui và ký ức khó quên.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Cuộc sống an nhàn tuổi hưu', 'Con cháu bận rộn với công việc riêng, bạn có nhiều thời gian rảnh rỗi.', 63, 74, 'LIFESTYLE', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Tham gia câu lạc bộ dưỡng sinh', -500, 8, 1, 1, 9, 'Bạn tìm được nhiều người bạn cùng lứa tuổi và luôn lạc quan.'),
            (v_event_id, 'Ở nhà đọc sách và chăm sóc vườn cây', 0, 3, 4, 0, 6, 'Khu vườn nhỏ giúp tâm hồn bạn luôn thư thái mỗi ngày.');

        INSERT INTO events (title, description, min_age, max_age, category, required_stat)
        VALUES ('Di sản cho thế hệ sau', 'Ở tuổi xế chiều, bạn nhìn lại chặng đường đã qua và nghĩ về gia đình.', 75, 95, 'LEGACY', NULL)
        RETURNING id INTO v_event_id;
        INSERT INTO choices (event_id, choice_text, money_delta, health_delta, intelligence_delta, looks_delta, happiness_delta, result_log)
        VALUES
            (v_event_id, 'Viết hồi ký và chia sẻ kinh nghiệm cho con cháu', 0, -4, 3, 0, 10, 'Những câu chuyện cuộc đời bạn trở thành nguồn cảm hứng cho thế hệ sau.'),
            (v_event_id, 'Nghỉ ngơi tĩnh dưỡng và chăm sóc sức khỏe', -3000, 4, 0, 0, 5, 'Bạn tận hưởng những năm tháng bình yên bên người thân.');
    END IF;
END $$;
