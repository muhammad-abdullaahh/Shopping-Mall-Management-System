# Shopping Mall Management System

A simple Java console application that demonstrates core object‑oriented programming concepts—inheritance, polymorphism, composition, and reflexive associations—by modeling a shopping mall with shops, a food court, and utility bill management.

---

## Overview

This project models a real-world shopping mall with:

- A central mall container
- Shops that can contain nested sub‑shops
- A food court with multiple stalls
- Utility bills for electricity and water, processed polymorphically

It’s designed for learning and demonstration, not a production system.

---

## Features

### 1) Shopping mall management
- Create and manage a mall with a name and address  
- Dynamically add or remove shops  
- List all shops  
- Integrated food court with bill handling

### 2) Shop management with reflexive association
- Shops have unique IDs, names, and categories  
- A shop can contain sub‑shops, forming a nested hierarchy  
- Example hierarchy:
  - Department Store → Electronics Section → Phone Accessories

### 3) Food court system
- Track number of stalls and seating capacity  
- Manage multiple utility bills  
- Batch bill payment

### 4) Utility bill management
- `UtilityBill` is an abstract base class  
- `ElectricityBill` and `WaterBill` extend it  
- Bills track payment status and due dates  
- Each bill type calculates its own amount

---

## OOP concepts demonstrated

- **Inheritance**: `ElectricityBill` and `WaterBill` extend `UtilityBill`  
- **Polymorphism**: uniform processing of bills via `payAllBills()`  
- **Encapsulation**: private fields with getters/setters  
- **Abstraction**: abstract `calculateAmount()` in `UtilityBill`  
- **Composition**: `ShoppingMall` contains a `FoodCourt`  
- **Aggregation**: `FoodCourt` holds a list of `UtilityBill`  
- **Reflexive association**: `Shop` contains a list of `Shop` sub‑shops

---

## Getting started

### Prerequisites
- Java JDK 8 or higher  
- Any Java IDE or command line tools

### Install & run
1. Clone the repository  
   ```bash
   git clone https://github.com/yourusername/shopping-mall-management.git
   cd shopping-mall-management

   === SHOPPING MALL MANAGEMENT SYSTEM ===

--- Adding Shops ---
Added shop: Shop [ID: 101, Name: Apple Store, Category: Electronics]
Added shop: Shop [ID: 102, Name: Nike, Category: Sportswear]
Added shop: Shop [ID: 103, Name: Starbucks, Category: Coffee Shop]

--- Creating Shop with Sub-shops ---
Added shop: Shop [ID: 201, Name: Mega Department Store, Category: Department Store, Sub-shops: 3]

=== Grand City Mall ===
Address: 123 Main Street, Downtown
Food Court: FoodCourt [Stalls: 15, Seating: 200, Bills: 4]

Shops (4 total):
  Shop [ID: 101, Name: Apple Store, Category: Electronics]
  Shop [ID: 102, Name: Nike, Category: Sportswear]
  Shop [ID: 103, Name: Starbucks, Category: Coffee Shop]
  Shop [ID: 201, Name: Mega Department Store, Category: Department Store, Sub-shops: 3]
    Shop [ID: 2011, Name: Electronics Section, Category: Electronics, Sub-shops: 1]
      Shop [ID: 20111, Name: Phone Accessories, Category: Electronics]
    Shop [ID: 2012, Name: Clothing Section, Category: Fashion]
    Shop [ID: 2013, Name: Home Goods Section, Category: Home & Living]

shopping-mall-management/
│
├── ShoppingMall.java        # Main mall class
├── FoodCourt.java           # Food court management
├── Shop.java                # Shop with reflexive association
├── UtilityBill.java         # Abstract bill class
├── ElectricityBill.java     # Electricity bill implementation
├── WaterBill.java           # Water bill implementation
└── Main.java                # Application entry point
    
