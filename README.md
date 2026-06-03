Weather API

Spring Boot ilə hazırlanmış Weather API layihəsi. Layihə PostgreSQL verilənlər bazasından şəhər üzrə hava məlumatlarını oxuyur və REST API vasitəsilə JSON formatında qaytarır.

Texnologiyalar

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* PostgreSQL
* Gradle
* Lombok
* CORS

Layihə strukturu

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

Verilənlər bazası

Layihədə PostgreSQL istifadə olunur.

Database adı:

weather_db

İstifadə olunan cədvəllər:

cities
current_weather
daily_weather
hourly_weather

.env faylı

Layihənin əsas qovluğunda .env faylı yaradılmalıdır.

DB_HOST=localhost
DB_PORT=5432
DB_NAME=weather_db
DB_USER=postgres
DB_PASSWORD=your_password

your_password yerinə PostgreSQL parolun yazılmalıdır.

.gitignore

.env faylı GitHub-a göndərilməməlidir. Buna görə .gitignore faylında bu qeyd olmalıdır:

.env
build/
.gradle/
.idea/
*.iml

application.properties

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

API Endpoint

Şəhərə görə hava məlumatı

GET /api/weather?city=Dhaka

Tam URL:

http://localhost:8080/api/weather?city=Dhaka

Uğurlu response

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
      "wind_direction": "N-E",
      "pressure": 1013,
      "humidity": 51,
      "uv_index": 5.50,
      "visibility_km": 4.00,
      "visibility_condition": "Haze is affecting visibility",
      "dew_point": 27.00,
      "sunrise_time": "05:30:00",
      "sunset_time": "18:45:00",
      "weather_description": "Scattered Clouds",
      "weather_icon": "03d",
      "recorded_at": "2026-05-24T11:45:00"
    },
    "weekly_forecast": [
      {
        "day_name": "MON",
        "temperature": 30.00,
        "weather_description": "Scattered Clouds",
        "weather_icon": "03d",
        "forecast_date": "2026-05-24"
      }
    ],
    "hourly": [
      {
        "hour_label": "10AM",
        "wind_speed": 6.70,
        "rain_probability": 20,
        "rain_condition": "Sunny"
      }
    ]
  }
}

Xəta response-ları

city parametri göndərilmədikdə

GET /api/weather
{
  "success": false,
  "message": "city parametri göndərilməyib",
  "data": null
}

Status code:

400 Bad Request

Şəhər bazada tapılmadıqda

GET /api/weather?city=Paris
{
  "success": false,
  "message": "Şəhər tapılmadı",
  "data": null
}

Status code:

404 Not Found

Layihəni işə salmaq

Terminalda layihə qovluğuna keç:

cd weather

Gradle ilə run et:

./gradlew bootRun

Windows üçün:

gradlew bootRun

Server başladıqdan sonra bu URL test edilə bilər:

http://localhost:8080/api/weather?city=Dhaka

Postman testləri

Aşağıdakı sorğular Postman ilə test edilib:

GET http://localhost:8080/api/weather?city=Dhaka
GET http://localhost:8080/api/weather?city=Baku
GET http://localhost:8080/api/weather
GET http://localhost:8080/api/weather?city=WrongCity

Gözlənilən statuslar:

Dhaka üçün: 200 OK
Baku üçün: 200 OK
city parametri olmadıqda: 400 Bad Request
bazada olmayan şəhər üçün: 404 Not Found

GitHub

Layihədə .env faylı .gitignore daxilindədir və GitHub-a göndərilmir.

Commit nümunələri:

git add .
git commit -m "Add weather API project"
git push -u origin master

Müəllif

Aybeniz Esgerkhanova
