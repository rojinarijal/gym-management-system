# 🏋️ Gym Management System

A Java Swing-based desktop application to manage gym memberships, including Regular and Premium members.

## 📋 Features

- Add Regular and Premium gym members
- Activate / Deactivate memberships
- Mark attendance and earn loyalty points
- Upgrade membership plans (Basic → Standard → Deluxe)
- Calculate discounts for Premium members based on attendance
- Process payments for Premium members
- Save and load member data from file
- Revert (remove) members with reason tracking

## 🏗️ Project Structure

```
GYM_GUI/
├── GymMember.java       # Abstract base class for all members
├── RegularMember.java   # Regular member with plan upgrade support
├── PremiumMember.java   # Premium member with discount & payment support
└── GymGUI.java          # Main Swing GUI application
```

## 💻 How to Run

### Prerequisites
- Java JDK 8 or higher

### Compile
```bash
javac GymMember.java RegularMember.java PremiumMember.java GymGUI.java
```

### Run
```bash
java GymGUI
```

## 👤 Member Types

### Regular Member
- Plans: Basic (Rs. 6,500), Standard (Rs. 8,500), Deluxe (Rs. 12,000)
- Can upgrade plan
- Tracks referral source

### Premium Member
- Premium charge: Rs. 50,000
- Assigned personal trainer
- Attendance-based discounts:
  - > 20 visits → 10% discount
  - > 10 visits → 5% discount
- Supports partial payments

## 📊 Class Hierarchy

```
GymMember (abstract)
├── RegularMember
└── PremiumMember
```

## 🧑‍💻 Author

Rojina Rijal
