# Warehouse Tool Tracking System

**Project:** Lab 16 – Final Programming Project
**Version:** December 14, 2025
**Author:** Ryan Reeder
**Language:** Java

## About the Project

**WarehouseApp** is a console-based warehouse tool-tracking system written in Java. The program allows users to maintain an inventory of warehouse tools, search for tools by asset ID, view filtered inventory lists, and track whether tools are currently available or checked out in the field.

The project demonstrates several object-oriented programming concepts, including **inheritance**, **polymorphism**, **ArrayLists**, and **custom exceptions**.

Each tool stored in the warehouse can contain the following information:

* Tool name
* Asset ID
* Brand
* Model
* Serial number
* Dollar value
* Category
* Subcategory (optional)
* Department
* Storage location
* Checked-out/available status

Power tools can also contain additional information specific to powered equipment.

---

## Features

WarehouseApp provides a console-based user interface for managing the warehouse inventory.

### Add Tools

The user can create a new `Tool` or `PowerTool` and add it to the warehouse inventory.

### Search by Asset ID

Tools can be located using their unique asset ID.

### Check Out Tools

Available tools can be marked as checked out when they are taken into the field.

### Check In Tools

Checked-out tools can be returned to the warehouse and marked as available.

### View Inventory

The program can display:

* All tools
* Available tools
* Checked-out tools

### Error Handling

The program uses custom Java exceptions to handle situations such as:

* Searching for an asset ID that does not exist
* Attempting to check out an already checked-out tool
* Attempting to check in a tool that is not currently checked out

Instead of allowing these errors to crash the program, `WarehouseApp` catches the exceptions and displays an appropriate error message to the user.

---

## Program Structure

The project is divided into multiple Java classes, with each class having a specific responsibility.

### `Tool.java`

`Tool` is the base class representing a general warehouse tool.

It stores shared information such as:

* Asset ID
* Tool name
* Brand
* Model
* Serial number
* Description
* Dollar value
* Location
* Category
* Subcategory
* Department
* Checked-out status

---

### `PowerTool.java`

`PowerTool` is a specialized tool class that **inherits from `Tool`**.

In addition to the information provided by `Tool`, it stores power-specific information such as:

* Voltage
* Whether the tool is cordless

This class demonstrates inheritance by extending the functionality of the base `Tool` class.

---

### `Warehouse.java`

`Warehouse` acts as the inventory manager for the program.

The main inventory is stored using:

```java
ArrayList<Tool> inventory
```

Because the ArrayList uses the `Tool` type, it can contain both `Tool` and `PowerTool` objects.

The `Warehouse` class is responsible for enforcing inventory rules and provides methods for:

* Adding tools
* Finding tools by asset ID
* Checking out tools
* Checking in tools
* Listing all tools
* Listing available tools
* Listing checked-out tools

---

### `WarehouseApp.java`

`WarehouseApp` is the main user interface and driver for the program.

It is responsible for:

* Displaying the console menus
* Reading user input using `Scanner`
* Creating `Tool` and `PowerTool` objects
* Calling methods from the `Warehouse` class
* Handling errors using custom exceptions
* Displaying inventory information to the user

The application runs through a menu loop that allows the user to continue performing warehouse operations until they choose to exit.

---

## Main Warehouse Methods

The warehouse inventory system includes the following primary methods:

| Method                  | Purpose                                         |
| ----------------------- | ----------------------------------------------- |
| `addTool()`             | Adds a tool to the inventory                    |
| `findToolByAsset()`     | Searches for a specific tool using its asset ID |
| `checkOutTool()`        | Changes a tool's checked-out status to `true`   |
| `checkInTool()`         | Changes a tool's checked-out status to `false`  |
| `listAllTools()`        | Displays every tool in the inventory            |
| `listAvailableTools()`  | Displays tools where `checkedOut == false`      |
| `listCheckedOutTools()` | Displays tools where `checkedOut == true`       |

---

## Custom Exceptions

The project uses a hierarchy of custom checked exceptions to report invalid requests or inventory states.

### `ToolException.java`

The base exception class for tool-related errors.

### `ToolNotFoundException.java`

Thrown when the requested asset ID does not exist in the warehouse inventory.

### `ToolAlreadyCheckedOutException.java`

Thrown when the user attempts to check out a tool that is already checked out.

### `ToolNotCheckedOutException.java`

Thrown when the user attempts to check in a tool that is not currently checked out.

The exceptions are thrown from methods in `Warehouse`, including:

```java
findToolByAsset()
checkOutTool()
checkInTool()
```

They are handled by `WarehouseApp` using a `catch` block:

```java
catch (ToolException e) {
    // Display an appropriate error message
}
```

This allows the program to report errors to the user without terminating unexpectedly.

---

# Object-Oriented Programming Concepts

This project demonstrates several important Java and object-oriented programming concepts.

## Inheritance

Inheritance is implemented primarily through the relationship between `Tool` and `PowerTool`.

```text
Tool
└── PowerTool
```

`PowerTool` is a child class of `Tool` and inherits the fields and behaviors provided by the base `Tool` class while adding additional information specific to powered tools.

Inheritance is also used by the custom exception hierarchy:

```text
ToolException
├── ToolNotFoundException
├── ToolAlreadyCheckedOutException
└── ToolNotCheckedOutException
```

Each specialized exception inherits from the base `ToolException` class.

---

## Polymorphism

Polymorphism is demonstrated by the warehouse inventory:

```java
ArrayList<Tool> inventory
```

Both `Tool` and `PowerTool` objects can be stored in the same `ArrayList<Tool>`.

For example:

```java
Tool handTool = new Tool(...);
Tool powerTool = new PowerTool(...);
```

Even though the second object is a `PowerTool`, it can be referenced and stored as a `Tool`.

This allows the warehouse system to treat different types of tools uniformly while still supporting specialized child classes.

---

## Exception Handling

The project defines its own custom exceptions:

```text
ToolException
ToolNotFoundException
ToolAlreadyCheckedOutException
ToolNotCheckedOutException
```

These exceptions are thrown by `Warehouse` when an invalid operation occurs.

`WarehouseApp` catches the exceptions and displays user-friendly error messages instead of allowing the application to crash.

This separates inventory validation and error detection from the user interface's error handling.

---

## Project File Structure

```text
WarehouseApp/
│
├── WarehouseApp.java
├── Warehouse.java
├── Tool.java
├── PowerTool.java
│
├── ToolException.java
├── ToolNotFoundException.java
├── ToolAlreadyCheckedOutException.java
├── ToolNotCheckedOutException.java
│
├── README.md
└── .gitignore
```

---

## Running the Project

### Requirements

* Java Development Kit (JDK)
* A Java IDE or command-line environment

The project can be opened in a Java-compatible IDE such as BlueJ, IntelliJ IDEA, Eclipse, or Visual Studio Code with Java support.

### Compile

From the project's source directory:

```bash
javac *.java
```

### Run

After compiling the project:

```bash
java WarehouseApp
```

The WarehouseApp console menu will then appear and allow the user to manage the tool inventory.

---

## Project Concepts Demonstrated

This project demonstrates the use of:

* Java classes and objects
* Object-oriented programming
* Inheritance
* Polymorphism
* Custom exceptions
* Exception handling with `try` and `catch`
* `ArrayList`
* User input with `Scanner`
* Boolean state management
* Console-based user interfaces
* Class hierarchies
* Inventory management logic

---

## Author

**Ryan Reeder**

Created as the **Lab 16 Final Programming Project**.
