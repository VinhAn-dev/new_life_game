# Game Design Document (GDD) — NewLife

## 1. Tổng quan
- **Tên dự án:** NewLife
- **Thể loại:** Life Simulation (Turn-based theo năm tuổi)
- **Nền tảng:** Android (Java Native) + Backend Java Spring Boot

## 2. Chỉ số nhân vật (`0..100`)
- **Health (Sức khỏe):** Ảnh hưởng tuổi thọ; `Health <= 0` nhân vật qua đời.
- **Intelligence (Thông minh):** Ảnh hưởng kết quả học tập, thăng tiến và đầu tư.
- **Looks (Ngoại hình):** Ảnh hưởng quan hệ xã hội và một số nghề nghiệp đặc thù.
- **Happiness (Hạnh phúc):** Trạng thái tinh thần; quá thấp gây suy giảm sức khỏe.
- **Money (Tài chính):** Tiền mặt hiện có và giá trị tài sản ròng.

## 3. Giai đoạn cuộc đời
1. `0 - 5 tuổi`: Ấu thơ
2. `6 - 17 tuổi`: Học sinh
3. `18 - 60 tuổi`: Trưởng thành & Sự nghiệp
4. `> 60 tuổi`: Tuổi già & Kế thừa

## 4. Công thức & Cân bằng
Tham số cân bằng được cấu hình tập trung tại `backend/src/main/resources/game-balance.yml`.
