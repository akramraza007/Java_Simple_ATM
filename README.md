# Simple ATM System

A lightweight, console-based **Automated Teller Machine (ATM)** application written in Java. This project simulates basic banking transactions with real-time input validation.

---

## 🚀 Features

* **Check Balance:** Instant view of your current account funds.
* **Deposit:** Add money to your account (validates against negative inputs).
* **Withdraw:** Deduct funds with built-in checks for insufficient balance.
* **Error Handling:** Robust validation for non-numeric inputs using `Scanner.hasNext()`.

---

## 🛠️ Technical Implementation

The application utilizes several core Java concepts:
* **Static Variables:** Manages a persistent balance throughout the session.
* **Switch-Case Logic:** Handles menu navigation efficiently.
* **String Formatting:** Uses `String.format("%.2f", balance)` to ensure currency is displayed to two decimal places.
* **Input Streams:** Utilizes `java.util.Scanner` for interactive user sessions.

---



## 💻 Getting Started

### Prerequisites
* **JDK 8** or higher installed on your machine.
* A terminal or IDE (VS Code, IntelliJ, Eclipse).

### Installation & Execution
### 📥 Installation & Execution
1. **Clone the Repository:**
   Open your terminal and run the following command to pull the project to your local machine:
```bash
git clone https://github.com/akramraza007/Java_Simple_ATM.git
cd ArrayMiniUtilities
```
2. **Run the application:**
``` bash
java SimpleATM.java
```


---

## 🖥️ Sample Output

Here is what you will see when running the application:

```text
Welcome to the Java ATM!

--- ATM Menu ---
1. Check Balance
2. Deposit Money
3. Withdraw Money
4. Exit
Please select an option (1-4): 2
Enter amount to deposit: $250.50
Successfully deposited $250.50
Current Balance: $1250.50

--- ATM Menu ---
1. Check Balance
2. Deposit Money
3. Withdraw Money
4. Exit
Please select an option (1-4): 3
Enter amount to withdraw: $2000
Error: Insufficient funds.

--- ATM Menu ---
1. Check Balance
2. Deposit Money
3. Withdraw Money
4. Exit
Please select an option (1-4): 4
Thank you for using Java ATM. Goodbye!
```