# Library Fine Calculation System

## 📖 Project Overview
The Library Fine Calculation System is a Java-based application designed to automate the process of calculating and managing fines for overdue library books. It helps librarians maintain accurate records of issued and returned books, track due dates, and compute fines efficiently. The system ensures transparency, accuracy, and convenience in library fine management.

## 🧩 Modules
### Module 1: Core Classes
- **Book** – Represents book details such as title, author, and ID.
- **Library** – Manages collection of books and members.
- **Member** – Stores details of library members.
- **Transaction** – Records book issue and return activities.

### Module 2: Fine Calculation
- **DefaultFineCalculator** – Calculates fines based on overdue days.
- **FileHandler** – Handles data storage and retrieval from files.
- **FineCalculatorException** – Custom exception class for handling fine calculation errors.

### Module 3: Database and Connectivity
- **DatabaseConnector** – Establishes connection between the application and MySQL database.
- **FineServer & FineClient** – Implements client-server communication using sockets or RMI for processing fine requests.

## ⚙️ Technologies Used
- **Programming Language:** Java  
- **Database:** MySQL  
- **IDE:** Eclipse / IntelliJ IDEA  
- **Concepts:** Object-Oriented Programming, Exception Handling, JDBC, File Handling, RMI  

## 🗂️ Database Structure
**Database Name:** librarydb  
**Tables:**
- `books` – Stores book details  
- `members` – Stores member information  
- `transactions` – Tracks issue and return of books  
- `fines` – Records calculated fines for overdue books  

## 🧠 How It Works
1. A member borrows a book — transaction details are recorded.
2. When the book is returned, the system checks if it’s overdue.
3. The fine calculator computes the fine automatically.
4. Librarian can view, update, or clear fines via the admin interface.

## 🖥️ How to Run
1. Clone the repository:
   ```
   git clone https://github.com/yourusername/LibraryFineCalculationSystem.git
   ```
2. Open the project in Eclipse or IntelliJ.
3. Create the MySQL database using the provided SQL file (if available).
4. Run the `FineServer.java` file.
5. Run the `FineClient.java` file to connect and calculate fines.

## 📊 System Architecture
The system follows a client-server architecture:
- **Client (User):** Sends book return details and fine requests.  
- **Server (Admin):** Processes fine calculations using the database.  
- **Database:** Stores book, member, and fine data.

## 👩‍💻 Author
**Name:** Akshitha  
**Project Title:** Library Fine Calculation System  
**Course:** Object-Oriented Programming / Java Project  
