# Complaint Booking Management System (CBMS)

A simple, clean Java Swing + SQLite desktop application structured using layered Object-Oriented Programming (Model, Repository, Service, Controller, View).

## Project Structure

```
ComplaintBookingManagement/
├── pom.xml
├── cbms.db
├── README.md
└── src/
    ├── main/
    │   ├── java/
    │   │   ├── database/     (DatabaseConnection.java, DatabaseInitializer.java, DatabaseTest.java)
    │   │   ├── model/        (User.java, Department.java, Staff.java, Complaint.java, Assignment.java, Feedback.java)
    │   │   ├── repository/   (SQLite JDBC CRUD classes)
    │   │   ├── service/      (Business logic classes)
    │   │   ├── controller/   (Controller classes)
    │   │   └── view/         (MainDashboard.java + 6 Swing GUI windows)
    │   └── resources/
    │       └── database/
    │           └── cbms_database.sql
    └── test/
        └── java/             (UserTest.java, ComplaintTest.java, ControllerTest.java)
```

## How to Open and Run in IntelliJ IDEA

1. Extract `ComplaintBookingManagement.zip`.
2. Open IntelliJ IDEA and click **File -> Open** (do not click New Project).
3. Select the extracted `ComplaintBookingManagement` folder (or its `pom.xml` file) and choose **Open as Project**.
4. Wait a few seconds for Maven to download `sqlite-jdbc`.
5. Make sure a JDK (JDK 17 or newer, such as Oracle OpenJDK 26) is selected in **File -> Project Structure -> Project**.
6. Click the green **Run** button next to **MainDashboard** at the top right (or open `src/main/java/view/MainDashboard.java` and click the green Run arrow next to `main`).

## Where to Edit `.java` Source Files

All editable source files are plain `.java` files inside `src/main/java/`.
Note: IntelliJ IDEA displays a blue **C** icon next to `.java` files inside a Java source root by default—double-clicking any file opens the editable Java source code.

## Building a Standalone Runnable JAR

Run the following command inside `ComplaintBookingManagement/`:

```bat
mvn clean package
java --enable-native-access=ALL-UNNAMED -jar target\ComplaintBookingManagement-1.0-SNAPSHOT.jar
```
