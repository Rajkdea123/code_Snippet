# SOLID Principles in Kotlin: Industry vs Interview Guide

## Table of Contents
1. [Introduction](#introduction)
2. [S - Single Responsibility Principle (SRP)](#s---single-responsibility-principle-srp)
3. [O - Open/Closed Principle (OCP)](#o---openclosed-principle-ocp)
4. [L - Liskov Substitution Principle (LSP)](#l---liskov-substitution-principle-lsp)
5. [I - Interface Segregation Principle (ISP)](#i---interface-segregation-principle-isp)
6. [D - Dependency Inversion Principle (DIP)](#d---dependency-inversion-principle-dip)
7. [Industry vs Interview Approach](#industry-vs-interview-approach)
8. [Common Interview Questions & Answers](#common-interview-questions--answers)
9. [Best Practices & Anti-patterns](#best-practices--anti-patterns)

---

## Introduction

SOLID principles are fundamental design principles that help create maintainable, scalable, and robust software. In Kotlin, these principles are particularly important due to the language's object-oriented and functional programming capabilities.

**What are SOLID Principles?**
- **S** - Single Responsibility Principle
- **O** - Open/Closed Principle  
- **L** - Liskov Substitution Principle
- **I** - Interface Segregation Principle
- **D** - Dependency Inversion Principle

---

## S - Single Responsibility Principle (SRP)

### Definition
*A class should have only one reason to change*

### Industry Level Implementation

```kotlin
// ❌ BAD: Violates SRP - User class handles multiple responsibilities
class User {
    private var name: String = ""
    private var email: String = ""
    
    fun saveToDatabase() {
        // Database logic
    }
    
    fun sendEmail() {
        // Email logic
    }
    
    fun validateEmail(): Boolean {
        // Validation logic
    }
}

// ✅ GOOD: Separated responsibilities
class User(
    val name: String,
    val email: String
)

class UserRepository {
    fun save(user: User) {
        // Database logic
    }
}

class EmailService {
    fun sendEmail(user: User, message: String) {
        // Email logic
    }
}

class UserValidator {
    fun validateEmail(email: String): Boolean {
        return email.contains("@")
    }
}
```

### Interview Level Explanation

**How to explain SRP in an interview:**

1. **Start with the definition**: "SRP means each class should have only one job or responsibility"

2. **Give a real-world analogy**: "Think of a restaurant - the chef cooks, the waiter serves, and the cashier handles payments. Each has one clear responsibility"

3. **Show the problem**: "When a class does multiple things, it becomes hard to maintain. If you change the email logic, you might break the database logic"

4. **Explain the solution**: "Split the class into smaller, focused classes. Each class has one reason to change"

5. **Mention benefits**: "Easier to test, maintain, and understand. Changes are isolated to specific classes"

---

## O - Open/Closed Principle (OCP)

### Definition
*Software entities should be open for extension but closed for modification*

### Industry Level Implementation

```kotlin
// ❌ BAD: Violates OCP - Need to modify existing code for new shapes
class AreaCalculator {
    fun calculateArea(shapes: List<Any>): Double {
        var area = 0.0
        for (shape in shapes) {
            when (shape) {
                is Rectangle -> area += shape.width * shape.height
                is Circle -> area += Math.PI * shape.radius * shape.radius
                // Adding new shape requires modifying this class
            }
        }
        return area
    }
}

// ✅ GOOD: Open for extension, closed for modification
interface Shape {
    fun area(): Double
}

class Rectangle(val width: Double, val height: Double) : Shape {
    override fun area(): Double = width * height
}

class Circle(val radius: Double) : Shape {
    override fun area(): Double = Math.PI * radius * radius
}

class AreaCalculator {
    fun calculateArea(shapes: List<Shape>): Double {
        return shapes.sumOf { it.area() }
    }
}

// Easy to add new shapes without modifying existing code
class Triangle(val base: Double, val height: Double) : Shape {
    override fun area(): Double = 0.5 * base * height
}
```

### Interview Level Explanation

**How to explain OCP in an interview:**

1. **Definition**: "OCP means you should be able to add new features without changing existing code"

2. **Real-world analogy**: "Like a USB port - you can plug in any USB device (extension) without changing the computer (modification)"

3. **Show the problem**: "If you have to modify existing code every time you add something new, you risk breaking working features"

4. **Explain the solution**: "Use interfaces and abstract classes. New features implement the interface without changing existing code"

5. **Benefits**: "Reduces bugs, makes code more stable, and allows for easy feature additions"

---

## L - Liskov Substitution Principle (LSP)

### Definition
*Objects of a superclass should be replaceable with objects of a subclass without breaking the application*

### Industry Level Implementation

```kotlin
// ❌ BAD: Violates LSP - Square changes the behavior of Rectangle
open class Rectangle {
    open var width: Double = 0.0
    open var height: Double = 0.0
    
    open fun setWidth(width: Double) {
        this.width = width
    }
    
    open fun setHeight(height: Double) {
        this.height = height
    }
    
    fun area(): Double = width * height
}

class Square : Rectangle() {
    override fun setWidth(width: Double) {
        this.width = width
        this.height = width // This changes the expected behavior
    }
    
    override fun setHeight(height: Double) {
        this.width = height
        this.height = height // This changes the expected behavior
    }
}

// ✅ GOOD: Proper inheritance hierarchy
interface Shape {
    fun area(): Double
}

class Rectangle(val width: Double, val height: Double) : Shape {
    override fun area(): Double = width * height
}

class Square(val side: Double) : Shape {
    override fun area(): Double = side * side
}

// Both can be used interchangeably
fun calculateTotalArea(shapes: List<Shape>): Double {
    return shapes.sumOf { it.area() }
}
```

### Interview Level Explanation

**How to explain LSP in an interview:**

1. **Definition**: "LSP means any subclass should be able to replace its parent class without breaking the code"

2. **Real-world analogy**: "If you have a 'Vehicle' class, any 'Car' or 'Truck' should work wherever you expect a 'Vehicle'"

3. **Show the problem**: "If a subclass changes the expected behavior of the parent, code that uses the parent class will break"

4. **Explain the solution**: "Make sure subclasses maintain the same contract as their parent class"

5. **Key point**: "The subclass should extend the parent's behavior, not change it"

---

## I - Interface Segregation Principle (ISP)

### Definition
*Clients should not be forced to depend on interfaces they don't use*

### Industry Level Implementation

```kotlin
// ❌ BAD: Violates ISP - Fat interface forces unnecessary dependencies
interface Worker {
    fun work()
    fun eat()
    fun sleep()
}

class Human : Worker {
    override fun work() { println("Human working") }
    override fun eat() { println("Human eating") }
    override fun sleep() { println("Human sleeping") }
}

class Robot : Worker {
    override fun work() { println("Robot working") }
    override fun eat() { 
        throw UnsupportedOperationException("Robots don't eat") 
    }
    override fun sleep() { 
        throw UnsupportedOperationException("Robots don't sleep") 
    }
}

// ✅ GOOD: Segregated interfaces
interface Workable {
    fun work()
}

interface Eatable {
    fun eat()
}

interface Sleepable {
    fun sleep()
}

class Human : Workable, Eatable, Sleepable {
    override fun work() { println("Human working") }
    override fun eat() { println("Human eating") }
    override fun sleep() { println("Human sleeping") }
}

class Robot : Workable {
    override fun work() { println("Robot working") }
}

// Usage
fun manageWorkers(workers: List<Workable>) {
    workers.forEach { it.work() }
}
```

### Interview Level Explanation

**How to explain ISP in an interview:**

1. **Definition**: "ISP means don't force classes to implement methods they don't need"

2. **Real-world analogy**: "Like a Swiss Army knife - you only use the tools you need, not all of them"

3. **Show the problem**: "If an interface has too many methods, classes that only need some of them will have empty implementations"

4. **Explain the solution**: "Split large interfaces into smaller, focused ones. Classes implement only what they need"

5. **Benefits**: "Reduces coupling, makes code cleaner, and prevents unnecessary dependencies"

---

## D - Dependency Inversion Principle (DIP)

### Definition
*High-level modules should not depend on low-level modules. Both should depend on abstractions*

### Industry Level Implementation

```kotlin
// ❌ BAD: Violates DIP - High-level class depends on concrete implementation
class EmailService {
    fun sendEmail(message: String) {
        println("Sending email: $message")
    }
}

class NotificationService {
    private val emailService = EmailService() // Direct dependency
    
    fun sendNotification(message: String) {
        emailService.sendEmail(message)
    }
}

// ✅ GOOD: Depends on abstraction
interface MessageService {
    fun sendMessage(message: String)
}

class EmailService : MessageService {
    override fun sendMessage(message: String) {
        println("Sending email: $message")
    }
}

class SMSService : MessageService {
    override fun sendMessage(message: String) {
        println("Sending SMS: $message")
    }
}

class NotificationService(
    private val messageService: MessageService // Depends on abstraction
) {
    fun sendNotification(message: String) {
        messageService.sendMessage(message)
    }
}

// Usage with dependency injection
fun main() {
    val emailService = EmailService()
    val notificationService = NotificationService(emailService)
    
    // Easy to switch implementations
    val smsService = SMSService()
    val notificationService2 = NotificationService(smsService)
}
```

### Interview Level Explanation

**How to explain DIP in an interview:**

1. **Definition**: "DIP means depend on abstractions, not concrete implementations"

2. **Real-world analogy**: "Like using a universal charger - it works with any device that has the right port"

3. **Show the problem**: "If high-level code depends on specific implementations, it's hard to change or test"

4. **Explain the solution**: "Use interfaces or abstract classes. High-level code depends on the interface, not the concrete class"

5. **Benefits**: "Makes code flexible, testable, and follows the 'program to interfaces' principle"

---

## Industry vs Interview Approach

### Industry Level Focus
- **Practical implementation** with real-world examples
- **Performance considerations** and optimization
- **Testing strategies** and mocking
- **Dependency injection** frameworks (Dagger, Koin)
- **Architecture patterns** (MVVM, MVP, Clean Architecture)
- **Code review** and team collaboration
- **Refactoring** existing codebases

### Interview Level Focus
- **Clear definitions** and understanding
- **Simple examples** that are easy to explain
- **Real-world analogies** to demonstrate understanding
- **Problem identification** and solution approach
- **Benefits and trade-offs** of each principle
- **Common violations** and how to fix them
- **Confidence in explanation** and communication

---

## Common Interview Questions & Answers

### Q1: "Explain SOLID principles in your own words"

**Answer Structure:**
1. **Brief overview**: "SOLID principles are five design principles that help create maintainable software"
2. **Go through each principle** with a simple example
3. **Mention benefits**: "They make code easier to test, maintain, and extend"
4. **Show practical knowledge**: "I've used these in my projects to..."

### Q2: "Can you give an example of when you violated SOLID principles?"

**Answer Structure:**
1. **Acknowledge**: "Yes, I've made these mistakes before"
2. **Describe the situation**: "In one project, I had a class that handled both user authentication and email sending"
3. **Explain the problem**: "This violated SRP because the class had multiple responsibilities"
4. **Show the solution**: "I refactored it by separating concerns into different classes"
5. **Mention the outcome**: "This made the code much easier to test and maintain"

### Q3: "How do SOLID principles help in testing?"

**Answer Structure:**
1. **SRP**: "Each class has one responsibility, so tests are focused and simple"
2. **OCP**: "Easy to mock interfaces for testing without changing existing code"
3. **LSP**: "Subclasses can be substituted in tests without breaking functionality"
4. **ISP**: "Smaller interfaces are easier to mock and test"
5. **DIP**: "Dependency injection makes it easy to inject test doubles"

---

## Best Practices & Anti-patterns

### Best Practices

1. **Start simple**: Don't over-engineer from the beginning
2. **Refactor gradually**: Apply SOLID principles during refactoring
3. **Use interfaces**: Define contracts before implementations
4. **Dependency injection**: Use frameworks like Dagger or Koin
5. **Regular code reviews**: Catch violations early
6. **Write tests**: SOLID principles make testing easier

### Common Anti-patterns

1. **God classes**: Classes that do too much (violates SRP)
2. **Switch statements**: Using when/switch instead of polymorphism (violates OCP)
3. **Inheritance abuse**: Wrong use of inheritance (violates LSP)
4. **Fat interfaces**: Interfaces with too many methods (violates ISP)
5. **Concrete dependencies**: Depending on concrete classes (violates DIP)

---

## Conclusion

SOLID principles are essential for writing maintainable Kotlin code. In interviews, focus on clear explanations and practical examples. In industry, apply these principles thoughtfully to create robust, scalable applications.

**Key Takeaways:**
- **SRP**: One class, one responsibility
- **OCP**: Open for extension, closed for modification
- **LSP**: Subclasses should be substitutable for parent classes
- **ISP**: Don't force unnecessary dependencies
- **DIP**: Depend on abstractions, not concretions

Remember: These principles are guidelines, not rigid rules. Use them to improve your code, but don't over-engineer simple solutions.