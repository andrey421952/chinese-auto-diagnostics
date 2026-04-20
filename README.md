# 🔧 Chinese Auto Diagnostics

<div align="center">

![Version](https://img.shields.io/badge/version-1.0.0-blue)
![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.5-green)
![License](https://img.shields.io/badge/license-MIT-yellow)

**Профессиональная система диагностики китайских автомобилей**

[Установка](#-установка) • [Использование](#-использование) • [Поддерживаемые марки](#-поддерживаемые-марки) • [API](#-api)

</div>

---

## 📋 О проекте

**Chinese Auto Diagnostics** — это веб-приложение для расшифровки кодов ошибок OBD-II
китайских автомобилей. Приложение поддерживает 20+ китайских брендов и содержит
200+ кодов ошибок с подробными описаниями на русском языке.

### Основные возможности

- ✅ **Расшифровка OBD-II кодов** (P, B, C, U коды)
- ✅ **Поддержка 20+ китайских брендов**
- ✅ **Детальные описания** причин и рекомендаций
- ✅ **Оценка серьезности** ошибки (Low/Medium/High/Critical)
- ✅ **Русскоязычный интерфейс**
- ✅ **Встроенная база данных H2**
- ✅ **REST API** для интеграции

---

## 🚀 Установка

### Требования

- Java 17 или выше
- Maven 3.8+
- Git (опционально)

### Шаги установки

```bash
# 1. Клонирование репозитория
git clone https://github.com/your-repo/chinese-auto-diagnostics.git
cd chinese-auto-diagnostics

# 2. Сборка проекта
mvn clean package

# 3. Запуск приложения
mvn spring-boot:run