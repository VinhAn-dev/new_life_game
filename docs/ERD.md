# Entity Relationship Diagram (ERD) — NewLife

> Tài liệu mô tả sơ đồ quan hệ cơ sở dữ liệu PostgreSQL (có thể xuất ra `ERD.png` khi hoàn thiện).

```mermaid
erDiagram
    USERS ||--o{ CHARACTERS : owns
    CHARACTERS ||--o{ LIFE_LOGS : records
    EVENTS ||--o{ CHOICES : has

    USERS {
        uuid id PK
        string device_id
        string username
        timestamp created_at
    }

    CHARACTERS {
        bigint id PK
        uuid user_id FK
        string name
        string gender
        int age
        decimal money
        int health
        int intelligence
        int looks
        int happiness
        boolean is_alive
    }

    EVENTS {
        bigint id PK
        string title
        text description
        int min_age
        int max_age
        string category
        string required_stat
    }

    CHOICES {
        bigint id PK
        bigint event_id FK
        string choice_text
        decimal money_delta
        int health_delta
        int intelligence_delta
        int looks_delta
        int happiness_delta
        text result_log
    }

    LIFE_LOGS {
        bigint id PK
        bigint character_id FK
        int age
        text log_text
    }
```
