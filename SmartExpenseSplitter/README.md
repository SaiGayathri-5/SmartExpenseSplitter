# Smart Expense Splitter

A Core Java console-based application that helps a group of friends manage shared expenses, calculate individual balances, and determine who owes money to whom.

## Project Overview

Smart Expense Splitter simplifies expense sharing among friends. Users can add friends, record expenses, calculate equal shares, view individual balances, and generate settlement details.

## Features

- Add and display friends.
- Search friends by name.
- Record and display expenses.
- Calculate total group expenses.
- Calculate each friend's equal share.
- View individual friend balances.
- Automatically calculate settlements (who pays whom).
- Interactive console-based menu.
- Input validation and error handling.
- Automatic ID generation.

## Technologies Used

- Java (JDK 17+)
- Object-Oriented Programming (OOP)
- Collections – ArrayList
- Exception Handling
- Scanner Class
- Eclipse IDE

## Project Structure

```text
SmartExpenseSplitter/
│
├── src/
│   └── com.expensesplitter/
│       ├── model/
│       │   ├── Friend.java
│       │   └── Expense.java
│       │
│       ├── service/
│       │   ├── FriendService.java
│       │   ├── ExpenseService.java
│       │   ├── BalanceService.java
│       │   └── SettlementService.java
│       │
│       └── main/
│           └── Main.java
│
├── screenshots/
│   ├── main-menu.png
│   ├── friends-and-expenses.png
│   └── final-settlement.png
│
└── README.md
```

## Application Screenshots

### 1. Main Menu

![Main Menu](screenshots/main-menu.png)

### 2. Friends and Expenses

![Friends and Expenses](screenshots/friends-and-expenses.png)

### 3. Final Settlement

![Final Settlement](screenshots/final-settlement.png)

## Sample Calculation

Suppose three friends share the following expenses:

| Friend | Amount Paid |
|---|---:|
| Gayathri | ₹1,000 |
| Priya | ₹500 |
| Anjali | ₹300 |
| **Total** | **₹1,800** |

Equal share per friend = ₹1,800 / 3 = ₹600.

### Final Settlement

```text
Priya pays Rs.100.0 to Gayathri
Anjali pays Rs.300.0 to Gayathri
```

## How to Run the Project

1. Clone or download this repository.
2. Open Eclipse IDE.
3. Import the project into Eclipse.
4. Make sure JDK 17 or above is configured.
5. Open `Main.java`.
6. Right-click and select **Run As → Java Application**.
7. Use the console menu to manage friends and expenses.

## Concepts Practiced

- Classes and Objects
- Constructors
- Encapsulation
- Getters and Setters
- Object Relationships
- ArrayList
- Loops and Conditional Statements
- Methods
- Scanner Class
- Exception Handling
- Basic Business Logic

## Current Limitations

- Data is stored in memory using ArrayList.
- Data disappears when the application closes.
- Expenses are currently split equally among all friends.
- No database integration yet.

## Future Enhancements

- MySQL database integration using JDBC.
- Permanent storage of friends and expenses.
- Unequal expense splitting.
- Expense history and reports.
- Graphical user interface.

## Author

**Sai Gayathri**

GitHub: [SaiGayathri-5](https://github.com/SaiGayathri-5)

## License

This project is open-source and available for learning and educational purposes.