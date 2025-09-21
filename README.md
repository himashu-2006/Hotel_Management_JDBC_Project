\# Hotel Management System



A \*\*Java-based Hotel Management System\*\* that allows management of hotel operations including customer registration, room allocation, employee management, and check-in/check-out operations. The system uses \*\*MySQL\*\* as the backend database and Swing for the UI.



---



\## 📂 Project Structure

Hotel\_Management\_System/

│

├── src/

│   └── hotel.management.system/

│       ├── AddCustomer.java

│       ├── AddDriver.java

│       ├── AddEmployee.java

│       ├── AddRooms.java

│       ├── Checkout.java

│       ├── Conn.java

│       ├── CustomerInfo.java

│       ├── Dashboard.java

│       ├── Department.java

│       ├── EmployeeInfo.java

│       ├── HotelManagementSystem.java

│       ├── Login.java

│       ├── ManagerInfo.java

│       ├── Pickup.java

│       ├── Reception.java

│       ├── RegisterUser.java

│       ├── Room.java

│       ├── SearchRoom.java

│       ├── UpdateCheck.java

│       └── UpdateRoom.java

│

├── icons/                # Images used in the UI

├── lib/                  # External libraries

│   ├── mysql-connector-j-9.4.0.jar

│   └── rs2xml.jar

├── db.properties         # Database configuration

├── Hotel\_Management.sql  # Database setup script

└── README.md             # Project documentation



---



\## 🚀 Features



\- User Login \& Registration  

\- Customer, Room, Employee \& Driver Management  

\- Check-in \& Check-out functionality  

\- Search \& Update Room/Customer Info  

\- Dashboard Overview  



---



\## 💻 Requirements



\- Java JDK 8+  

\- MySQL Database  

\- IDE: Eclipse / IntelliJ / NetBeans  

\- Libraries: `mysql-connector-j-9.4.0.jar`, `rs2xml.jar`  



---



\## ⚙️ Setup \& Run



1\. \*\*Database:\*\*  

&nbsp;  - Run `Hotel\_Management.sql` in MySQL  

&nbsp;  - Update `db.properties` with your credentials  



```properties

db.url=jdbc:mysql://localhost:3306/hotel\_db

db.user=root

db.password=your\_password


Compile Java Files:Run ->

cd C:\\Users\\chauh\\eclipse-workspace\\Hotel\_Management\_System

javac -cp ".;lib/\*" -d bin src\\hotel\\management\\system\\\*.java


Run Application:

java -cp ".;bin;lib/\*" hotel.management.system.HotelManagementSystem


Author: \*\*Himanshu Shakya\*\*  

College: \*\*Girija Devi Deggree Collage ,Farrukhabad\*\*  

Date: \*\*21/09/2025\*\*



