# Banking-System
A lightweight, console-based banking application built in Java. It features secure PIN storage using BCrypt hashing and precise monetary calculations with `BigDecimal`.
---
## Features
* **Account Management**: Create accounts with a unique numeric ID and initial deposit.
* **Secure PIN Hashing**: Uses `jBCrypt` to hash and verify user PINs.
* **Financial Accuracy**: Utilizes `BigDecimal` to prevent floating-point precision errors.
* **Operations**:
  * Deposit funds
  * Authenticated withdrawals (PIN protected)
  * Balance inquiries
---
## Tech Stack
* **Language:** Java 17
* **Build Tool:** Maven
* **Dependencies:** [jBCrypt (0.4)](https://www.mindrot.org/projects/jBCrypt/)
---
## Project Structure
```text
├── src/main/java/com/example/
│   └── App.java           # Core application & Account logic
├── .editorconfig          # Code style & formatting rules
├── .gitignore             # Standard build & IDE ignore rules
├── pom.xml                # Maven project configuration
└── README.md
