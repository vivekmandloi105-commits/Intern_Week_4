
Project Report: Mini Library Management System (Logic & Architecture)


1. Introduction:-

This project is a console-based Mini Library Management System developed in Java. It integrates the core concepts of the Java Collections Framework, Object-Oriented Programming (OOP), and File Handling to manage book records efficiently and ensure data persists permanently even after the program closes.


2. Integration of Previous Concepts

The logic of the final Mini Library Management System builds directly upon the core Java concepts practiced in the earlier tasks. An ArrayList is used as the primary in-memory collection to dynamically store multiple Book objects and iterate through them when displaying the complete library catalog. Similarly, the key-value mapping logic of a HashMap is applied to associate unique identification numbers (such as Book IDs and student roll numbers) with their corresponding records, allowing quick lookups during book issue and return operations. Finally, Collections sorting principles are utilized to organize the stored records in a structured order—such as arranging books sequentially by their ID or alphabetically by title—before displaying them to the user.


3. Core Project Logic & Workflow:-

The application is structured into three modular components following OOP best practices:
1. Data Modeling & Encapsulation (Book Class):
	• Book attributes (id, title, author, and isIssued) are kept private to ensure data security and accessed through public getters and setters.
	• Helper methods (toFileString() and fromFileString()) convert Book objects into comma-separated text lines for storage and parse them back into objects when loading.
2. Business Logic (Library Class):
	• Add Book: Takes book details from the user, creates a new Book object, adds it to the ArrayList, and updates the storage file.
	• Issue & Return Book: Searches for the entered Book ID. If the book is available, it toggles the isIssued status (true for issued, false for returned) and saves the updated state.
	• Display Catalog: Loops through the ArrayList and prints the formatted details and availability status of every book.
3. Data Persistence (File Handling):
	• Auto-Load on Startup (loadFromFile): When the program starts, BufferedReader reads existing records from library.txt and loads them back into memory.
	• Auto-Save on Update (saveToFile): After every add, issue, or return operation, BufferedWriter writes the updated list to library.txt using try-with-resources to prevent data loss or resource leaks.


4. Conclusion:-

This project demonstrates how OOP keeps code clean and modular, Collections simplify dynamic data storage and sorting, and File Handling enables real-world data persistence across multiple sessions.