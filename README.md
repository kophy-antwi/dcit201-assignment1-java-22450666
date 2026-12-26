# DCIT 201 Assignment 1

### Full Name: Antwi Silas



### Student ID: 22450666

Repository: https://github.com/kophy-antwi/dcit201-assignment1-java-22450666

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Deposit 10000 (expect true): true
Deposit -50 (expect false): false
Withdraw with wrong PIN (expect false): false
Withdraw 200 (expect true): true
Transfer 500 to Kofi (expect true): true
Transfer to null (expect false): false
Transfer to same wallet (expect false): false
Withdraw 1000 from 500 (expect false): false
Withdraw 4500 over daily limit (expect false): false
Change PIN (expect true): true
Withdraw with old PIN (expect false): false
Change PIN to 12ab (expect false): false
Invalid phone caught: Phone number must be 10 digits starting with 0
Invalid PIN caught: PIN must be exactly 4 digits
Ama's transactions (expect 3): 3
Kofi's transactions (expect 1): 1
Owner name: Ama Mensah
Phone number: 0241234567
Balance: 9300.0
Masked phone: 024****567
Ama Mensah (024****567): GHS 9300.00
Kofi Boateng (055****543): GHS 500.00
```

### Why there is no setBalance() or getPin(), and the risk of a public balance
There is no setBalance() because the balance should only change through deposit(), withdraw() and transfer(), which check that each transaction is valid. There is no getPin() because the PIN is a secret used to prove who the owner is. The class only needs to check the PIN that is typed in, so outside code never needs to read the stored one.

If balance were public, any code could change it directly, for example wallet.balance = -500;. This would skip the amount check, the PIN check and the daily limit, so money could be created or taken without permission. withdrawnToday and transactionCount would not be updated either, so the wallet's records would no longer match its balance.


## Question 2: Inheritance

### How to run
```
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```
Reg: GR-1234-24 | Capacity: 15 | Route: Adum - Tech
Fare for 20 km: GHS 21.00

Reg: AS-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: GT-9012-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 80.00

Reg: AS-3456-25 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 135.00

Reg: AS-1111-24 | Capacity: 4 | A/C: No
Fare for 20 km: GHS 40.00
Registration: GT-9012-22
Capacity: 45
Company: STC

```

### Class hierarchy
```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### Overriding getRegistrationNumber() in Taxi
```
java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```
getRegistrationNumber() is declared final in Vehicle, so no subclass can override it. Taxi still inherits the method and can call it, but it can't replace it. This stops a subclass from reporting a different registration number from the one the vehicle was created with. The error appears at compile time, so the program can't be built until the method is removed.


## Question 3: Polymorphism

### How to run
```
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```
S001 | Kwame Mensah | Salaried | GHS 3000.00
H002 | Ama Boateng | Hourly | GHS 3800.00
C003 | Kofi Asante | Commission | GHS 2500.00
I004 | Esi Owusu | Intern | GHS 1200.00
H005 | Yaw Darko | Hourly | GHS 2400.00
Total payroll: GHS 12900.00
Bonus at 10%: GHS 250.00
Bonus at 15%: GHS 375.00
Kwame Mensah is on a fixed amount
Ama Boateng worked 180.0 hours
Kofi Asante sold GHS 10000.00
Esi Owusu is on a fixed amount
Yaw Darko worked 120.0 hours
Name: Kofi Asante
Staff ID: C003

```

### Compile-time polymorphism
I used this in `Payroll`, where there are two methods called
`calculateBonus`. One takes only an employee and gives 10%. The other
also takes a percentage. Java can tell which one I mean from what I pass
in, and it decides this when the code is compiled.

### Run-time polymorphism
This comes from overriding. `HourlyEmployee` and `CommissionEmployee`
have their own `calculatePay()` and `getRole()`, and `Intern` has its own
`getRole()`. Which version runs is only decided while the program is
running.

### Why each employee prints the correct role
Even though the array is `Employee[]`, the objects inside it don't turn
into plain employees. An intern is still an `Intern`. So when `toString()`
calls `getRole()`, Java checks what the object really is and runs that
class's method. That's why the intern prints "Intern" and not "Salaried".