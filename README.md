# DCIT 201 Assignment 1 - Java

**Name:** Bondam Christopher Kweku  
**Student ID:** 22455820  
**Repository:** https://github.com/chris-B2007/dcit201-assignment1-java-22455820

---

## Question 1: Encapsulation (MoMoWallet)

### How to run
```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
===== TESTING MoMoWallet =====

Test 1: Valid deposit
Deposit 1000 to w1: true

Test 2: Invalid deposit (negative)
Deposit -500 to w1: false

Test 3: Withdrawal with wrong PIN
Withdraw 100 with wrong PIN: false

Test 4: Successful withdrawal
Withdraw 100 with correct PIN: true
Balance after: 900.0

Test 5: Transfer between wallets
Transfer 200 from w1 to w2: true
w1 balance: 1200.0
w2 balance: 200.0

Test 6: Withdrawal larger than balance
Withdraw 5000 (balance is 1200.0): false

Test 7: Withdrawal breaking daily limit
Withdraw 4500: false
Withdraw 2000 (over limit): false

Test 8: PIN change
Change PIN from 1234 to 5555: true
Try old PIN: false
Try new PIN: true

Test 9: Transaction count
w1 transactions: 5

===== FINAL WALLETS =====
w1: Ama Mensah (024****567): GHS 1100.00
w2: Kofi Asante (024****789): GHS 200.00

===== INVALID PHONE TEST =====
Caught: Invalid phone number
```

### Why no setBalance() and no getPin()?

**setBalance():** If balance were public or had a setter, any code could change it without checks. Someone could do `wallet.setBalance(-5000)`, creating negative money. The balance is only updated through `deposit()`, `withdraw()`, and `transfer()`, which all check the rules first.

**getPin():** The PIN is secret. If it were readable, an attacker could read it and use it to steal money. By keeping it private with no getter, only the wallet object itself can verify it—nobody can read or copy it from outside.

### What could go wrong if balance were public?
- Negative balances (you owe the bank)
- Bypassing the daily withdrawal limit
- Creating money from nothing
- Stealing from other wallets
- No audit trail of who changed what

---

## Question 2: Inheritance (Transport Fares)

### How to run
```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
===== TESTING VEHICLES =====

Reg: GR-0001-24 | Capacity: 15 | Route: Makola-Tema
Fare for 20.0 km: GHS 18.50

Reg: GR-0002-24 | Capacity: 4 | Air-Conditioned: Yes
Fare for 20.0 km: GHS 42.00

Reg: GR-0003-24 | Capacity: 50 | Company: OSA Transport
Fare for 20.0 km: GHS 33.00

Reg: GR-0004-24 | Capacity: 30 | Company: Gold Coast Express | Wi-Fi: Yes
Fare for 20.0 km: GHS 51.00

===== TESTING POLYMORPHISM =====
All vehicles use the same Vehicle[] array
Each one calculates its own fare correctly
```

### Class Hierarchy
```
Vehicle (base)
  ├── Trotro (adds route, fare = baseFare + 0.80 * km)
  ├── Taxi (capacity always 4, fare +20% if A/C)
  ├── IntercityBus (adds company, uses Vehicle fare)
  └── VipBus (extends IntercityBus, fare × 1.5, adds Wi-Fi)
```

### Why getRegistrationNumber() is final

If Taxi or another subclass could override `getRegistrationNumber()`, they might return something different—like hiding the registration or changing it. Making it `final` ensures every vehicle's registration is accessible the same way. When I tried to override it in Taxi, the compiler refused because the method in Vehicle is `final`.

**Compiler error:**
```
Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "X"; }
                  ^
  overridden method is final
```

It prevents subclasses from breaking the contract that every Vehicle has a fixed registration number.

---

## Question 3: Polymorphism (Staff Payroll)

### How to run
```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```
===== TESTING POLYMORPHISM =====

===== ALL EMPLOYEES =====
E001 | Ama Mensah | Salaried | GHS 2000.00
E002 | Kofi Asante | Hourly | GHS 2850.00
E003 | Akosua Boateng | Commission | GHS 1750.00
E004 | Benjamin Osei | Intern | GHS 1200.00

===== TOTAL PAYROLL =====
Total: GHS 7800.00

===== BONUSES =====
Ama Mensah 10% bonus: GHS 200.00
Ama Mensah 15% bonus: GHS 300.00

===== DESCRIPTIONS =====
Ama Mensah is on a fixed amount
Kofi Asante worked 180.0 hours
Akosua Boateng sold GHS 5000.0
Benjamin Osei is on a fixed amount
```

### Compile-time vs run-time polymorphism

**Compile-time (overloading):** the two `calculateBonus` methods in `Payroll`, `calculateBonus(Employee e)` and `calculateBonus(Employee e, double percent)`. The compiler picks which one to call from the arguments.

**Run-time (overriding):** `calculatePay()` and `getRole()` are overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`. When `totalPayroll()` or `toString()` calls them on an `Employee` reference, Java chooses the version to run from the real object's class while the program is running.

### Why does each employee print the correct role when the array type is Employee[]?

The array type only decides which methods can be called. The version that runs is chosen by dynamic dispatch, which looks at the actual object in memory. `staff[1]` is really an `HourlyEmployee`, so `getRole()` runs the `HourlyEmployee` version and returns "Hourly". `Employee.toString()` calls `getRole()` and `calculatePay()` instead of reading fields, so each subclass shows its own values.

---

## Question 4: Abstraction (Student Notification Service)

### How to run
```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
```
===== TESTING NOTIFICATIONS =====

===== SENDING ALL =====
SMS to 0241234567: Hello from assignment (Cost: GHS 0.05)
Email to user@example.com: This is a test email (Cost: GHS 0.00)
Push to tok_1234567890ab: Push notification (Cost: GHS 0.00)
SMS to 0249876543: This is a very long message th... (Cost: GHS 0.10)
Failed: Invalid recipient
Failed: Invalid recipient
Failed: Invalid recipient

Total cost: GHS 0.15

===== SCHEDULING =====
SMS scheduled for 2026-12-25 10:00
Email scheduled for 2026-12-25 10:00
SMS scheduled for 2026-12-25 10:00
```

### Trying `new Notification(...)`

```
T.java:1: error: Notification is abstract; cannot be instantiated
public class T { public static void main(String[] a){ Notification n = new Notification("0241234567","hi"); } }
                                                                       ^
1 error
```

`Notification` is abstract because it has abstract methods (`getChannel`, `isValidRecipient`, `getCost`) with no body. An object of it would have nothing to run when those are called, so the compiler does not allow it.

### Why is Notification an abstract class and Schedulable an interface?

`Notification` is an abstract class because every channel **is a** notification and they share state and code: the `recipient` and `message` fields and the `send()` method. An abstract class can hold these and leave only the channel-specific parts for subclasses.

`Schedulable` is an interface because scheduling is an **ability** that only some notifications have. `PushNotification` cannot be scheduled. A class can extend only one parent but implement many interfaces, so SMS and Email can add the ability without changing their place in the hierarchy.

---

### AI Tool Usage

I used Claude AI as a helper, not to write my program. I wrote the classes and test programs for all four questions myself. The AI was used to:
- Explain OOP concepts (encapsulation, inheritance, polymorphism, abstraction)
- Explain compile errors and fix them in my Q3 code (typos and syntax errors such as a missing semicolon, a misspelled `double`, and `@override`), and make `describe()` use pattern matching
- Add the missing name/ID header comments and clean up my Q4 test
- Help draft the README answers for Q3 and Q4, which I reviewed
- Review the logic of methods like `withdraw()` and `transfer()`
- Explain how regex patterns work for validation

I have read the final code and can explain every line.
