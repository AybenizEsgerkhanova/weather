# 🌤️ Weather API

Spring Boot texnologiyası əsasında hazırlanmış REST API layihəsidir. Layihə PostgreSQL verilənlər bazasında saxlanılan hava məlumatlarını şəhər adına əsasən əldə edir və standart JSON formatında təqdim edir.

API cari hava vəziyyəti, saatlıq proqnoz və həftəlik proqnoz məlumatlarını qaytarır. Layihə təmiz arxitektura prinsiplərinə uyğun şəkildə Controller, Service və Repository qatlarına bölünmüşdür.

---

## 🚀 Əsas İmkanlar

* Şəhər adına görə hava məlumatlarının əldə edilməsi
* Cari hava vəziyyətinin təqdim olunması
* Saatlıq hava proqnozu
* Həftəlik hava proqnozu
* PostgreSQL verilənlər bazası inteqrasiyası
* Standart JSON cavab strukturu
* Environment dəyişənləri ilə konfiqurasiya
* CORS dəstəyi
* Laylı (Layered Architecture) quruluş

---

## 🛠 İstifadə Olunan Texnologiyalar

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* PostgreSQL
* Gradle
* Lombok
* CORS

---

## 📂 Layihənin Strukturu

```text
weather
├── src
│   └── main
│       ├── java
│       │   └── com.aybeniz.weather
│       │       ├── controller
│       │       ├── dto
│       │       ├── entity
│       │       ├── repository
│       │       ├── service
│       │       └── WeatherApplication.java
│       └── resources
│           └── application.properties
├── .env
├── .gitignore
├── build.gradle
└── README.md
```

---

## 🗄 Verilənlər Bazası

Layihədə PostgreSQL verilənlər bazasından istifadə olunur.

### Verilənlər Bazasının Adı

```text
weather_db
```

### İstifadə Olunan Cədvəllər

* cities
* current_weather
* daily_weather
* hourly_weather

---

## ⚙️ Konfiqurasiya

Layihənin əsas qovluğunda `.env` faylı yaradılmalıdır:

```env
DB_HOST=localhost
DB_PORT=5432
DB_NAME=weather_db
DB_USER=postgres
DB_PASSWORD=your_password
```

> Qeyd: `your_password` hissəsini PostgreSQL istifadəçi parolunuz ilə əvəz edin.

---

## 🔒 .gitignore

Təhlükəsizlik baxımından `.env` faylı GitHub repozitoriyasına göndərilməməlidir.

```gitignore
.env
build/
.gradle/
.idea/
*.iml
```

---

## 📋 application.properties

```properties
spring.application.name=weather
server.port=8080

spring.config.import=optional:file:.env[.properties]

spring.datasource.url=jdbc:postgresql://${DB_HOST}:${DB_PORT}/${DB_NAME}
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## ▶️ Layihənin İşə Salınması

### 1. Repozitoriyanı klonlayın

```bash
git clone <repository-url>
cd weather
```

### 2. Tətbiqi işə salın

Linux və macOS:

```bash
./gradlew bootRun
```

Windows:

```bash
gradlew bootRun
```

Server uğurla başladıqdan sonra tətbiq aşağıdakı ünvanda əlçatan olacaq:

```text
http://localhost:8080
```

---

## 📡 API İstifadəsi

### Şəhərə görə hava məlumatının əldə edilməsi

**Sorğu**

```http
GET /api/weather?city=Dhaka
```

**Tam URL**

```text
http://localhost:8080/api/weather?city=Dhaka
```

---

## ✅ Uğurlu Cavab

```json
{
  "success": true,
  "message": "OK",
  "data": {
    "city": {
      "name": "Dhaka",
      "country_code": "BD",
      "country_name": "Bangladesh"
    },
    "current": {
      "temperature": 16.00,
      "feels_like": 18.00,
      "wind_speed": 6.70,
      "humidity": 51
    }
  }
}
```

---

## ❌ Xəta Cavabları

### city parametri göndərilmədikdə

**Sorğu**

```http
GET /api/weather
```

**Cavab**

```json
{
  "success": false,
  "message": "city parametri göndərilməyib",
  "data": null
}
```

**Status Kodu**

```text
400 Bad Request
```

---

### Şəhər bazada tapılmadıqda

**Sorğu**

```http
GET /api/weather?city=Paris
```

**Cavab**

```json
{
  "success": false,
  "message": "Şəhər tapılmadı",
  "data": null
}
```

**Status Kodu**

```text
404 Not Found
```

---

## 🧪 Test Ssenariləri

Layihə Postman vasitəsilə aşağıdakı sorğular əsasında yoxlanılmışdır:

```http
GET http://localhost:8080/api/weather?city=Dhaka
GET http://localhost:8080/api/weather?city=Baku
GET http://localhost:8080/api/weather
GET http://localhost:8080/api/weather?city=WrongCity
```

| Ssenari                        | Gözlənilən Nəticə |
| ------------------------------ | ----------------- |
| Mövcud şəhər (Dhaka)           | 200 OK            |
| Mövcud şəhər (Baku)            | 200 OK            |
| city parametri göndərilmədikdə | 400 Bad Request   |
| Mövcud olmayan şəhər           | 404 Not Found     |

---

## 🔮 Gələcək Təkmilləşdirmələr

* Swagger/OpenAPI sənədləşməsi
* Docker dəstəyi
* Redis Cache inteqrasiyası
* Unit və Integration testləri
* Xarici hava servisləri ilə inteqrasiya
* API təhlükəsizliyi və autentifikasiya mexanizmləri

---

## 👩‍💻 Müəllif

**Aybəniz Əsgərxanova**

Java Backend Developer
