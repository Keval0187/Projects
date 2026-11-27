# 🏆 College Sports Tournament Hub

A Java-based **College Sports Tournament Management System** developed using Core Java, Object-Oriented Programming (OOP), JDBC, MySQL, and Data Structures.

The application provides a console-based platform to manage college sports activities, including users, sports, teams, players, tournaments, venues, registrations, matches, scores, and leaderboards.

---

## 📌 Project Overview

The College Sports Tournament Hub is designed to simplify the management of inter-college and intra-college sports tournaments.

It allows administrators and organizers to maintain tournament-related records, manage participating teams and players, schedule matches, record scores, and generate team standings.

The project follows a modular architecture with separate Entity classes and Operations classes for better code organization and maintainability.

## ✨ Key Features

### 1. 👤 User Management
- Add new users.
- View all registered users.
- Search users by ID, name, email, and phone.
- Update user information.
- Delete user records.
- Validate names, email addresses, and mobile numbers.
- Check duplicate email and phone numbers.
- Password validation and strength calculation.
- Role management (Admin and Organizer).

### 2. 🏅 Sport Management
- Add new sports.
- View all available sports.
- Search sports by ID or name.
- Update sport information.
- Delete sports.
- Configure players per team.
- Define minimum and maximum team limits.
- Select tournament formats.

### 3. 🏟️ Venue Management
- Add new venues.
- View venue records.
- Search venues.
- View venue profiles.
- Update venue details.
- Delete venue records.
- Manage venue capacity and status.

### 4. 👥 Team Management
- Register new teams.
- View all teams.
- Search teams by ID, name, coach, or sport.
- View complete team profiles.
- Update team details.
- Delete teams.
- Maintain captain and coach information.
- Associate teams with sports and departments.

### 5. 🧑‍🤝‍🧑 Player Management
- Register players.
- View all players.
- Search players by ID and other fields.
- View player profiles.
- Update player information.
- Delete player records.
- Validate player age, gender, jersey number, contact, and email.
- Prevent duplicate contact numbers and email addresses.

### 6. 🏆 Tournament Management
- Create new tournaments.
- View all tournaments.
- Search tournaments.
- View tournament profiles.
- Update tournament information.
- Delete tournaments.
- Associate tournaments with sports and venues.
- Manage tournament dates, formats, and status.

### 7. 📝 Tournament Registration
- Register teams for tournaments.
- View registration records.
- Search registrations.
- Update registration details.
- Delete registrations.
- Validate tournament and team IDs.
- Prevent duplicate team registrations in the same tournament.

### 8. 📅 Match Management
- Schedule new matches.
- View all matches.
- Search matches.
- View match profiles.
- Update match information.
- Delete match records.
- Assign tournaments, venues, and participating teams.
- Manage match dates, times, status, type, and rounds.
- Prevent a team from playing against itself.

### 9. 📊 Score Management
- Add match scores.
- View all scores.
- Search scores.
- View score profiles.
- Update score records.
- Delete score records.
- Validate score values.
- Maintain sport-related scoring fields such as runs, wickets, overs, goals, sets, and raid points.

### 10. 🥇 Leaderboard Management
- Generate tournament leaderboards.
- View team standings.
- Search individual team standings.
- Track matches played, won, lost, and drawn.
- Maintain tournament points and rankings.
- Reset leaderboard records.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application development |
| Core Java | Programming logic |
| OOP | Object-oriented architecture |
| JDBC | Java-MySQL connectivity |
| MySQL | Relational database |
| MySQL Connector/J | JDBC driver |
| IntelliJ IDEA | Development environment |
| phpMyAdmin | Database administration |

## 🧠 Object-Oriented Programming Concepts

The project uses important OOP concepts:

- **Encapsulation:** Private attributes with getters and setters.
- **Abstraction:** Separating entity details from database operations.
- **Classes and Objects:** Representing users, sports, teams, players, and tournaments.
- **Constructors:** Initializing entity objects.
- **Method Overloading/Overriding:** Where applicable in implementation.
- **Exception Handling:** Managing database and input-related errors.

## 📚 Data Structures Implementation

The project includes a dedicated `DataStructure.java` class implementing the following Java collections:

| Data Structure | Implementation |
|---|---|
| ArrayList | Users, Sports, Players |
| LinkedList | Teams |
| Queue | Tournaments |
| Stack | Match History |
| PriorityQueue | Leaderboard |
| HashMap | Venues |

These collections demonstrate the practical application of data structures in managing sports tournament information.

## 📁 Project Structure

```text
College-Sports-Tournament-Hub/
│
├── src/
│   │
│   ├── main/
│   │   └── Main.java
│   │
│   ├── database/
│   │   └── DBConnection.java
│   │
│   ├── entity/
│   │   ├── User.java
│   │   ├── Sport.java
│   │   ├── Player.java
│   │   ├── Team.java
│   │   ├── Tournament.java
│   │   ├── Venue.java
│   │   ├── Match.java
│   │   ├── Score.java
│   │   ├── MatchScore.java
│   │   ├── Registration.java
│   │   └── Leaderboard.java
│   │
│   ├── operations/
│   │   ├── UserOperations.java
│   │   ├── SportOperations.java
│   │   ├── PlayerOperations.java
│   │   ├── TeamOperations.java
│   │   ├── TournamentOperations.java
│   │   ├── VenueOperations.java
│   │   ├── MatchOperations.java
│   │   ├── ScoreOperations.java
│   │   ├── MatchScoreOperations.java
│   │   ├── RegistrationOperations.java
│   │   └── LeaderboardOperations.java
│   │
│   └── datastructure/
│       └── DataStructure.java
│
├── lib/
│   └── mysql-connector-java-8.0.18.jar
│
└── README.md
```

## ⚙️ Installation and Setup

### Prerequisites

Before running the project, install:

1. Java JDK 21
2. IntelliJ IDEA
3. MySQL Server
4. phpMyAdmin (optional)
5. MySQL Connector/J 8.0.18

### Step 1: Clone the Repository

```bash
git clone https://github.com/Keval0187/College-Sports-Tournament-Hub.git
```

### Step 2: Create the Database

Open MySQL or phpMyAdmin and execute:

```sql
CREATE DATABASE collegesportstournamenthub;
```

Create the required database tables according to the entity classes and their relationships.

### Step 3: Configure Database Connection

Open:

`src/database/DBConnection.java`

Configure the following connection details:

```java
private static final String URL =
    "jdbc:mysql://localhost:3306/collegesportstournamenthub";

private static final String USERNAME = "root";

private static final String PASSWORD = "";
```

Change the username and password according to your local MySQL configuration.

### Step 4: Add MySQL Connector

Add `mysql-connector-java-8.0.18.jar` to the project libraries in IntelliJ IDEA.

### Step 5: Run the Application

Open `Main.java` and execute its `main()` method.

---

## 🖥️ Main Menu

The application provides the following console-based menu:

```text
====================================================
        COLLEGE SPORTS TOURNAMENT HUB
====================================================
1. User Management
2. Sport Management
3. Venue Management
4. Team Management
5. Player Management
6. Tournament Management
7. Tournament Registrations
8. Match Management
9. Score Management
10. Leaderboard
0. Exit
====================================================
Enter Choice:
```

## 🔐 Database Connectivity

The project uses JDBC to establish a connection between Java and MySQL.

The `DBConnection.java` class manages:
- MySQL JDBC driver loading.
- Database connection establishment.
- Connection status checking.
- Connection closing.
- SQL exception handling.

Database operations use SQL queries through JDBC.

## 🎯 Project Objectives

- Understand practical implementation of Java OOP concepts.
- Develop a database-driven management application.
- Implement CRUD operations using JDBC.
- Apply different Java Data Structures.
- Understand relational database management.
- Develop modular and maintainable Java applications.
- Gain practical experience in software development.

## 🚀 Future Enhancements

Potential improvements for future versions:

- Automated Round Robin and Knockout fixture generation.
- Advanced sport-specific score calculations.
- Cricket Net Run Rate calculations.
- Football Goal Difference calculations.
- Detailed tournament analytics and reports.
- Improved leaderboard tie-breaking.
- Role-based access control.
- Enhanced validation and security.

## 📌 Project Information

| Detail | Information |
|---|---|
| Project Name | College Sports Tournament Hub |
| Project Type | Academic Project |
| Semester | 2 |
| Language | Java |
| Database | MySQL |
| Connectivity | JDBC |
| Interface | Console-Based |
| Architecture | Modular OOP |

## 👨‍💻 Development

This project demonstrates the integration of Java programming, Object-Oriented Programming, Data Structures, JDBC, and MySQL in a college sports tournament management application.

---

⭐ If you find this project interesting, feel free to explore the source code!

**Built with Java ☕ and MySQL 🐬**
