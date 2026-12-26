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

