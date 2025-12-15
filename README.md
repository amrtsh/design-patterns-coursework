# HRM System - Система управління персоналом

## Опис проекту

Курсова робота з дисципліни "Документування програмного забезпечення та шаблони проектування".

**Тема:** Проєкт 6 – Система управління персоналом (HRM)

HRM-система для обліку співробітників, відстеження робочого часу та управління кадровими процесами.

## Основні функції

- ✅ Облік співробітників (ПІБ, посада, контактні дані, відділ)
- ✅ Управління відпустками, лікарняними та відрядженнями
- ✅ Облік робочого часу (графік, відмітки присутності)
- ✅ Кабінет співробітника (заявки на відпустку, перегляд зарплати)
- ✅ Звіти:
  - Кількість співробітників за відділами
  - Витрати на зарплати
  - Аналітика по відпустках і лікарняних

## Технологічний стек

### Backend
- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data MongoDB**
- **Lombok**

### Frontend
- **Thymeleaf** (шаблонізатор)
- **Bootstrap 5.3** (CSS фреймворк)
- **Bootstrap Icons**

### База даних
- **MongoDB 7.0** (NoSQL)
- **Docker** (для запуску MongoDB)

## GoF-шаблони проектування

В проекті використані наступні патерни:

### 1. Singleton (Одинак)
**Файл:** `com.hrm.pattern.AppConfig`

Забезпечує єдиний екземпляр конфігурації додатку (назва компанії, робочі години, податкова ставка).

### 2. Factory Method (Фабричний метод)
**Файл:** `com.hrm.pattern.NotificationFactory`

Створення різних типів сповіщень (Email, SMS, Push) через єдиний інтерфейс.

### 3. Strategy (Стратегія)
**Файл:** `com.hrm.pattern.SalaryStrategy`

Різні стратегії розрахунку зарплати:
- Стандартний розрахунок (погодинна оплата)
- Фіксована ставка
- Розрахунок з бонусами

### 4. Observer (Спостерігач)
**Файл:** `com.hrm.pattern.EventObserver`

Сповіщення про події в системі (прийняття на роботу, затвердження відпустки, відмітка присутності).

### 5. Builder (Будівельник)
**Файл:** `com.hrm.pattern.ReportBuilder`

Покрокова побудова складних звітів з різними параметрами.

## Структура проекту

```
hrm-system/
├── src/main/java/com/hrm/
│   ├── HrmApplication.java          # Головний клас
│   ├── config/
│   │   └── DataInitializer.java     # Ініціалізація тестових даних
│   ├── controller/                   # REST контролери
│   │   ├── HomeController.java
│   │   ├── EmployeeController.java
│   │   ├── DepartmentController.java
│   │   ├── VacationController.java
│   │   ├── AttendanceController.java
│   │   └── ReportController.java
│   ├── model/                        # Моделі даних
│   │   ├── Employee.java
│   │   ├── Department.java
│   │   ├── Vacation.java
│   │   └── Attendance.java
│   ├── repository/                   # Репозиторії MongoDB
│   │   ├── EmployeeRepository.java
│   │   ├── DepartmentRepository.java
│   │   ├── VacationRepository.java
│   │   └── AttendanceRepository.java
│   ├── service/                      # Бізнес-логіка
│   │   ├── EmployeeService.java
│   │   ├── DepartmentService.java
│   │   ├── VacationService.java
│   │   ├── AttendanceService.java
│   │   └── ReportService.java
│   └── pattern/                      # GoF-патерни
│       ├── AppConfig.java            # Singleton
│       ├── NotificationFactory.java  # Factory Method
│       ├── SalaryStrategy.java       # Strategy
│       ├── EventObserver.java        # Observer
│       └── ReportBuilder.java        # Builder
├── src/main/resources/
│   ├── application.properties
│   └── templates/                    # Thymeleaf шаблони
│       ├── index.html
│       ├── fragments/layout.html
│       ├── employee/
│       ├── department/
│       ├── vacation/
│       ├── attendance/
│       └── report/
├── docker-compose.yml                # Docker конфігурація
├── mongo-init.js                     # Ініціалізація MongoDB
├── pom.xml                           # Maven залежності
└── README.md
```

## Встановлення та запуск

### Передумови
- Java 17+
- Maven 3.6+
- Docker та Docker Compose

### Крок 1: Запуск MongoDB через Docker

```bash
docker-compose up -d
```

Це запустить:
- MongoDB на порту `27017`
- Mongo Express (веб-інтерфейс для MongoDB) на порту `8081`

### Крок 2: Збірка проекту

```bash
mvn clean install
```

### Крок 3: Запуск додатку

```bash
mvn spring-boot:run
```

Або запустіть JAR файл:
```bash
java -jar target/hrm-system-1.0.0.jar
```

### Крок 4: Відкрийте браузер

- **Додаток:** http://localhost:8080
- **Mongo Express:** http://localhost:8081

### Головна сторінка (Дашборд)
Відображає основну статистику: кількість співробітників, відділів, заявок на відпустку та загальний фонд зарплати.

### Управління співробітниками
CRUD операції для співробітників з фільтрацією по відділах та статусах.

### Відпустки та відрядження
Створення заявок, їх затвердження або відхилення адміністратором.

### Облік робочого часу
Швидка відмітка Check-in/Check-out, перегляд відвідуваності по датах.

### Звіти
Генерація звітів з використанням Builder патерну.

## API Endpoints

| Метод | URL | Опис |
|-------|-----|------|
| GET | / | Головна сторінка |
| GET | /employees | Список співробітників |
| GET | /employees/new | Форма створення |
| POST | /employees/save | Збереження |
| GET | /departments | Список відділів |
| GET | /vacations | Список відпусток |
| GET | /vacations/pending | Заявки на розгляд |
| GET | /attendance | Облік часу |
| GET | /reports | Звіти |

## Автор

Курсова робота студентки Львівської Політехніки
