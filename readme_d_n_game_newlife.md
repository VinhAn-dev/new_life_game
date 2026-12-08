# 🎮 NewLife - Game Mô Phỏng Cuộc Sống (Life Simulation)

**NewLife** là tựa game mô phỏng cuộc sống (Life Simulation) phát triển trên nền tảng Android, nơi người chơi hóa thân và trải nghiệm trọn vẹn một cuộc đời mới từ lúc lọt lòng cho đến khi về già. Mọi lựa chọn ở từng độ tuổi sẽ định hình tính cách, sự nghiệp, tài sản, các mối quan hệ xã hội và di sản để lại cho thế hệ kế tiếp.

Dự án được xây dựng theo kiến trúc **Client-Server hiện đại**, kết hợp sức mạnh của **Android Native (Java)**, **Spring Boot**, **Docker**, **PostgreSQL** và trợ lý lập trình AI **Antigravity**.

---

## 📋 Mục Lục
1. [Ý Tưởng & Thiết Kế Game (GDD)](#-ý-tưởng--thiết-kế-game-gdd)
2. [Kiến Trúc Hệ Thống & Phân Vai Công Cụ](#-kiến-trúc-hệ-thống--phân-vai-công-cụ)
3. [Cấu Trúc Thư Mục Chuẩn (Monorepo)](#-cấu-trúc-thư-mục-chuẩn-monorepo)
4. [Thiết Kế Cơ Sở Dữ Liệu & API Cốt Lõi](#-thiết-kế-cơ-sở-dữ-liệu--api-cốt-lõi)
5. [Kế Hoạch Triển Khai Bản MVP (Chạy Thử Nhanh)](#-kế-hoạch-triển-khai-bản-mvp-chạy-thử-nhanh)
6. [Lộ Trình Phát Triển Toàn Diện (Roadmap)](#-lộ-trình-phát-triển-toàn-diện-roadmap)
7. [Hướng Dẫn Cài Đặt & Khởi Chạy](#-hướng-dẫn-cài-đặt--khởi-chạy)

---

## 💡 Ý Tưởng & Thiết Kế Game (GDD)

### 1. Core Gameplay Loop (Vòng lặp chơi cốt lõi)
* **Khởi tạo nhân vật:** Hệ thống ngẫu nhiên xuất thân (gia cảnh giàu/nghèo, quốc gia, giới tính) cùng các chỉ số bẩm sinh:
  * ❤️ **Sức khỏe (Health - `0..100`):** Ảnh hưởng trực tiếp đến tuổi thọ và khả năng lao động. Nếu `Health <= 0`, nhân vật qua đời.
  * 🧠 **Thông minh (Intelligence - `0..100`):** Quyết định kết quả học tập, khả năng thăng tiến và tỷ lệ thành công khi đầu tư.
  * ✨ **Ngoại hình (Looks - `0..100`):** Ảnh hưởng đến các mối quan hệ tình cảm, xã hội và một số ngành nghề đặc thù.
  * 😊 **Hạnh phúc (Happiness - `0..100`):** Phản ánh trạng thái tinh thần; quá thấp sẽ dẫn đến trầm cảm và suy giảm sức khỏe.
  * 💰 **Tài chính (Money):** Tiền mặt hiện có và tổng giá trị tài sản ròng (nhà cửa, xe cộ, cổ phiếu).
* **Tiến trình theo năm (Turn-based):** Mỗi lần nhấn nút **`+1 Tuổi`**, nhân vật bước sang tuổi mới, hệ thống kích hoạt từ `1–3` sự kiện ngẫu nhiên hoặc sự kiện theo chuỗi cốt truyện phù hợp với giai đoạn cuộc đời (`0–5 tuổi`, `6–17 tuổi`, `18–60 tuổi`, `>60 tuổi`).
* **Ra quyết định (Decision Making):** Người chơi chọn 1 trong các phương án hành động $\rightarrow$ Cộng/trừ chỉ số, thay đổi tiền bạc, cập nhật quan hệ và mở khóa các nhánh sự kiện trong tương lai.
* **Phát triển & Kế thừa:** Đi học $\rightarrow$ Chọn ngành $\rightarrow$ Xin việc / Khởi nghiệp $\rightarrow$ Mua sắm tài sản & Đầu tư $\rightarrow$ Kết hôn, sinh con $\rightarrow$ Chuyển giao thế hệ (tiếp tục chơi đời con khi nhân vật chính qua đời).

### 2. Điểm Nhấn Khác Biệt (USP)
* **Hệ thống Sự kiện Động (Dynamic Event Chains):** Các sự kiện có tính liên kết nhân – quả xuyên suốt cuộc đời (ví dụ: quyết định năm 18 tuổi sẽ tạo ra hệ quả bất ngờ ở tuổi 30).
* **Kinh tế & Đầu tư Thực tế:** Thị trường bất động sản, chứng khoán và khởi nghiệp biến động theo chu kỳ kinh tế (bùng nổ, ổn định, suy thoái).
* **Cân bằng Game Động (Configurable Balance):** Toàn bộ tỷ lệ lạm phát, mức lương, xác suất sự kiện được tách ra file cấu hình riêng để dễ dàng tinh chỉnh mà không cần sửa mã nguồn lõi.

---

## 🛠 Kiến Trúc Hệ Thống & Phân Vai Công Cụ

Dự án áp dụng mô hình **Client-Server** nhằm bảo mật dữ liệu (chống gian lận chỉ số ở client), hỗ trợ lưu tiến trình đám mây và dễ dàng bổ sung kho sự kiện mới từ server mà không bắt buộc người chơi cập nhật app liên tục.

| Công cụ / Công nghệ | Nơi chạy & Vai trò chính trong dự án |
| :--- | :--- |
| **Android Studio (Java)** | **Client App (Chạy trên thiết bị Android):** Xây dựng giao diện người dùng (XML/UI), xử lý animation, hiệu ứng âm thanh, lưu cache cục bộ (Room/SharedPreferences), gọi API và đóng gói file cài đặt (`.apk` / `.aab`). |
| **Java (Spring Boot)** | **Backend Server:** Xây dựng RESTful API, xử lý logic tính toán chỉ số, thuật toán lọc sự kiện (*Event Engine*), nạp dữ liệu kịch bản (*Data Seeder*) và xác thực người chơi. |
| **PostgreSQL** | **Cơ sở dữ liệu chính:** Lưu trữ thông tin người dùng, hồ sơ các kiếp sống, nhật ký cuộc đời, kho sự kiện, nghề nghiệp và tài sản. |
| **Docker & Docker Compose** | **Hạ tầng đóng gói:** Đóng gói Backend Java + PostgreSQL + pgAdmin thành các container đồng nhất, khởi chạy chỉ bằng một câu lệnh trên cả máy local và server VPS. |
| **Antigravity** | **Môi trường phát triển tích hợp AI Agent:** Dùng xuyên suốt cho cả Frontend & Backend để sinh mã khung (boilerplate), thiết kế layout UI, sản xuất hàng loạt kịch bản sự kiện (`JSON`/`SQL`), viết unit test và hỗ trợ debug. |
| **GitHub** | **Quản lý mã nguồn & Tiến độ:** Lưu trữ theo cấu trúc Monorepo, phân chia nhánh làm việc (`main`, `develop`, `feature/*`) và theo dõi task qua GitHub Issues/Projects. |

---

## 📂 Cấu Trúc Thư Mục Chuẩn (Monorepo)

Tổ chức theo mô hình Monorepo giúp đồng bộ hóa tài liệu, dữ liệu kịch bản, Backend và Android Client trên cùng một kho lưu trữ GitHub:

```text
newlife-game/
├── README.md                      # Tài liệu tổng quan, kiến trúc & lộ trình dự án
├── docker-compose.yml             # Khởi chạy đồng bộ Backend + PostgreSQL + pgAdmin
├── .gitignore                     # Loại trừ file build Android, Maven/Gradle, IDE
│
├── docs/                          # Tài liệu thiết kế chi tiết
│   ├── GDD.md                     # Game Design Document (chỉ số, nghề, công thức)
│   └── ERD.png                    # Sơ đồ quan hệ cơ sở dữ liệu
│
├── game-data/                     # Kho dữ liệu thô (JSON/CSV) do Antigravity sinh ra
│   ├── events_childhood.json      # Sự kiện giai đoạn 0 - 17 tuổi
│   ├── events_adult.json          # Sự kiện giai đoạn 18 - 60 tuổi
│   ├── jobs.json                  # Danh sách ngành nghề, yêu cầu bằng cấp & lương
│   └── assets.json                # Danh sách nhà cửa, xe cộ, gói đầu tư
│
├── backend/                       # Dự án Java Spring Boot
│   ├── Dockerfile                 # Đóng gói ứng dụng Backend thành Docker Image
│   ├── pom.xml                    # Quản lý thư viện Maven (Spring Web, JPA, PostgreSQL)
│   └── src/main/
│       ├── java/com/newlife/api/
│       │   ├── config/            # Security, CORS, GameBalanceConfig
│       │   ├── controller/        # REST API Controllers
│       │   ├── dto/               # Request / Response Data Transfer Objects
│       │   ├── entity/            # JPA Entities (Character, Event, Choice, LifeLog...)
│       │   ├── repository/        # Spring Data JPA Repositories
│       │   └── service/           # LifeSimulationService, EventEngine, DataSeeder
│       └── resources/
│           ├── application.yml    # Cấu hình kết nối DB & Server
│           └── game-balance.yml   # Tham số cân bằng game (lạm phát, tỷ lệ bệnh...)
│
└── android-client/                # Dự án Android Native (Java - Android Studio)
    ├── build.gradle
    └── app/src/main/
        ├── java/com/newlife/app/
        │   ├── ui/                # MainActivity, Dialogs, TimelineAdapter
        │   ├── network/           # RetrofitClient, ApiService, DTO Models
        │   ├── local/             # Room DB / SharedPreferences (Cache & Auto-save)
        │   └── utils/             # SoundManager, AdManager, Constants
        └── res/                   # Layout XML, Drawables, Sounds, Strings
```

---

## 🗄 Thiết Kế Cơ Sở Dữ Liệu & API Cốt Lõi

### 1. Các Bảng Dữ Liệu Chính (PostgreSQL)
* `users`: Lưu thông tin tài khoản người chơi (hỗ trợ cả chế độ chơi nhanh `Guest Mode` theo Device ID).
* `characters`: Lưu thông tin nhân vật của từng kiếp sống (`name`, `gender`, `age`, `money`, `health`, `intelligence`, `looks`, `happiness`, `is_alive`).
* `events`: Kho kịch bản sự kiện (`title`, `description`, `min_age`, `max_age`, `category`, `required_stat`).
* `choices`: Các phương án lựa chọn của từng sự kiện (`event_id`, `choice_text`, `money_delta`, `health_delta`, `intelligence_delta`, `looks_delta`, `happiness_delta`, `result_log`).
* `life_logs`: Nhật ký cuộc đời theo từng năm tuổi của nhân vật (`character_id`, `age`, `log_text`).
* `jobs` & `assets`: Danh mục nghề nghiệp và tài sản người chơi sở hữu (mở rộng ở giai đoạn sau MVP).

### 2. Hệ Thống REST API Giai Đoạn MVP
* `POST /api/mvp/characters/new` — Khởi tạo nhân vật mới với chỉ số ngẫu nhiên hoặc tùy chỉnh cơ bản.
* `GET /api/mvp/characters/{id}` — Lấy trạng thái hiện tại và toàn bộ nhật ký cuộc đời (`life_logs`) của nhân vật.
* `POST /api/mvp/characters/{id}/next-year` — Tăng tuổi nhân vật lên `+1`, kiểm tra điều kiện sống/chết và rút ngẫu nhiên 1 sự kiện phù hợp độ tuổi.
* `POST /api/mvp/characters/{id}/choose` — Gửi lựa chọn của người chơi, cập nhật chỉ số nhân vật và ghi nhận vào nhật ký năm đó.

---

## ⚡ Kế Hoạch Triển Khai Bản MVP (Chạy Thử Nhanh)

Trước khi mở rộng toàn bộ tính năng phức tạp, dự án ưu tiên hoàn thành bản **MVP (Minimum Viable Product)** để kiểm chứng luồng kết nối từ Android $\rightarrow$ Backend Java $\rightarrow$ PostgreSQL:

* [ ] **Bước 1 - Dựng Database Docker:** Tạo file `docker-compose.yml` chạy PostgreSQL + pgAdmin; tạo 4 bảng cốt lõi (`characters`, `events`, `choices`, `life_logs`) và nạp sẵn 15 sự kiện mẫu trải dài từ `0` đến `90` tuổi.
* [ ] **Bước 2 - Dựng 4 API lõi Spring Boot:** Dùng Antigravity sinh khung Entity, Repository, Service và Controller cho 4 endpoint MVP; kiểm thử phản hồi JSON bằng Postman/cURL.
* [ ] **Bước 3 - Dựng UI MVP trên Android Studio:**
  * Thanh trạng thái hiển thị: **Tuổi, Tiền, Sức khỏe, Hạnh phúc**.
  * Danh sách cuộn (`RecyclerView`) hiển thị nhật ký cuộc đời theo từng năm.
  * Nút bấm **`+1 Tuổi`** và hộp thoại (`Dialog` / `BottomSheet`) hiển thị sự kiện kèm 2 nút lựa chọn.
  * Kết nối Backend qua thư viện **Retrofit** (trỏ về `http://10.0.2.2:8080/` khi chạy trên Android Emulator).
* [ ] **Bước 4 - Kiểm thử vòng đời hoàn chỉnh:** Chơi thử một kiếp sống liên tục từ `0 tuổi` cho đến khi nhân vật qua đời (`Health <= 0` hoặc `Age >= 90`) và hiển thị màn hình **Tổng kết cuộc đời**.

---

## 🗺 Lộ Trình Phát Triển Toàn Diện (Roadmap)

### Giai đoạn 1: Chuẩn bị & Thiết kế Nền tảng (Tuần 1)
* [x] Chốt ý tưởng cốt lõi, kiến trúc hệ thống và cấu trúc thư mục Monorepo.
* [ ] Hoàn thiện chi tiết tài liệu `docs/GDD.md` và sơ đồ `ERD`.
* [ ] Khởi tạo Repository trên GitHub, thiết lập `.gitignore` chuẩn cho Java/Android.

### Giai đoạn 2: Xây dựng & Chạy Thử Bản MVP (Tuần 2 - 3)
* [ ] Cấu hình `docker-compose.yml` cho Backend + PostgreSQL.
* [ ] Hoàn thành 4 API MVP và bộ nạp dữ liệu mẫu (`DataSeeder`).
* [ ] Hoàn thành màn hình chơi chính trên Android Studio kết nối thành công với Backend.

### Giai đoạn 3: Mở Rộng Hệ Thống Gameplay (Tuần 4 - 6)
* [ ] **Hệ thống Học tập & Nghề nghiệp:** Đi học các cấp, thi đại học, xin việc, phỏng vấn, thăng chức và tăng lương.
* [ ] **Hệ thống Tài sản & Đầu tư:** Mua nhà, mua xe, gửi tiết kiệm, đầu tư bất động sản và chứng khoán theo chu kỳ kinh tế.
* [ ] **Hệ thống Quan hệ & Kế thừa:** Tương tác với gia đình, bạn bè, hẹn hò, kết hôn, sinh con và chuyển giao tài sản cho đời con.
* [ ] **Sản xuất nội dung hàng loạt:** Dùng **Antigravity** sinh hơn 300+ kịch bản sự kiện phân loại theo độ tuổi và ngành nghề vào thư mục `game-data/`.

### Giai đoạn 4: Lưu Trữ Offline, Tối Ưu & Cân Bằng Game (Tuần 7)
* [ ] Tích hợp **Room Database** trên Android để lưu cache cục bộ, chống mất dữ liệu khi rớt mạng giữa chừng.
* [ ] Tinh chỉnh file `game-balance.yml` để cân bằng tỷ lệ lạm phát, mức lương và xác suất sự kiện.
* [ ] Bổ sung hiệu ứng chuyển cảnh (Animation), hiệu ứng âm thanh (SFX) và nhạc nền.

### Giai đoạn 5: Kiểm Thử, Đóng Gói & Phát Hành (Tuần 8+)
* [ ] Viết Unit Test cho các hàm tính toán logic ở Backend; test hiệu năng thực tế trên nhiều kích thước màn hình Android.
* [ ] Triển khai Docker Backend lên máy chủ Cloud/VPS, cấu hình HTTPS và sao lưu database tự động.
* [ ] Tích hợp Firebase Crashlytics / AdMob (tùy chọn), tạo Keystore ký số và xuất file `.aab` phát hành lên Google Play Store.

---

## 🚀 Hướng Dẫn Cài Đặt & Khởi Chạy

### 1. Yêu cầu môi trường
* **JDK 17** hoặc **JDK 21**
* **Docker Desktop** (đã bật Docker Engine)
* **Android Studio** (phiên bản hỗ trợ SDK 34+)
* **Git** & **Antigravity IDE**

### 2. Khởi chạy Backend & Database bằng Docker
```bash
# Di chuyển vào thư mục gốc dự án
cd newlife-game

# Khởi chạy đồng bộ PostgreSQL và Backend Server
docker-compose up -d --build

# Kiểm tra trạng thái các container
docker ps
```

### 3. Chạy ứng dụng trên Android Studio
1. Mở thư mục `android-client/` bằng **Android Studio**.
2. Chờ Gradle đồng bộ các thư viện (`Retrofit`, `Gson`, `Room`, `Material Components`).
3. Kiểm tra cấu hình `BASE_URL` trong file `Constants.java`:
   * Nếu chạy trên **Android Emulator**: `http://10.0.2.2:8080/`
   * Nếu chạy trên **Điện thoại thật (cùng Wi-Fi)**: `http://<IP_LAN_MAY_TINH>:8080/`
4. Chọn thiết bị và nhấn **Run (`Shift + F10`)** để bắt đầu trải nghiệm.