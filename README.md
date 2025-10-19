# 🎨 Java Design Patterns

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](#license)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen.svg)](#contributing)

A comprehensive collection of **Gang of Four (GoF) Design Patterns** implemented in Java. This repository serves as a learning resource and reference guide for software developers looking to understand and apply design patterns in their projects.

## 📚 Table of Contents

- [About](#about)
- [Design Patterns Overview](#design-patterns-overview)
- [Implemented Patterns](#implemented-patterns)
  - [Behavioral Patterns](#behavioral-patterns)
  - [Structural Patterns](#structural-patterns)
  - [Creational Patterns](#creational-patterns)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [How to Run Examples](#how-to-run-examples)
- [Contributing](#contributing)
- [Resources](#resources)
- [License](#license)

## 🎯 About

Design patterns are reusable solutions to commonly occurring problems in software design. They represent best practices and can speed up the development process by providing tested, proven development paradigms.

This repository contains practical, real-world examples of design patterns implemented in Java, with detailed comments and documentation to help you understand the **intent**, **structure**, and **applicability** of each pattern.

## 📖 Design Patterns Overview

Design patterns are categorized into three main types:

- **Creational Patterns**: Deal with object creation mechanisms
- **Structural Patterns**: Deal with object composition and relationships
- **Behavioral Patterns**: Deal with object collaboration and responsibility distribution

## 🚀 Implemented Patterns

### Behavioral Patterns

Behavioral patterns are concerned with algorithms and the assignment of responsibilities between objects.

#### 1. Chain of Responsibility Pattern
**Location**: `src/chain_of_responsibility/`

The Chain of Responsibility pattern creates a chain of receiver objects for a request. This pattern decouples the sender and receiver of a request based on the type of request.

**Use Case**: Request processing, event handling, logging systems

---

#### 2. Interpreter Pattern
**Location**: `src/interpreter/`

The Interpreter pattern provides a way to evaluate language grammar or expression. It implements a specialized language to rapidly solve a specific set of problems.

**Use Case**: Expression evaluation, query languages, configuration parsers

---

#### 3. Mediator Pattern
**Location**: `src/mediator/`

The Mediator pattern defines an object that encapsulates how a set of objects interact. It promotes loose coupling by keeping objects from referring to each other explicitly.

**Example**: `ChatRoomApplication.java` - Demonstrates a chat room where users communicate through a central mediator.

**Use Case**: Chat applications, GUI components coordination, air traffic control systems

---

#### 4. Memento Pattern
**Location**: `src/memento/`

The Memento pattern provides the ability to restore an object to its previous state (undo via rollback). It captures and externalizes an object's internal state without violating encapsulation.

**Use Case**: Undo/redo functionality, transaction management, game save states

---

#### 5. Strategy Pattern
**Location**: `src/strategy/`

The Strategy pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable. Strategy lets the algorithm vary independently from clients that use it.

**Example**: `Strategy.java` - Demonstrates different payment strategies (Cash, Card) for a shopping cart.

**Use Case**: Payment processing, sorting algorithms, compression strategies

---

#### 6. Visitor Pattern
**Location**: `src/visitor/`

The Visitor pattern lets you define a new operation without changing the classes of the elements on which it operates. It separates an algorithm from the object structure it operates on.

**Example**: `InsuranceCompanyApp.java` - Demonstrates insurance operations on different client types.

**Use Case**: Reporting systems, compiler operations, document structure processing

---

### Structural Patterns

Structural patterns are concerned with how classes and objects are composed to form larger structures.

#### 7. Bridge Pattern
**Location**: `src/bridge_pattern/`

The Bridge pattern decouples an abstraction from its implementation so that the two can vary independently. It uses composition over inheritance.

**Example**: `Bridge.java` - Demonstrates remote controls (abstraction) controlling different devices (implementation).

**Use Case**: Device drivers, GUI frameworks, database drivers

---

#### 8. Composite Pattern
**Location**: `src/composite/` and `src/composite_sir_example/`

The Composite pattern composes objects into tree structures to represent part-whole hierarchies. It lets clients treat individual objects and compositions uniformly.

**Example**: `FileSystemClient.java` - Demonstrates a file system with files and folders.

**Use Case**: File systems, organizational hierarchies, GUI component trees

---

#### 9. Decorator Pattern
**Location**: `src/decorator/`

The Decorator pattern attaches additional responsibilities to an object dynamically. It provides a flexible alternative to subclassing for extending functionality.

**Example**: `Decorator.java` - Demonstrates coffee with various add-ons (milk, sugar, etc.).

**Use Case**: I/O streams, UI component enhancement, middleware chains

---

#### 10. Flyweight Pattern
**Location**: `src/flyweight/`

The Flyweight pattern uses sharing to support large numbers of fine-grained objects efficiently. It minimizes memory usage by sharing common parts of object state.

**Example**: `ForestSimulation.java` - Demonstrates efficient tree rendering by sharing tree properties.

**Use Case**: Text editors (character objects), game development (particle systems), caching

---

### Creational Patterns

Creational patterns are concerned with the way objects are created.

#### 11. Prototype Pattern
**Location**: `src/prototype/`

The Prototype pattern creates new objects by copying an existing object, known as the prototype. It specifies the kinds of objects to create using a prototypical instance.

**Examples**: 
- `PrototypeDemo.java` - Basic prototype pattern demonstration
- `DocumentManagementSystem.java` - Document cloning system

**Use Case**: Object cloning, resource-intensive object creation, configuration management

---

## 📁 Project Structure

```
Design-Patterns-2/
│
├── src/
│   ├── bridge_pattern/
│   │   └── Bridge.java
│   ├── chain_of_responsibility/
│   │   └── Chain_of_responsibility.java
│   ├── composite/
│   │   └── FileSystemClient.java
│   ├── composite_sir_example/
│   │   └── Composite.java
│   ├── decorator/
│   │   └── Decorator.java
│   ├── flyweight/
│   │   └── ForestSimulation.java
│   ├── interpreter/
│   │   ├── ExpressionEvaluator.java
│   │   └── resources/
│   ├── mediator/
│   │   ├── ChatRoomApplication.java
│   │   └── resources/
│   ├── memento/
│   │   ├── MementoPatternDemo.java
│   │   └── resources/
│   ├── prototype/
│   │   ├── DocumentManagementSystem.java
│   │   ├── PrototypeDemo.java
│   │   └── resources/
│   ├── strategy/
│   │   └── Strategy.java
│   └── visitor/
│       ├── InsuranceCompanyApp.java
│       └── resources/
│
├── .gitignore
└── README.md
```

## 🏁 Getting Started

### Prerequisites

- **Java Development Kit (JDK)** 11 or higher
- A Java IDE (IntelliJ IDEA, Eclipse, VS Code, or NetBeans)
- Basic understanding of Object-Oriented Programming (OOP) concepts

### Installation

1. **Clone the repository**:
   ```bash
   git clone https://github.com/isharax9/Design-Patterns-2.git
   ```

2. **Navigate to the project directory**:
   ```bash
   cd Design-Patterns-2
   ```

3. **Open the project in your IDE**:
   - For IntelliJ IDEA: Open the project folder
   - For Eclipse: Import as an existing project
   - For VS Code: Open the folder and ensure Java extensions are installed

## ▶️ How to Run Examples

Each design pattern is self-contained with a `main` method for demonstration purposes.

### Option 1: Using Command Line

1. Navigate to the `src` directory:
   ```bash
   cd src
   ```

2. Compile a specific pattern (example with Strategy pattern):
   ```bash
   javac strategy/Strategy.java
   ```

3. Run the compiled class:
   ```bash
   java strategy.Strategy
   ```

### Option 2: Using an IDE

1. Open the project in your preferred IDE
2. Navigate to the pattern you want to explore
3. Locate the class with the `main` method
4. Right-click and select "Run" or use the IDE's run button

### Example Patterns to Try:

- **Strategy Pattern**: Run `src/strategy/Strategy.java` to see different payment methods in action
- **Decorator Pattern**: Run `src/decorator/Decorator.java` to see how coffee gets decorated with add-ons
- **Mediator Pattern**: Run `src/mediator/ChatRoomApplication.java` to see a chat room simulation
- **Visitor Pattern**: Run `src/visitor/InsuranceCompanyApp.java` to see insurance calculations for different clients
- **Flyweight Pattern**: Run `src/flyweight/ForestSimulation.java` to see memory-efficient tree rendering

## 🤝 Contributing

Contributions are welcome! If you'd like to add more design patterns or improve existing implementations:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-pattern`)
3. Commit your changes (`git commit -m 'Add Singleton pattern'`)
4. Push to the branch (`git push origin feature/new-pattern`)
5. Open a Pull Request

### Guidelines:
- Follow Java naming conventions and best practices
- Include detailed comments explaining the pattern
- Add a `main` method to demonstrate the pattern
- Update this README with the new pattern information

## 📚 Resources

### Books
- **"Design Patterns: Elements of Reusable Object-Oriented Software"** by Gang of Four (GoF)
- **"Head First Design Patterns"** by Eric Freeman & Elisabeth Robson
- **"Refactoring to Patterns"** by Joshua Kerievsky

### Online Resources
- [Refactoring.Guru - Design Patterns](https://refactoring.guru/design-patterns)
- [SourceMaking - Design Patterns](https://sourcemaking.com/design_patterns)
- [Java Design Patterns](https://java-design-patterns.com/)

### Key Concepts
- **SOLID Principles**: Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion
- **DRY**: Don't Repeat Yourself
- **KISS**: Keep It Simple, Stupid
- **YAGNI**: You Aren't Gonna Need It

## 📄 License

This project is open source and available for educational purposes. Feel free to use, modify, and distribute the code as needed.

## 👤 Author

**Ishara**
- GitHub: [@isharax9](https://github.com/isharax9)

## ⭐ Acknowledgments

- Gang of Four for their foundational work on design patterns
- The Java community for continuous support and knowledge sharing
- All contributors who help improve this repository

---

<div align="center">

### ⭐ Star this repository if you find it helpful!

Made with ❤️ for the Java community

</div>
