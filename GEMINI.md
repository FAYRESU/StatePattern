# Project: State Pattern Gumball Machine

## Project Overview

This project is a Java implementation of the **State design pattern**. It simulates a gumball machine that changes its behavior based on its internal state. The different states (e.g., `NoQuarterState`, `HasQuarterState`, `SoldState`, `SoldOutState`) are encapsulated in separate classes, making the `GumballMachine` class easier to manage and extend.

The core of the project lies in the `State` interface and its concrete implementations, which dictate the machine's actions for operations like inserting a quarter, ejecting a quarter, or turning the crank.

## Building and Running

This is a standard Java project and does not use any external build tools like Maven or Gradle.

### Building the Project

To compile the Java source files, you can use the `javac` compiler. From the root of the project directory, run the following command:

```bash
javac -d bin src/*.java
```

This command compiles all `.java` files in the `src` directory and places the compiled `.class` files in the `bin` directory.

### Running the Project

The `GumballMachineTest` class contains a `main` method to demonstrate the functionality of the gumball machine. To run it, use the `java` command and specify the classpath to be the `bin` directory:

```bash
java -cp bin GumballMachineTest
```

## Development Conventions

*   **State Pattern:** The code strictly follows the State design pattern. Each state is represented by a class that implements the `State` interface.
*   **Clear Naming:** Class and method names are descriptive and follow standard Java conventions.
*   **Testing:** A simple test driver (`GumballMachineTest`) is provided to demonstrate the machine's functionality. For a more robust project, this could be expanded with a testing framework like JUnit.
