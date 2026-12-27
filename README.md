# DCIT 201 Assignment 1 - Java

- **Full name:** George Gbagba
- **Student ID:** 22487993
- **Public repository:** https://github.com/gmiltonbrown-bot/dcit201-assignment1-java-22487993

## Question 1: Encapsulation

### How to run
```powershell
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```text
Valid deposit 1000: true
Invalid deposit 0: false
Wrong-PIN withdrawal: false
Successful withdrawal: true
Successful transfer: true
Withdrawal larger than balance: false
Withdrawal breaking daily limit: false
Change PIN: true
Withdraw with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 5400.00
Kojo Brown (055****321): GHS 200.00
```

### In your README
`MoMoWallet` has no `setBalance()` and no `getPin()` because balance and PIN are protected state that must only change through validated methods. Public `balance` would allow external code to set invalid or negative values, bypass withdrawals, transaction limits and transaction counts, and public `getPin()` or a public PIN field would expose sensitive authentication data.

## Question 2: Inheritance

### How to run
```powershell
cd q2-inheritance
javac *.java
java VehicleTest
```

### Output
```text
Reg: GR-1234-24 | Capacity: 15 | Route: Accra - Madina | Fare for 20 km: GHS 21.00
Reg: GT-2001-20 | Capacity: 4 | A/C: Yes | Fare for 20 km: GHS 50.40
Reg: AS-3003-21 | Capacity: 45 | Company: Metro Express | Fare for 20 km: GHS 50.00
Reg: VR-4004-22 | Capacity: 30 | Company: Royal VIP | Wi-Fi: Yes | Fare for 20 km: GHS 82.50
```

### Hierarchy
```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### In your README
Attempting this override:
```java
@Override
public String getRegistrationNumber() {
    return "Taxi-" + super.getRegistrationNumber();
}
```
produces:
```text
Taxi.java:... error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```
It is a compiler error because `getRegistrationNumber()` is declared `final` in `Vehicle`, so subclasses are prohibited from changing that implementation.

## Question 3: Polymorphism

### How to run
```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Output
```text
STF-001 | Ama Mensah | Salaried | GHS 5000.00
STF-002 | Kwame Ofori | Hourly | GHS 5250.00
STF-003 | Esi Addo | Commission | GHS 4500.00
STF-004 | Yaw Boateng | Intern | GHS 1200.00
Total payroll: GHS 15950.00
10% bonus for first employee: GHS 500.00
15% bonus for first employee: GHS 750.00
Ama Mensah is on a fixed amount.
Kwame Ofori worked 170 hours.
Esi Addo sold GHS 40000.00.
Yaw Boateng is on a fixed amount.
```

### In your README
Compile-time polymorphism is shown by method overloading in `Payroll`: `calculateBonus(Employee)` and `calculateBonus(Employee, double)` have the same name but different parameter lists, and the compiler chooses the signature. Run-time polymorphism is shown by virtual method calls through `Employee[]`: calls to `getRole()` and `calculatePay()` dispatch to each object's actual subclass implementation. This lets `Employee.toString()` print the correct role and pay because every subclass overrides `getRole()` or `calculatePay()` where its behaviour differs.

## Question 4: Abstraction

### How to run
```powershell
cd q4-abstraction
javac *.java
java NotificationTest
```

### Output
```text
SMS -> 0241234567: Lecture has been moved to the ... | Cost: GHS 0.10
EMAIL -> student@ug.edu.gh: Grades are ready. | Cost: GHS 0.00
PUSH -> tok_device12345: New exam timetable. | Cost: GHS 0.00
FAILED: Invalid recipient for SMS.
FAILED: Invalid recipient for PUSH.
Total cost: GHS 0.10
SMS scheduled for 2026-12-28 09:00 to 0241234567
Email scheduled for 2026-12-28 09:00 to student@ug.edu.gh
```

### In your README
Attempting this in `main`:
```java
Notification notification = new Notification("0241234567", "Hello");
```
produces:
```text
NotificationTest.java:... error: Notification is abstract; cannot be instantiated
        Notification notification = new Notification("0241234567", "Hello");
                                      ^
```
`Notification` is abstract because it represents a general notification and leaves channel-specific recipient validation, channel names and cost rules to subclasses. `Schedulable` is an interface because scheduling is an optional capability: SMS and email implement it, while push notifications do not.

## AI tool statement

I used GitHub Copilot to assist with generating the Java source files, test programs, README explanations and verification commands. I reviewed the generated code and ran every program locally.
