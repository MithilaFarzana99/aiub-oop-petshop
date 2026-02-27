# AIUB OOP PetShop (Java)

A console-based **Pet Shop Management System** built in Java to practice **Object-Oriented Programming (OOP)** concepts such as **inheritance, interfaces, encapsulation**, and **file I/O**.

This project models a simple pet shop where users can manage pets (add/remove/search), perform buy/sell operations, and store a transaction history using a text file.

---

## Features
- **Pet management**
  - Add new pets to the shop
  - Remove pets
  - Search pets and display details
- **OOP structure**
  - `Pet` as the base class
  - `Cat` and `Dog` as derived classes (inheritance)
  - Interfaces to enforce required operations
- **Buy/Sell operations**
  - Update quantities through purchase/sale actions
  - Basic validation for amounts
- **File I/O**
  - Stores and reads a transaction log using `History.txt`

---

## Project Structure
```txt
final project/
  Start.java
  classes/
    Pet.java
    Cat.java
    Dog.java
    PetShop.java
  interfaces/
    PetOperations.java
    PetShopOperations.java
  fileio/
    FileReadWriteDemo.java
    History.txt
```

---

## Key Components
- **`Start.java`**
  - Entry point (main menu / user interaction)
- **`classes/Pet.java`**
  - Core data model for a pet (common attributes + operations)
- **`classes/Cat.java`, `classes/Dog.java`**
  - Specialized pet types extending `Pet`
- **`classes/PetShop.java`**
  - Manages a collection of pets and supports shop operations
- **`interfaces/PetOperations.java`**
  - Contract for pet-level operations (buy/sell style behaviors)
- **`interfaces/PetShopOperations.java`**
  - Contract for shop-level operations (insert/remove/show)
- **`fileio/FileReadWriteDemo.java`**
  - Writes/reads history entries from `fileio/History.txt`

---

## OOP Concepts Demonstrated
- **Encapsulation:** data stored in classes with getters/setters
- **Inheritance:** `Cat` and `Dog` reuse and extend `Pet`
- **Polymorphism:** operations work through parent type `Pet`
- **Interfaces:** ensures consistent method signatures for pets and the shop
- **Separation of concerns:** classes vs. interfaces vs. file I/O utilities

---

## How to Run (Mac / Terminal)
From the project root folder (where `Start.java` exists):

### Compile
```bash
javac Start.java classes/*.java interfaces/*.java fileio/*.java
```

### Run
```bash
java Start
```

> Note: `History.txt` is expected at `fileio/History.txt` for logging.

---

## Author
**Mithila Farzana**  
GitHub: https://github.com/MithilaFarzana99  
LinkedIn: https://www.linkedin.com/in/mithilafarzana0111/
