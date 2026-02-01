# Assignment 4 — SOLID Architecture & Advanced OOP
## Computer Club Management System

**Student:** Dauren Alaukhan
**Course:** Object-Oriented Programming  
**Language:** Java  
**Database:** PostgreSQL  
**Assignment:** Milestone 2 (Refactoring Assignment 3)

---

## 1. Project Overview

This project is a refactored version of **Assignment 3**, redesigned to fully comply with  
**SOLID principles**, **layered architecture**, and **advanced OOP features**.

The system simulates a **Computer Club Management System**, where:
- Users (accounts) have balances
- Computers can be **free** or **taken**
- Taking a computer deducts money from the account balance
- All operations are persisted using **JDBC + PostgreSQL**

No functionality from Assignment 3 was removed — only **restructured and improved**.

---

## 2. Architecture Overview

The project follows a strict layered architecture:

```
Controller → Service → Repository → Database
```

### Responsibilities

**Controller**
- Handles CLI input/output
- Delegates actions to services
- Contains no business logic

**Service**
- Implements business rules and validation
- Handles exceptions
- Core application logic

**Repository**
- Contains JDBC and SQL logic only
- No business rules

---

## 3. SOLID Principles

### S — Single Responsibility Principle
Each class has exactly one responsibility:
- Controller → user interaction
- Service → business logic
- Repository → database access

### O — Open / Closed Principle
The system is open for extension via inheritance and closed for modification.
New entity types can be added without changing existing logic.

### L — Liskov Substitution Principle
Subclasses can replace their parent classes without breaking behavior.

Example:
```java
Computer c1 = new FreeComputer(1);
Computer c2 = new TakenComputer(2, 10);
```

### I — Interface Segregation Principle
Interfaces are small and focused.
Classes depend only on the methods they actually use.

### D — Dependency Inversion Principle
High-level modules depend on abstractions, not concrete implementations.

---

## 4. OOP Design

### Abstract Base Class
`BaseEntity`
- Contains common `id` field
- Declares abstract methods
- Provides shared behavior

### Subclasses
- `Account`
- `Computer` (abstract)
- `FreeComputer`
- `TakenComputer`

This demonstrates:
- Encapsulation
- Inheritance
- Polymorphism

---

## 5. Composition / Aggregation

Logical relationship:
```
Computer → Account
```

- Represented in OOP by `accountId`
- Represented in database using a **foreign key**

---

## 6. Generics

Generics are used in the repository layer:

```java
public interface CrudRepository<T> {
    T findById(int id);
    List<T> findAll();
}
```

Benefits:
- Type safety
- Reusable code
- Clean abstractions

---

## 7. Lambda Expressions

Lambda expressions are used for sorting collections.

Example:
```java
list.sort(Comparator.comparing(BaseEntity::getId));
```

This demonstrates functional programming support in Java.

---

## 8. Reflection (RTTI)

Reflection is demonstrated using `ReflectionUtils`.

It:
- Prints class name
- Lists fields
- Lists methods

Purpose:
- Runtime type inspection
- Understanding class structure dynamically

---

## 9. Exception Handling

Custom exception hierarchy:
- `InvalidInputException`
- `DuplicateResourceException`
- `ResourceNotFoundException`
- `DatabaseOperationException`

Exceptions are handled in the **service layer**, not in the controller.

---

## 10. Database Design

### Tables
- `accounts(account_id, first_name, last_name, balance, pass)`
- `computers(computer_id, status, account_id)`

### Relationships
- `computers.account_id` → `accounts.account_id`

---

## 11. Demonstrated Functionality

- Create accounts
- Check account details
- Update balances
- Take a computer
- Free a computer
- List free and taken computers
- Sorting with lambdas
- Reflection output
- JDBC persistence

---

## 12. How to Run

### Requirements
- Java 17+
- PostgreSQL
- JDBC driver

### Steps
1. Run `schema.sql`
2. Update database credentials
3. Compile and run `Main.java`
4. Use CLI menu

---

## 13. Screenshots

Submission includes screenshots of:
- CRUD operations
- Validation errors
- Sorted lists
- Reflection output

---

## 14. Reflection (Learning Outcome)

Through this assignment I learned:
- Applying SOLID principles in real projects
- Designing layered architecture
- Using generics and lambda expressions
- Working with reflection
- Refactoring without losing functionality

---

## 15. Conclusion

This project fully satisfies all **Assignment 4** requirements:
- SOLID architecture
- Advanced OOP features
- JDBC persistence
- Clean, maintainable code
