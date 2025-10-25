# SOLID Principles: Industry vs Interview Approach

## Executive Summary

This document provides a comprehensive comparison of how SOLID principles are applied and discussed in industry versus interview settings, specifically for Kotlin developers.

---

## Quick Reference Table

| Aspect | Interview Level | Industry Level |
|--------|----------------|----------------|
| **Focus** | Understanding & Communication | Practical Application |
| **Examples** | Simple, clear demonstrations | Complex, real-world scenarios |
| **Depth** | Surface-level knowledge | Deep implementation details |
| **Tools** | Basic Kotlin features | Frameworks, patterns, architecture |
| **Time** | 5-15 minutes per principle | Ongoing application in projects |
| **Goal** | Demonstrate knowledge | Solve business problems |

---

## Detailed Comparison by Principle

### 1. Single Responsibility Principle (SRP)

#### Interview Level
**What you say:**
- "Each class should have only one reason to change"
- "Think of it like a restaurant - chef cooks, waiter serves"
- "Separate data, business logic, and persistence"

**Example you show:**
```kotlin
// Bad
class User {
    fun save() { /* database */ }
    fun sendEmail() { /* email */ }
    fun validate() { /* validation */ }
}

// Good
data class User(val name: String, val email: String)
class UserRepository { fun save(user: User) }
class EmailService { fun send(user: User) }
class UserValidator { fun validate(user: User) }
```

#### Industry Level
**What you actually do:**
- Apply SRP within architectural boundaries
- Use domain-driven design concepts
- Balance SRP with performance and complexity
- Refactor legacy code gradually

**Real implementation:**
```kotlin
// Domain layer
data class User(
    val id: UserId,
    val email: Email,
    val profile: UserProfile
)

// Application layer
class UserApplicationService(
    private val userRepository: UserRepository,
    private val eventPublisher: EventPublisher,
    private val userValidator: UserValidator
) {
    fun createUser(command: CreateUserCommand): UserId {
        // Business logic here
    }
}

// Infrastructure layer
class JpaUserRepository : UserRepository {
    // Database implementation
}
```

**Key Differences:**
- Interview: Simple separation
- Industry: Layered architecture with clear boundaries

---

### 2. Open/Closed Principle (OCP)

#### Interview Level
**What you say:**
- "Open for extension, closed for modification"
- "Use interfaces and polymorphism"
- "Add new features without changing existing code"

**Example you show:**
```kotlin
interface Shape {
    fun area(): Double
}

class Rectangle(val w: Double, val h: Double) : Shape {
    override fun area() = w * h
}

class Circle(val r: Double) : Shape {
    override fun area() = Math.PI * r * r
}
```

#### Industry Level
**What you actually do:**
- Use plugin architectures
- Implement strategy patterns
- Use dependency injection frameworks
- Handle configuration-driven behavior

**Real implementation:**
```kotlin
// Plugin system
interface PaymentPlugin {
    fun processPayment(amount: Money): PaymentResult
    fun isSupported(currency: Currency): Boolean
}

class PaymentProcessor(
    private val plugins: List<PaymentPlugin>
) {
    fun processPayment(amount: Money, currency: Currency): PaymentResult {
        val plugin = plugins.find { it.isSupported(currency) }
            ?: throw UnsupportedPaymentMethodException()
        return plugin.processPayment(amount)
    }
}

// Configuration-driven
@Configuration
class PaymentConfiguration {
    @Bean
    fun paymentPlugins(): List<PaymentPlugin> {
        return listOf(
            CreditCardPlugin(),
            PayPalPlugin(),
            BankTransferPlugin()
        )
    }
}
```

**Key Differences:**
- Interview: Basic polymorphism
- Industry: Plugin systems and configuration

---

### 3. Liskov Substitution Principle (LSP)

#### Interview Level
**What you say:**
- "Subclasses should be replaceable for parent classes"
- "Don't change the expected behavior"
- "Maintain the contract"

**Example you show:**
```kotlin
interface Drawable {
    fun draw()
}

class Circle : Drawable {
    override fun draw() { println("Drawing circle") }
}

class Square : Drawable {
    override fun draw() { println("Drawing square") }
}
```

#### Industry Level
**What you actually do:**
- Design robust inheritance hierarchies
- Use composition over inheritance
- Handle edge cases and error conditions
- Implement proper error handling

**Real implementation:**
```kotlin
// Robust error handling
sealed class PaymentResult {
    data class Success(val transactionId: String) : PaymentResult()
    data class Failure(val error: PaymentError) : PaymentResult()
    object Pending : PaymentResult()
}

interface PaymentMethod {
    fun processPayment(amount: Money): PaymentResult
    fun validate(): ValidationResult
    fun isAvailable(): Boolean
}

class CreditCardPayment : PaymentMethod {
    override fun processPayment(amount: Money): PaymentResult {
        return try {
            // Process payment
            PaymentResult.Success(generateTransactionId())
        } catch (e: PaymentException) {
            PaymentResult.Failure(e.toPaymentError())
        }
    }
}
```

**Key Differences:**
- Interview: Basic substitution
- Industry: Error handling and edge cases

---

### 4. Interface Segregation Principle (ISP)

#### Interview Level
**What you say:**
- "Don't force classes to implement methods they don't need"
- "Split large interfaces into smaller ones"
- "Clients should only depend on what they use"

**Example you show:**
```kotlin
// Bad
interface Worker {
    fun work()
    fun eat()
    fun sleep()
}

// Good
interface Workable { fun work() }
interface Eatable { fun eat() }
interface Sleepable { fun sleep() }
```

#### Industry Level
**What you actually do:**
- Design microservice boundaries
- Use event-driven architecture
- Implement CQRS patterns
- Handle versioning and backward compatibility

**Real implementation:**
```kotlin
// Microservice boundaries
interface UserQueryService {
    fun findUserById(id: UserId): User?
    fun findUsersByCriteria(criteria: UserCriteria): List<User>
}

interface UserCommandService {
    fun createUser(command: CreateUserCommand): UserId
    fun updateUser(command: UpdateUserCommand): Unit
    fun deleteUser(command: DeleteUserCommand): Unit
}

// Event-driven
interface UserEventPublisher {
    fun publishUserCreated(event: UserCreatedEvent)
    fun publishUserUpdated(event: UserUpdatedEvent)
}

interface UserEventSubscriber {
    fun handleUserCreated(event: UserCreatedEvent)
    fun handleUserUpdated(event: UserUpdatedEvent)
}
```

**Key Differences:**
- Interview: Interface splitting
- Industry: Service boundaries and events

---

### 5. Dependency Inversion Principle (DIP)

#### Interview Level
**What you say:**
- "Depend on abstractions, not concretions"
- "Use dependency injection"
- "High-level modules shouldn't depend on low-level modules"

**Example you show:**
```kotlin
interface Database {
    fun save(data: String)
}

class UserService(private val db: Database) {
    fun saveUser(user: User) {
        db.save(user.toString())
    }
}
```

#### Industry Level
**What you actually do:**
- Use dependency injection frameworks
- Implement hexagonal architecture
- Handle configuration and environment differences
- Manage lifecycle and scoping

**Real implementation:**
```kotlin
// Hexagonal architecture
interface UserRepository {
    fun save(user: User): User
    fun findById(id: UserId): User?
}

interface UserEventPublisher {
    fun publish(event: UserEvent)
}

// Application service
class UserApplicationService(
    private val userRepository: UserRepository,
    private val eventPublisher: UserEventPublisher,
    private val userValidator: UserValidator
) {
    fun createUser(command: CreateUserCommand): UserId {
        // Business logic
    }
}

// Infrastructure
@Repository
class JpaUserRepository : UserRepository {
    // JPA implementation
}

@Configuration
class UserConfiguration {
    @Bean
    fun userService(
        userRepository: UserRepository,
        eventPublisher: UserEventPublisher
    ): UserApplicationService {
        return UserApplicationService(userRepository, eventPublisher, UserValidator())
    }
}
```

**Key Differences:**
- Interview: Basic dependency injection
- Industry: Frameworks and architectural patterns

---

## Practical Differences in Application

### Interview Context
**Time Constraints:**
- 5-15 minutes per principle
- Focus on clear communication
- Simple examples that demonstrate understanding

**What Interviewers Look For:**
- Understanding of concepts
- Ability to explain clearly
- Recognition of violations
- Basic problem-solving skills

**Common Questions:**
- "Explain SRP with an example"
- "How does OCP help with testing?"
- "What's wrong with this code?"

### Industry Context
**Real-world Constraints:**
- Legacy codebases
- Performance requirements
- Team collaboration
- Delivery deadlines
- Business requirements

**What Actually Matters:**
- Maintainable code
- Testable architecture
- Scalable solutions
- Team productivity
- Business value

**Common Challenges:**
- Refactoring existing code
- Balancing design with delivery
- Team consensus on architecture
- Handling edge cases
- Performance optimization

---

## Bridging the Gap

### From Interview to Industry
1. **Start with basics** - Master the fundamentals
2. **Practice with real projects** - Apply principles in personal projects
3. **Learn frameworks** - Understand DI, testing, and architecture patterns
4. **Read codebases** - Study how others apply these principles
5. **Make mistakes** - Learn from real-world violations

### From Industry to Interview
1. **Simplify explanations** - Focus on core concepts
2. **Use analogies** - Make complex ideas accessible
3. **Prepare examples** - Have 2-3 clear examples per principle
4. **Practice communication** - Explain without jargon
5. **Show experience** - Mention real projects and learnings

---

## Common Mistakes to Avoid

### Interview Mistakes
- Over-complicating simple explanations
- Using too much technical jargon
- Not having concrete examples ready
- Claiming perfect adherence to principles
- Not showing practical experience

### Industry Mistakes
- Over-engineering simple solutions
- Applying principles dogmatically
- Ignoring business constraints
- Not considering team capabilities
- Focusing on theory over practical value

---

## Key Takeaways

### For Interviews
1. **Master the basics** - Know definitions and simple examples
2. **Practice communication** - Explain clearly and concisely
3. **Show experience** - Mention real projects and learnings
4. **Be honest** - Admit mistakes and what you learned
5. **Ask questions** - Show interest in the company's approach

### For Industry
1. **Apply pragmatically** - Balance principles with practical constraints
2. **Focus on value** - Solve business problems, not just follow rules
3. **Consider context** - What works in one project might not work in another
4. **Learn continuously** - Stay updated with new patterns and frameworks
5. **Share knowledge** - Help team members understand and apply principles

### Universal Principles
1. **Start simple** - Don't over-engineer from the beginning
2. **Refactor gradually** - Apply principles during maintenance
3. **Write tests** - SOLID principles make testing easier
4. **Code reviews** - Catch violations early through team collaboration
5. **Learn from mistakes** - Every violation is a learning opportunity

---

## Conclusion

The key difference between interview and industry application of SOLID principles is context. In interviews, focus on demonstrating understanding and communication skills. In industry, focus on solving real business problems while maintaining code quality.

Both contexts are important for a successful career in software development. Master the fundamentals for interviews, then apply them pragmatically in your work to create value for your team and organization.