# SOLID Principles in Kotlin: Complete Interview & Industry Guide

## Table of Contents
1. [Overview](#overview)
2. [Single Responsibility Principle (SRP)](#single-responsibility-principle-srp)
3. [Open/Closed Principle (OCP)](#openclosed-principle-ocp)
4. [Liskov Substitution Principle (LSP)](#liskov-substitution-principle-lsp)
5. [Interface Segregation Principle (ISP)](#interface-segregation-principle-isp)
6. [Dependency Inversion Principle (DIP)](#dependency-inversion-principle-dip)
7. [Interview Strategy & Tips](#interview-strategy--tips)
8. [Real-World Industry Applications](#real-world-industry-applications)

## Overview

SOLID principles are five design principles that make software designs more understandable, flexible, and maintainable. They were introduced by Robert C. Martin and are fundamental to object-oriented programming.

**Quick Memory Aid: "SOLID"**
- **S** - Single Responsibility Principle
- **O** - Open/Closed Principle  
- **L** - Liskov Substitution Principle
- **I** - Interface Segregation Principle
- **D** - Dependency Inversion Principle

---

## Single Responsibility Principle (SRP)

### Definition
**"A class should have only one reason to change."**

### Industry Understanding
In real applications, SRP ensures that each class has a single, well-defined purpose. This makes code easier to test, maintain, and debug. When requirements change, you know exactly which class needs modification.

### Kotlin Examples

#### ❌ Violating SRP
```kotlin
// BAD: This class has multiple responsibilities
class User(
    val name: String,
    val email: String
) {
    // Responsibility 1: User data management
    fun updateEmail(newEmail: String) {
        // Update email logic
    }
    
    // Responsibility 2: Email validation
    fun isValidEmail(email: String): Boolean {
        return email.contains("@") && email.contains(".")
    }
    
    // Responsibility 3: Database operations
    fun saveToDatabase() {
        // Database save logic
    }
    
    // Responsibility 4: Email sending
    fun sendWelcomeEmail() {
        // Email sending logic
    }
}
```

#### ✅ Following SRP
```kotlin
// GOOD: Each class has a single responsibility

// Responsibility 1: User data management
data class User(
    val id: String,
    val name: String,
    val email: String
)

// Responsibility 2: Email validation
class EmailValidator {
    fun isValid(email: String): Boolean {
        return email.matches(Regex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}"))
    }
}

// Responsibility 3: Database operations
class UserRepository {
    fun save(user: User) {
        // Database save logic
    }
    
    fun findById(id: String): User? {
        // Database fetch logic
        return null
    }
}

// Responsibility 4: Email operations
class EmailService {
    fun sendWelcomeEmail(user: User) {
        // Email sending logic
    }
}
```

### Interview Explanation
**"SRP means each class should do one thing and do it well. If I can describe a class's purpose with 'and' or 'or', it's probably violating SRP. For example, instead of having a User class that validates emails AND saves to database AND sends emails, I'd split these into separate classes: EmailValidator, UserRepository, and EmailService."**

---

## Open/Closed Principle (OCP)

### Definition
**"Software entities should be open for extension but closed for modification."**

### Industry Understanding
You should be able to add new functionality without changing existing code. This is achieved through abstractions like interfaces and abstract classes. In Kotlin, sealed classes and extension functions also help implement OCP.

### Kotlin Examples

#### ❌ Violating OCP
```kotlin
// BAD: Adding new shapes requires modifying existing code
class AreaCalculator {
    fun calculateArea(shapes: List<Any>): Double {
        var totalArea = 0.0
        
        for (shape in shapes) {
            when (shape) {
                is Rectangle -> totalArea += shape.width * shape.height
                is Circle -> totalArea += Math.PI * shape.radius * shape.radius
                // Adding Triangle would require modifying this class
            }
        }
        
        return totalArea
    }
}

data class Rectangle(val width: Double, val height: Double)
data class Circle(val radius: Double)
```

#### ✅ Following OCP
```kotlin
// GOOD: Open for extension, closed for modification

// Abstract base class
abstract class Shape {
    abstract fun area(): Double
}

// Concrete implementations
class Rectangle(private val width: Double, private val height: Double) : Shape() {
    override fun area(): Double = width * height
}

class Circle(private val radius: Double) : Shape() {
    override fun area(): Double = Math.PI * radius * radius
}

// New shapes can be added without modifying existing code
class Triangle(private val base: Double, private val height: Double) : Shape() {
    override fun area(): Double = 0.5 * base * height
}

// Calculator doesn't need to change when new shapes are added
class AreaCalculator {
    fun calculateTotalArea(shapes: List<Shape>): Double {
        return shapes.sumOf { it.area() }
    }
}
```

#### Using Sealed Classes (Kotlin-specific approach)
```kotlin
// Kotlin's sealed classes provide a type-safe way to implement OCP
sealed class PaymentMethod {
    abstract fun processPayment(amount: Double): String
}

class CreditCard(private val cardNumber: String) : PaymentMethod() {
    override fun processPayment(amount: Double): String {
        return "Processing $amount via Credit Card ending in ${cardNumber.takeLast(4)}"
    }
}

class PayPal(private val email: String) : PaymentMethod() {
    override fun processPayment(amount: Double): String {
        return "Processing $amount via PayPal account $email"
    }
}

// New payment method can be added without modifying existing code
class BankTransfer(private val accountNumber: String) : PaymentMethod() {
    override fun processPayment(amount: Double): String {
        return "Processing $amount via Bank Transfer to account $accountNumber"
    }
}
```

### Interview Explanation
**"OCP means I can add new features without changing existing code. I achieve this using interfaces or abstract classes. For example, if I have a payment system, I create a PaymentMethod interface. When I need to add Apple Pay, I just create a new class implementing PaymentMethod - no existing code changes needed."**

---

## Liskov Substitution Principle (LSP)

### Definition
**"Objects of a superclass should be replaceable with objects of its subclasses without breaking the application."**

### Industry Understanding
Subclasses must be substitutable for their base classes. This means they should honor the contract established by the base class - same preconditions, same or weaker postconditions, and same behavior expectations.

### Kotlin Examples

#### ❌ Violating LSP
```kotlin
// BAD: Square violates LSP because it changes Rectangle's behavior
open class Rectangle(
    open var width: Double,
    open var height: Double
) {
    open fun area(): Double = width * height
    
    open fun setDimensions(width: Double, height: Double) {
        this.width = width
        this.height = height
    }
}

class Square(side: Double) : Rectangle(side, side) {
    override var width: Double = side
        set(value) {
            field = value
            height = value // Violates LSP - unexpected behavior
        }
    
    override var height: Double = side
        set(value) {
            field = value
            width = value // Violates LSP - unexpected behavior
        }
}

// This function expects Rectangle behavior but breaks with Square
fun testRectangle(rectangle: Rectangle) {
    rectangle.width = 5.0
    rectangle.height = 10.0
    
    // Expected: 50.0, but with Square it might be 100.0
    println("Area: ${rectangle.area()}")
}
```

#### ✅ Following LSP
```kotlin
// GOOD: Proper abstraction that doesn't violate LSP

abstract class Shape {
    abstract fun area(): Double
}

class Rectangle(
    private val width: Double,
    private val height: Double
) : Shape() {
    override fun area(): Double = width * height
}

class Square(private val side: Double) : Shape() {
    override fun area(): Double = side * side
}

// Or using interfaces for more flexibility
interface Drawable {
    fun draw()
    fun area(): Double
}

class DrawableRectangle(
    private val width: Double,
    private val height: Double
) : Drawable {
    override fun draw() {
        println("Drawing rectangle ${width}x${height}")
    }
    
    override fun area(): Double = width * height
}

class DrawableSquare(private val side: Double) : Drawable {
    override fun draw() {
        println("Drawing square ${side}x${side}")
    }
    
    override fun area(): Double = side * side
}
```

#### Real-world Example: Bird Hierarchy
```kotlin
// BAD: Violates LSP
abstract class Bird {
    abstract fun fly()
}

class Eagle : Bird() {
    override fun fly() {
        println("Eagle soars high")
    }
}

class Penguin : Bird() {
    override fun fly() {
        throw UnsupportedOperationException("Penguins can't fly!")
    }
}

// GOOD: Follows LSP
abstract class Bird {
    abstract fun move()
}

interface Flyable {
    fun fly()
}

class Eagle : Bird(), Flyable {
    override fun move() {
        fly()
    }
    
    override fun fly() {
        println("Eagle soars high")
    }
}

class Penguin : Bird() {
    override fun move() {
        swim()
    }
    
    fun swim() {
        println("Penguin swims gracefully")
    }
}
```

### Interview Explanation
**"LSP ensures that subclasses can replace their parent classes without breaking functionality. A classic example is Rectangle and Square - if Square inherits from Rectangle but changes width/height behavior unexpectedly, it violates LSP. The solution is better abstraction, like having both inherit from Shape instead."**

---

## Interface Segregation Principle (ISP)

### Definition
**"No client should be forced to depend on methods it does not use."**

### Industry Understanding
Create small, focused interfaces rather than large, monolithic ones. Clients should only know about methods they actually use. This reduces coupling and makes the system more flexible.

### Kotlin Examples

#### ❌ Violating ISP
```kotlin
// BAD: Fat interface that forces unnecessary dependencies
interface Worker {
    fun work()
    fun eat()
    fun sleep()
    fun code()
    fun attendMeetings()
    fun writeDocumentation()
}

// Robot doesn't need eat() or sleep()
class Robot : Worker {
    override fun work() {
        println("Robot working")
    }
    
    override fun eat() {
        throw UnsupportedOperationException("Robots don't eat")
    }
    
    override fun sleep() {
        throw UnsupportedOperationException("Robots don't sleep")
    }
    
    override fun code() {
        println("Robot coding")
    }
    
    override fun attendMeetings() {
        println("Robot attending meetings")
    }
    
    override fun writeDocumentation() {
        println("Robot writing docs")
    }
}

// Human doesn't need all work-related methods
class Human : Worker {
    override fun work() {
        println("Human working")
    }
    
    override fun eat() {
        println("Human eating")
    }
    
    override fun sleep() {
        println("Human sleeping")
    }
    
    override fun code() {
        println("Human coding")
    }
    
    override fun attendMeetings() {
        println("Human attending meetings")
    }
    
    override fun writeDocumentation() {
        println("Human writing docs")
    }
}
```

#### ✅ Following ISP
```kotlin
// GOOD: Segregated interfaces

// Basic interfaces
interface Workable {
    fun work()
}

interface Eatable {
    fun eat()
}

interface Sleepable {
    fun sleep()
}

// Specific work-related interfaces
interface Programmable {
    fun code()
}

interface MeetingAttendee {
    fun attendMeetings()
}

interface DocumentWriter {
    fun writeDocumentation()
}

// Implementations only use what they need
class Robot : Workable, Programmable, MeetingAttendee, DocumentWriter {
    override fun work() {
        println("Robot working efficiently")
    }
    
    override fun code() {
        println("Robot coding with precision")
    }
    
    override fun attendMeetings() {
        println("Robot processing meeting data")
    }
    
    override fun writeDocumentation() {
        println("Robot generating documentation")
    }
}

class Human : Workable, Eatable, Sleepable, Programmable, MeetingAttendee {
    override fun work() {
        println("Human working creatively")
    }
    
    override fun eat() {
        println("Human enjoying lunch")
    }
    
    override fun sleep() {
        println("Human resting")
    }
    
    override fun code() {
        println("Human coding with innovation")
    }
    
    override fun attendMeetings() {
        println("Human collaborating in meetings")
    }
}

// Manager only needs specific interfaces
class Manager : MeetingAttendee, DocumentWriter {
    override fun attendMeetings() {
        println("Manager leading meetings")
    }
    
    override fun writeDocumentation() {
        println("Manager writing reports")
    }
}
```

#### Kotlin-specific: Using Extension Functions
```kotlin
// Kotlin allows extending interfaces without modifying original code
interface BasicPrinter {
    fun print(document: String)
}

interface Scanner {
    fun scan(): String
}

// Extension functions can add functionality without violating ISP
fun BasicPrinter.printMultiple(documents: List<String>) {
    documents.forEach { print(it) }
}

class SimplePrinter : BasicPrinter {
    override fun print(document: String) {
        println("Printing: $document")
    }
}

class MultiFunctionPrinter : BasicPrinter, Scanner {
    override fun print(document: String) {
        println("Advanced printing: $document")
    }
    
    override fun scan(): String {
        return "Scanned document content"
    }
}
```

### Interview Explanation
**"ISP means creating small, focused interfaces instead of large ones. For example, instead of having one 'Machine' interface with print(), scan(), and fax() methods, I'd create separate Printer, Scanner, and Fax interfaces. A simple printer class only implements Printer, not the others it doesn't support."**

---

## Dependency Inversion Principle (DIP)

### Definition
**"High-level modules should not depend on low-level modules. Both should depend on abstractions."**

### Industry Understanding
Depend on interfaces/abstractions, not concrete implementations. This makes your code more flexible, testable, and maintainable. In Kotlin, this is often implemented using dependency injection frameworks like Dagger/Hilt or Koin.

### Kotlin Examples

#### ❌ Violating DIP
```kotlin
// BAD: High-level class depends on low-level implementation
class EmailService {
    fun sendEmail(to: String, message: String) {
        println("Sending email to $to: $message")
    }
}

class SMSService {
    fun sendSMS(to: String, message: String) {
        println("Sending SMS to $to: $message")
    }
}

// OrderService depends on concrete implementations
class OrderService {
    private val emailService = EmailService() // Tight coupling
    private val smsService = SMSService()     // Tight coupling
    
    fun processOrder(order: Order) {
        // Process order logic
        
        // Hard to test or change notification method
        emailService.sendEmail(order.customerEmail, "Order confirmed")
        smsService.sendSMS(order.customerPhone, "Order confirmed")
    }
}

data class Order(
    val id: String,
    val customerEmail: String,
    val customerPhone: String
)
```

#### ✅ Following DIP
```kotlin
// GOOD: Depend on abstractions

// Abstraction
interface NotificationService {
    fun sendNotification(to: String, message: String)
}

// Low-level implementations
class EmailNotificationService : NotificationService {
    override fun sendNotification(to: String, message: String) {
        println("Sending email to $to: $message")
    }
}

class SMSNotificationService : NotificationService {
    override fun sendNotification(to: String, message: String) {
        println("Sending SMS to $to: $message")
    }
}

class PushNotificationService : NotificationService {
    override fun sendNotification(to: String, message: String) {
        println("Sending push notification to $to: $message")
    }
}

// High-level module depends on abstraction
class OrderService(
    private val notificationServices: List<NotificationService>
) {
    fun processOrder(order: Order) {
        // Process order logic
        
        // Flexible notification system
        notificationServices.forEach { service ->
            service.sendNotification(order.customerContact, "Order ${order.id} confirmed")
        }
    }
}

// Usage with dependency injection
fun main() {
    val notificationServices = listOf(
        EmailNotificationService(),
        SMSNotificationService()
    )
    
    val orderService = OrderService(notificationServices)
    
    val order = Order("12345", "customer@example.com")
    orderService.processOrder(order)
}

data class Order(
    val id: String,
    val customerContact: String
)
```

#### Advanced Kotlin Example with Repository Pattern
```kotlin
// Repository abstraction
interface UserRepository {
    suspend fun findById(id: String): User?
    suspend fun save(user: User): User
    suspend fun findByEmail(email: String): User?
}

// Low-level implementations
class DatabaseUserRepository : UserRepository {
    override suspend fun findById(id: String): User? {
        // Database implementation
        return null
    }
    
    override suspend fun save(user: User): User {
        // Database save
        return user
    }
    
    override suspend fun findByEmail(email: String): User? {
        // Database query
        return null
    }
}

class InMemoryUserRepository : UserRepository {
    private val users = mutableMapOf<String, User>()
    
    override suspend fun findById(id: String): User? {
        return users[id]
    }
    
    override suspend fun save(user: User): User {
        users[user.id] = user
        return user
    }
    
    override suspend fun findByEmail(email: String): User? {
        return users.values.find { it.email == email }
    }
}

// High-level service depends on abstraction
class UserService(
    private val userRepository: UserRepository,
    private val emailValidator: EmailValidator
) {
    suspend fun createUser(name: String, email: String): Result<User> {
        if (!emailValidator.isValid(email)) {
            return Result.failure(IllegalArgumentException("Invalid email"))
        }
        
        val existingUser = userRepository.findByEmail(email)
        if (existingUser != null) {
            return Result.failure(IllegalArgumentException("User already exists"))
        }
        
        val user = User(
            id = generateId(),
            name = name,
            email = email
        )
        
        val savedUser = userRepository.save(user)
        return Result.success(savedUser)
    }
    
    private fun generateId(): String = java.util.UUID.randomUUID().toString()
}

data class User(
    val id: String,
    val name: String,
    val email: String
)
```

#### Using Kotlin's Delegation
```kotlin
// Kotlin's delegation can help implement DIP elegantly
interface Logger {
    fun log(message: String)
}

class ConsoleLogger : Logger {
    override fun log(message: String) {
        println("Console: $message")
    }
}

class FileLogger : Logger {
    override fun log(message: String) {
        // Write to file
        println("File: $message")
    }
}

// Service that delegates logging
class PaymentService(
    private val logger: Logger
) : Logger by logger {
    
    fun processPayment(amount: Double) {
        log("Processing payment of $amount")
        // Payment logic
        log("Payment processed successfully")
    }
}
```

### Interview Explanation
**"DIP means depending on interfaces, not concrete classes. For example, instead of OrderService directly creating EmailService, I inject a NotificationService interface. This makes the code testable - I can inject a mock for testing - and flexible - I can easily switch from email to SMS notifications without changing OrderService."**

---

## Interview Strategy & Tips

### 1. Structure Your Answer
**Use this format for each principle:**
1. **Definition** (1 sentence)
2. **Simple example** (code violation)
3. **Corrected example** (following the principle)
4. **Real-world benefit** (why it matters)

### 2. Common Interview Questions & Answers

#### "Explain SOLID principles"
**Answer Template:**
"SOLID principles are five design guidelines that make code more maintainable and flexible:
- **SRP**: Each class has one job
- **OCP**: Add features without changing existing code
- **LSP**: Subclasses should work wherever parent classes work
- **ISP**: Use small, focused interfaces
- **DIP**: Depend on interfaces, not implementations

Let me give you an example of [pick one principle and demonstrate]..."

#### "Which SOLID principle is most important?"
**Good Answer:**
"They're all interconnected, but I'd say **Dependency Inversion** is foundational because it enables testing, loose coupling, and makes the other principles easier to follow. When you depend on abstractions, you naturally create smaller interfaces (ISP), single-purpose classes (SRP), and extensible designs (OCP)."

#### "How do SOLID principles help in testing?"
**Answer:**
"SOLID principles make code highly testable:
- **SRP**: Small classes are easier to test
- **DIP**: You can inject mocks/stubs for dependencies
- **ISP**: You only need to mock what you use
- **OCP**: New features don't break existing tests
- **LSP**: Substitutable objects work reliably in tests"

### 3. Kotlin-Specific Points to Mention

#### Sealed Classes and OCP
```kotlin
sealed class Result<T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Error<T>(val exception: Throwable) : Result<T>()
    data class Loading<T>(val progress: Int = 0) : Result<T>()
}

// Easy to add new states without modifying existing code
```

#### Extension Functions and ISP
```kotlin
// Add functionality without modifying interfaces
fun List<String>.printAll() {
    forEach { println(it) }
}
```

#### Data Classes and SRP
```kotlin
// Kotlin's data classes naturally follow SRP
data class User(val id: String, val name: String, val email: String)
```

### 4. Red Flags to Avoid

❌ **Don't say:**
- "I always follow all SOLID principles"
- "SOLID principles slow down development"
- "They're just academic concepts"

✅ **Do say:**
- "I apply SOLID principles when they add value"
- "They help with long-term maintainability"
- "I balance principles with pragmatic solutions"

### 5. Practical Examples to Prepare

**Be ready to discuss:**
1. **Android Development**: How SOLID helps with Activities, Fragments, ViewModels
2. **API Design**: Creating maintainable REST services
3. **Testing**: How principles enable better unit testing
4. **Team Collaboration**: How SOLID reduces merge conflicts

---

## Real-World Industry Applications

### 1. Android Development

#### MVVM with SOLID
```kotlin
// SRP: Separate concerns
data class User(val id: String, val name: String)

// DIP: Repository pattern
interface UserRepository {
    suspend fun getUsers(): List<User>
}

class RemoteUserRepository(
    private val apiService: ApiService
) : UserRepository {
    override suspend fun getUsers(): List<User> {
        return apiService.getUsers()
    }
}

// SRP: ViewModel only handles UI logic
class UserViewModel(
    private val userRepository: UserRepository
) : ViewModel() {
    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> = _users
    
    fun loadUsers() {
        viewModelScope.launch {
            _users.value = userRepository.getUsers()
        }
    }
}
```

### 2. Microservices Architecture

#### Service Layer with SOLID
```kotlin
// ISP: Focused service interfaces
interface UserService {
    suspend fun createUser(request: CreateUserRequest): User
    suspend fun getUserById(id: String): User?
}

interface NotificationService {
    suspend fun sendWelcomeEmail(user: User)
}

// SRP: Each service has one responsibility
class UserServiceImpl(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) : UserService {
    
    override suspend fun createUser(request: CreateUserRequest): User {
        val encodedPassword = passwordEncoder.encode(request.password)
        val user = User(
            id = generateId(),
            email = request.email,
            passwordHash = encodedPassword
        )
        return userRepository.save(user)
    }
    
    override suspend fun getUserById(id: String): User? {
        return userRepository.findById(id)
    }
}
```

### 3. Testing Strategy

#### SOLID Enables Better Testing
```kotlin
class UserServiceTest {
    
    @Test
    fun `should create user with encoded password`() = runTest {
        // Arrange - DIP allows easy mocking
        val mockRepository = mockk<UserRepository>()
        val mockEncoder = mockk<PasswordEncoder>()
        
        every { mockEncoder.encode("password123") } returns "encoded_password"
        coEvery { mockRepository.save(any()) } returns mockUser
        
        val userService = UserServiceImpl(mockRepository, mockEncoder)
        
        // Act
        val result = userService.createUser(
            CreateUserRequest("test@example.com", "password123")
        )
        
        // Assert
        assertEquals("encoded_password", result.passwordHash)
        coVerify { mockRepository.save(any()) }
    }
}
```

### 4. Performance Considerations

#### When to Apply SOLID
```kotlin
// Sometimes pragmatism over purity
class SimpleCache<K, V> {
    private val cache = mutableMapOf<K, V>()
    
    // Violates SRP but acceptable for simple use cases
    fun get(key: K): V? = cache[key]
    fun put(key: K, value: V) { cache[key] = value }
    fun clear() { cache.clear() }
    fun size(): Int = cache.size
}

// For complex scenarios, apply SOLID
interface Cache<K, V> {
    fun get(key: K): V?
    fun put(key: K, value: V)
}

interface CacheMetrics {
    fun getHitRate(): Double
    fun getCacheSize(): Int
}

class LRUCache<K, V>(
    private val maxSize: Int
) : Cache<K, V>, CacheMetrics {
    // Complex implementation with proper separation
}
```

---

## Summary for Interviews

### Quick Reference Card

| Principle | One-Line Explanation | Kotlin Feature |
|-----------|---------------------|----------------|
| **SRP** | One class, one job | Data classes |
| **OCP** | Extend, don't modify | Sealed classes, Extension functions |
| **LSP** | Subclasses must be substitutable | Proper inheritance |
| **ISP** | Small, focused interfaces | Interface segregation |
| **DIP** | Depend on abstractions | Dependency injection |

### Key Takeaways for Interviewers

1. **SOLID principles improve code quality** by making it more maintainable, testable, and flexible
2. **Kotlin features naturally support SOLID** through data classes, sealed classes, and extension functions
3. **Apply pragmatically** - not every simple class needs perfect SOLID compliance
4. **Focus on long-term benefits** - easier testing, reduced bugs, faster feature development
5. **Real-world impact** - better team collaboration, easier onboarding, reduced technical debt

### Final Interview Tip
**Always connect principles to business value**: "Following SOLID principles means we can add new features faster, have fewer bugs in production, and onboard new team members more easily - which directly impacts our delivery timeline and product quality."