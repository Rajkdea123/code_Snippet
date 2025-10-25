# SOLID Principles in Kotlin: Industry vs Interview Guide

## Table of Contents
1. [Overview](#overview)
2. [S - Single Responsibility Principle](#s---single-responsibility-principle)
3. [O - Open/Closed Principle](#o---openclosed-principle)
4. [L - Liskov Substitution Principle](#l---liskov-substitution-principle)
5. [I - Interface Segregation Principle](#i---interface-segregation-principle)
6. [D - Dependency Inversion Principle](#d---dependency-inversion-principle)
7. [Industry vs Interview Level](#industry-vs-interview-level)
8. [Common Interview Questions](#common-interview-questions)
9. [Anti-Patterns and Fixes](#anti-patterns-and-fixes)

## Overview

SOLID principles are fundamental design principles that make software more maintainable, flexible, and robust. In Kotlin, these principles are especially important due to the language's object-oriented and functional programming capabilities.

**Quick Memory Aid:**
- **S** - Single Responsibility (One class, one reason to change)
- **O** - Open/Closed (Open for extension, closed for modification)
- **L** - Liskov Substitution (Subtypes must be substitutable for base types)
- **I** - Interface Segregation (No client should depend on methods it doesn't use)
- **D** - Dependency Inversion (Depend on abstractions, not concretions)

---

## S - Single Responsibility Principle

### Definition
A class should have only one reason to change, meaning it should have only one job or responsibility.

### Industry Level Explanation
In enterprise applications, SRP is crucial for maintainability. When a class has multiple responsibilities, changes in one area can break unrelated functionality. This leads to tight coupling and makes the codebase fragile.

### Interview Level Explanation
"Each class should do one thing and do it well. If you can think of more than one reason why a class might need to change, it probably violates SRP."

### Kotlin Examples

#### ❌ Violation Example
```kotlin
class User {
    private val name: String
    private val email: String
    
    constructor(name: String, email: String) {
        this.name = name
        this.email = email
    }
    
    // Violation: User class handling both data and persistence
    fun saveToDatabase() {
        // Database logic here
        println("Saving user to database")
    }
    
    fun sendEmail() {
        // Email logic here
        println("Sending email to $email")
    }
    
    fun validateEmail(): Boolean {
        return email.contains("@")
    }
}
```

#### ✅ Correct Implementation
```kotlin
// Data class for user information
data class User(
    val name: String,
    val email: String
)

// Separate class for user validation
class UserValidator {
    fun validateEmail(email: String): Boolean {
        return email.contains("@") && email.contains(".")
    }
    
    fun validateName(name: String): Boolean {
        return name.isNotBlank() && name.length >= 2
    }
}

// Separate class for user persistence
class UserRepository {
    fun save(user: User) {
        println("Saving user to database: $user")
    }
    
    fun findById(id: String): User? {
        // Database query logic
        return null
    }
}

// Separate class for email operations
class EmailService {
    fun sendWelcomeEmail(user: User) {
        println("Sending welcome email to ${user.email}")
    }
}
```

---

## O - Open/Closed Principle

### Definition
Software entities should be open for extension but closed for modification.

### Industry Level Explanation
OCP is essential for creating extensible systems without modifying existing code. This is particularly important in large codebases where changes can introduce bugs in stable, tested code.

### Interview Level Explanation
"You should be able to add new features without changing existing code. Think of it like adding new plugins to an application without modifying the core application."

### Kotlin Examples

#### ❌ Violation Example
```kotlin
class PaymentProcessor {
    fun processPayment(amount: Double, paymentType: String) {
        when (paymentType) {
            "credit" -> {
                println("Processing credit card payment: $amount")
                // Credit card logic
            }
            "paypal" -> {
                println("Processing PayPal payment: $amount")
                // PayPal logic
            }
            "bitcoin" -> {
                println("Processing Bitcoin payment: $amount")
                // Bitcoin logic
            }
        }
    }
}
```

#### ✅ Correct Implementation
```kotlin
// Abstract payment strategy
interface PaymentStrategy {
    fun processPayment(amount: Double)
}

// Concrete implementations
class CreditCardPayment : PaymentStrategy {
    override fun processPayment(amount: Double) {
        println("Processing credit card payment: $amount")
    }
}

class PayPalPayment : PaymentStrategy {
    override fun processPayment(amount: Double) {
        println("Processing PayPal payment: $amount")
    }
}

class BitcoinPayment : PaymentStrategy {
    override fun processPayment(amount: Double) {
        println("Processing Bitcoin payment: $amount")
    }
}

// Open for extension, closed for modification
class PaymentProcessor {
    fun processPayment(amount: Double, strategy: PaymentStrategy) {
        strategy.processPayment(amount)
    }
}

// Usage
fun main() {
    val processor = PaymentProcessor()
    processor.processPayment(100.0, CreditCardPayment())
    processor.processPayment(50.0, PayPalPayment())
    
    // Easy to add new payment methods without modifying existing code
    processor.processPayment(25.0, BitcoinPayment())
}
```

---

## L - Liskov Substitution Principle

### Definition
Objects of a superclass should be replaceable with objects of a subclass without breaking the application.

### Industry Level Explanation
LSP ensures that inheritance hierarchies work correctly. When you substitute a derived class for its base class, the behavior should be consistent and predictable.

### Interview Level Explanation
"If you have a Bird class and a Penguin class that extends Bird, you should be able to use Penguin anywhere you use Bird without breaking anything."

### Kotlin Examples

#### ❌ Violation Example
```kotlin
open class Bird {
    open fun fly() {
        println("Flying...")
    }
    
    open fun eat() {
        println("Eating...")
    }
}

class Eagle : Bird() {
    override fun fly() {
        println("Eagle soaring high...")
    }
}

class Penguin : Bird() {
    override fun fly() {
        throw UnsupportedOperationException("Penguins can't fly!")
    }
}

// This violates LSP - Penguin can't be substituted for Bird
fun makeBirdFly(bird: Bird) {
    bird.fly() // This will throw exception for Penguin!
}
```

#### ✅ Correct Implementation
```kotlin
// Better design using interfaces
interface Flyable {
    fun fly()
}

interface Swimmable {
    fun swim()
}

open class Bird {
    open fun eat() {
        println("Eating...")
    }
}

class Eagle : Bird(), Flyable {
    override fun fly() {
        println("Eagle soaring high...")
    }
}

class Penguin : Bird(), Swimmable {
    override fun swim() {
        println("Penguin swimming...")
    }
}

// Now we can safely work with birds
fun makeBirdEat(bird: Bird) {
    bird.eat() // This works for all birds
}

fun makeFlyableFly(flyable: Flyable) {
    flyable.fly() // This works for all flyable creatures
}
```

---

## I - Interface Segregation Principle

### Definition
No client should be forced to depend on methods it does not use.

### Industry Level Explanation
ISP prevents "fat interfaces" that force classes to implement methods they don't need. This reduces coupling and makes the system more flexible.

### Interview Level Explanation
"Don't force a class to implement methods it doesn't need. Break large interfaces into smaller, focused ones."

### Kotlin Examples

#### ❌ Violation Example
```kotlin
// Fat interface - violates ISP
interface Worker {
    fun work()
    fun eat()
    fun sleep()
}

class Human : Worker {
    override fun work() = println("Human working...")
    override fun eat() = println("Human eating...")
    override fun sleep() = println("Human sleeping...")
}

class Robot : Worker {
    override fun work() = println("Robot working...")
    override fun eat() = throw UnsupportedOperationException("Robots don't eat!")
    override fun sleep() = throw UnsupportedOperationException("Robots don't sleep!")
}
```

#### ✅ Correct Implementation
```kotlin
// Segregated interfaces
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
    override fun work() = println("Human working...")
    override fun eat() = println("Human eating...")
    override fun sleep() = println("Human sleeping...")
}

class Robot : Workable {
    override fun work() = println("Robot working...")
}

class Manager {
    fun manageWorkers(workers: List<Workable>) {
        workers.forEach { it.work() }
    }
    
    fun manageEaters(eaters: List<Eatable>) {
        eaters.forEach { it.eat() }
    }
}
```

---

## D - Dependency Inversion Principle

### Definition
High-level modules should not depend on low-level modules. Both should depend on abstractions.

### Industry Level Explanation
DIP is crucial for creating testable, maintainable code. It allows for easy swapping of implementations and makes unit testing much easier through dependency injection.

### Interview Level Explanation
"Depend on abstractions, not concrete implementations. This makes your code flexible and testable."

### Kotlin Examples

#### ❌ Violation Example
```kotlin
// High-level module depends on low-level module
class EmailService {
    fun sendEmail(to: String, message: String) {
        println("Sending email to $to: $message")
    }
}

class NotificationService {
    private val emailService = EmailService() // Direct dependency
    
    fun sendNotification(user: String, message: String) {
        emailService.sendEmail(user, message)
    }
}
```

#### ✅ Correct Implementation
```kotlin
// Abstraction
interface MessageService {
    fun sendMessage(to: String, message: String)
}

// Low-level implementation
class EmailService : MessageService {
    override fun sendMessage(to: String, message: String) {
        println("Sending email to $to: $message")
    }
}

class SMSService : MessageService {
    override fun sendMessage(to: String, message: String) {
        println("Sending SMS to $to: $message")
    }
}

// High-level module depends on abstraction
class NotificationService(private val messageService: MessageService) {
    fun sendNotification(user: String, message: String) {
        messageService.sendMessage(user, message)
    }
}

// Usage with dependency injection
fun main() {
    val emailService = EmailService()
    val notificationService = NotificationService(emailService)
    
    // Easy to swap implementations
    val smsService = SMSService()
    val smsNotificationService = NotificationService(smsService)
}
```

---

## Industry vs Interview Level

### Industry Level Focus
- **Real-world impact**: How violations affect maintainability, testing, and team productivity
- **Architecture decisions**: When and why to apply each principle
- **Performance implications**: How SOLID affects system performance
- **Team collaboration**: How SOLID principles improve code reviews and onboarding
- **Refactoring strategies**: How to gradually improve existing codebases

### Interview Level Focus
- **Clear definitions**: Simple, memorable explanations
- **Code examples**: Concrete examples that demonstrate the principle
- **Common violations**: What NOT to do
- **Benefits**: Why each principle matters
- **Recognition**: How to spot violations in code

### Key Interview Talking Points

1. **Start with the problem**: "This principle solves the problem of..."
2. **Show the violation**: "Here's what happens when we don't follow it..."
3. **Demonstrate the solution**: "Here's how we fix it..."
4. **Explain the benefits**: "This gives us..."

---

## Common Interview Questions

### 1. "Explain SOLID principles in your own words"
**Answer Structure:**
- Give a brief definition of each principle
- Provide a simple example for each
- Mention why they're important

### 2. "Can you give me an example of when you violated SOLID principles?"
**Answer Structure:**
- Describe a real situation
- Explain what went wrong
- Show how you fixed it
- Discuss what you learned

### 3. "How do SOLID principles help with testing?"
**Answer Structure:**
- SRP: Easier to test individual responsibilities
- OCP: Test new features without changing existing tests
- LSP: Substitute mock objects for real objects
- ISP: Test only the interfaces you need
- DIP: Inject test doubles for dependencies

### 4. "What's the difference between composition and inheritance in relation to SOLID?"
**Answer Structure:**
- Explain composition vs inheritance
- Show how composition often better supports SOLID
- Give examples of when to use each

---

## Anti-Patterns and Fixes

### Common Violations

#### 1. God Classes (SRP Violation)
```kotlin
// ❌ Bad
class UserManager {
    fun createUser() { }
    fun deleteUser() { }
    fun sendEmail() { }
    fun logActivity() { }
    fun generateReport() { }
    fun backupData() { }
}

// ✅ Good
class UserService { fun createUser() { } }
class EmailService { fun sendEmail() { } }
class Logger { fun logActivity() { } }
class ReportGenerator { fun generateReport() { } }
```

#### 2. Switch Statements (OCP Violation)
```kotlin
// ❌ Bad
fun processPayment(type: String, amount: Double) {
    when (type) {
        "credit" -> processCreditCard(amount)
        "paypal" -> processPayPal(amount)
        "bitcoin" -> processBitcoin(amount)
    }
}

// ✅ Good
interface PaymentProcessor {
    fun process(amount: Double)
}
```

#### 3. Throwing Exceptions in Overrides (LSP Violation)
```kotlin
// ❌ Bad
open class Bird {
    open fun fly() { println("Flying") }
}

class Penguin : Bird() {
    override fun fly() {
        throw UnsupportedOperationException("Can't fly!")
    }
}

// ✅ Good
interface Flyable { fun fly() }
class Penguin : Bird() // No fly method
```

### Quick Fixes Checklist

1. **SRP**: Ask "What is this class responsible for?" If the answer has "and", split it.
2. **OCP**: Look for switch statements and if-else chains - use polymorphism.
3. **LSP**: Ensure subclasses can replace parent classes without breaking behavior.
4. **ISP**: Break large interfaces into smaller, focused ones.
5. **DIP**: Replace concrete dependencies with abstractions.

---

## Conclusion

SOLID principles are not just theoretical concepts but practical guidelines that lead to better software design. In interviews, focus on clear explanations with concrete examples. In industry, apply these principles thoughtfully to create maintainable, testable, and extensible code.

Remember: The goal is not to follow SOLID blindly, but to understand when and how to apply these principles to solve real problems in your codebase.