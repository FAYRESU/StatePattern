# Gumball Machine - State Pattern Example

This project is a simple demonstration of the **State Design Pattern** implemented in Java. It simulates a gumball machine and its various states, such as accepting a quarter, dispensing a gumball, or handling a sold-out situation.

## Project Overview

The primary goal of this project is to showcase how the State pattern can be used to manage an object's behavior when its internal state changes. The behavior of the `GumballMachine` is delegated to different `State` objects, which makes the code cleaner, more organized, and easier to extend compared to using large conditional statements (if/else or switch).

### Key Classes
*   `GumballMachine`: The context class that maintains the current state.
*   `State`: An interface defining the common actions for all states.
*   `NoQuarterState`, `HasQuarterState`, `SoldState`, `SoldOutState`: Concrete state classes that implement the `State` interface and define the specific behavior for each state.

## How to Build and Run

This is a standard Java project with no external dependencies.

### 1. Compile the Code
Open a terminal or command prompt at the root of the project and run the following command to compile the source files into the `bin` directory:
```bash
javac -d bin src/*.java
```

### 2. Run the Test Application
After compilation, run the test application using the following command. This will simulate a user interacting with the gumball machine.
```bash
java -cp bin GumballMachineTest
```

## Design Pattern Used

This project is a classic example of the **State Pattern**. This pattern allows an object to alter its behavior when its internal state changes. The object will appear to change its class. By encapsulating state-specific behavior into separate classes, we avoid polluting the main class with complex conditional logic.
