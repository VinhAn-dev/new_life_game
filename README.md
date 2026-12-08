# 🎮 NewLife - Game Mô Phỏng Cuộc Sống (Life Simulation)

Tài liệu chi tiết và lộ trình phát triển gốc xem tại [readme_d_n_game_newlife.md](./readme_d_n_game_newlife.md).

## Cấu trúc Monorepo

- `docs/` — Tài liệu thiết kế game (`GDD.md`) và sơ đồ cơ sở dữ liệu (`ERD.md`).
- `game-data/` — Kho dữ liệu kịch bản JSON (`events_childhood.json`, `events_adult.json`, `jobs.json`, `assets.json`).
- `backend/` — Server RESTful API viết bằng Java Spring Boot + PostgreSQL.
- `android-client/` — Ứng dụng Android Native (Java).
- `docker-compose.yml` — Khởi chạy đồng bộ PostgreSQL, pgAdmin và Backend.

## Khởi chạy nhanh với Docker

```bash
docker-compose up -d --build
```
