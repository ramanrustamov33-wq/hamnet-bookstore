# Hamnet Bookstore

A full stack online bookstore built with Java, Spring Boot and PostgreSQL.

## Tech Stack

- **Backend:** Java 17, Spring Boot 3.5, Spring Data JPA, Spring Security
- **Database:** PostgreSQL
- **Frontend:** Thymeleaf, HTML, CSS, JavaScript, Bootstrap
- **Admin panel:** SB Admin 2 template
- **Build tool:** Maven

## Features

- User authentication and authorization (Spring Security)
- Book catalog
- Admin panel for managing content
- (add more here)

## Getting Started

### Prerequisites

- JDK 17+
- PostgreSQL

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/ramanrustamov33-wq/hamnet-bookstore.git
   cd hamnet-bookstore
   ```

2. Create a PostgreSQL database named `hamnet`.

3. Set the database password as an environment variable:
   ```powershell
   # Windows (PowerShell)
   $env:DB_PASSWORD="your_password"
   ```
   ```bash
   # Linux / macOS
   export DB_PASSWORD=your_password
   ```

4. Run the application:
   ```bash
   # Windows
   .\mvnw spring-boot:run

   # Linux / macOS
   ./mvnw spring-boot:run
   ```

5. Open http://localhost:8080 in your browser.

### Configuration

| Variable | Default | Description |
|---|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/hamnet` | Database URL |
| `DB_USERNAME` | `postgres` | Database username |
| `DB_PASSWORD` | none (required) | Database password |

## Screenshots
<img width="1893" height="934" alt="image" src="https://github.com/user-attachments/assets/03540f42-9e11-494b-865a-5d1561e2c1e0" />

<img width="1919" height="940" alt="image" src="https://github.com/user-attachments/assets/21425298-d091-4c96-852e-adb3b4cf8781" />


## Author

[ramanrustamov33-wq](https://github.com/ramanrustamov33-wq)
