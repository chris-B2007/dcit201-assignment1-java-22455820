# DCIT 201 Assignment 1 - Java

**Name:** Bondam Christopher Kweku  
**Student ID:** 22455820  
**Repository:** https://github.com/[your-username]/dcit201-assignment1-java-22455820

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

## Questions 2, 3, 4

[To be completed]

### AI Tool Usage

I used Claude AI to:
- Explain OOP concepts (encapsulation, inheritance, polymorphism, abstraction)
- Help debug compile errors and understand error messages
- Review the logic of methods like `withdraw()` and `transfer()`
- Explain how regex patterns work for validation

I wrote all the code myself and can explain every line.
