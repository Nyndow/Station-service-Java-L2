# 🚗 Service Station Management Application

![Java](https://img.shields.io/badge/Java-17-blue)
![JavaFX](https://img.shields.io/badge/JavaFX-19-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-orange)

## Overview
This is a **JavaFX-based desktop application** for managing a service station. It allows you to manage **materials, inventory, and service records** while connecting to a **MySQL database** to store all data.

The application provides a modern, interactive GUI for everyday operations in a service station.

---

## Features
- **Material Management:**  
  Add, update, delete, and search materials and inventory items.
- **Service Records:**  
  Track services provided, associated materials, and service details.
- **Database Connectivity:**  
  Real-time interaction with a MySQL database.
- **User-Friendly Interface:**  
  Built with JavaFX for a modern GUI experience.

---

## Prerequisites
- Java 11 or higher
- Maven 3.6+
- MySQL 8.0+
- JavaFX (included in dependencies)

## Setup
1. Clone the repository:
   ```bash
   git clone <repository-url>
   cd station-service-java-l2
   ```

2. Configure the database:
   - Create a MySQL database named `station`
   - Update `src/main/resources/config.properties` with your database credentials

3. Build the project:
   ```bash
   mvn clean compile
   ```

4. Run the application:
   ```bash
   mvn javafx:run
   ```

## Project Structure
- `src/main/java/application/` - Main application code
  - `controller/` - Controllers for handling business logic
  - `model/` - Data models
  - `service/` - Utility services
  - `view/` - JavaFX views
- `src/main/resources/` - Configuration files

## Maintainability Improvements
- Added Maven build system
- Extracted SQL queries to constants
- Improved error handling
- Added JavaDoc documentation
- Configurable database settings
- Consistent code formatting

---

## Contributing
1. Follow the existing code style
2. Add tests for new features
3. Update documentation as needed
