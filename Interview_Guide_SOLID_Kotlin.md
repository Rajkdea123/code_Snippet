# SOLID Principles Interview Guide - Kotlin

## Quick Reference for Interviews

### 30-Second Elevator Pitch
*"SOLID principles are five design guidelines that help create maintainable, testable, and scalable software. In Kotlin, they're especially important because of the language's strong type system and object-oriented features. I use them daily to write cleaner code and make my applications more robust."*

---

## Interview Question Bank

### 1. "What are SOLID principles?"

**Perfect Answer Structure:**
```
1. Definition (10 seconds)
2. List all five (15 seconds)  
3. Brief benefit (5 seconds)
4. Personal experience (10 seconds)
```

**Sample Answer:**
*"SOLID principles are five design principles that help create maintainable software. They are: Single Responsibility - each class has one job; Open/Closed - open for extension, closed for modification; Liskov Substitution - subclasses should be replaceable; Interface Segregation - don't force unnecessary dependencies; and Dependency Inversion - depend on abstractions. These principles make code easier to test, maintain, and extend. In my Kotlin projects, I especially use SRP and DIP to create clean architecture."*

### 2. "Explain Single Responsibility Principle with an example"

**Answer Template:**
```
1. Definition
2. Real-world analogy
3. Code example (bad vs good)
4. Benefits
```

**Sample Answer:**
*"SRP means each class should have only one reason to change. Think of it like a restaurant - the chef cooks, the waiter serves, and the cashier handles payments. Each has one clear job.*

*In Kotlin, a bad example would be a User class that handles user data, database operations, email sending, and validation. A good example separates these into User data class, UserRepository for database operations, EmailService for emails, and UserValidator for validation.*

*This makes the code easier to test, maintain, and understand because each class has a single, clear purpose."*

### 3. "How do you apply Open/Closed Principle in Kotlin?"

**Answer Template:**
```
1. Definition
2. Kotlin-specific features (interfaces, sealed classes)
3. Example
4. Benefits
```

**Sample Answer:**
*"OCP means you should be able to add new features without changing existing code. In Kotlin, I use interfaces and sealed classes to achieve this.*

*For example, if I have a payment system, I create a PaymentProcessor interface. Then I can add new payment methods like CreditCardProcessor or PayPalProcessor without modifying the existing code. The main payment service depends on the interface, not concrete implementations.*

*Kotlin's sealed classes are also great for this - you can add new types without changing the existing when expressions."*

### 4. "What's the difference between industry and interview understanding of SOLID?"

**Answer Template:**
```
1. Interview level (theoretical)
2. Industry level (practical)
3. Personal experience
4. How you bridge the gap
```

**Sample Answer:**
*"In interviews, I focus on clear definitions and simple examples that demonstrate understanding. I use analogies and show I can identify violations.*

*In industry, it's more about practical application - using dependency injection frameworks like Dagger or Koin, applying SOLID in existing codebases, and making trade-offs between perfect design and delivery timelines.*

*I've learned that while SOLID principles are important, you shouldn't over-engineer simple solutions. Sometimes a small violation is acceptable if it makes the code more readable or delivers value faster."*

---

## Common Follow-up Questions

### "Can you give an example of when you violated SOLID principles?"

**Answer Structure:**
```
1. Acknowledge the mistake
2. Describe the situation
3. Explain the problem
4. Show the solution
5. What you learned
```

**Sample Answer:**
*"Yes, in one of my early projects, I created a UserManager class that handled user authentication, profile management, email sending, and database operations. This violated SRP because the class had multiple responsibilities.*

*The problem was that when I needed to change the email logic, I risked breaking the authentication code. Also, testing was difficult because I had to mock multiple dependencies.*

*I refactored it by separating concerns: User data class, AuthService for authentication, ProfileService for profile management, EmailService for emails, and UserRepository for database operations.*

*This taught me that while it might seem easier to put everything in one class initially, it becomes a maintenance nightmare as the project grows."*

### "How do SOLID principles help with testing?"

**Answer Structure:**
```
1. SRP - focused tests
2. OCP - easy mocking
3. LSP - consistent behavior
4. ISP - simple mocks
5. DIP - dependency injection
```

**Sample Answer:**
*"SOLID principles make testing much easier. SRP means each class has one responsibility, so tests are focused and simple. OCP allows me to easily mock interfaces for testing without changing existing code.*

*LSP ensures that subclasses behave consistently with their parent classes, so I can test with any implementation. ISP means smaller interfaces are easier to mock and test.*

*DIP is probably the most important for testing - dependency injection makes it easy to inject test doubles. In Kotlin, I use frameworks like MockK for mocking and Dagger or Koin for dependency injection."*

---

## Kotlin-Specific SOLID Examples

### 1. Using Data Classes for SRP
```kotlin
// Good SRP with data classes
data class User(val id: String, val name: String, val email: String)
data class UserPreferences(val userId: String, val theme: String, val language: String)

class UserService {
    fun createUser(user: User) { /* ... */ }
}

class UserPreferencesService {
    fun updatePreferences(preferences: UserPreferences) { /* ... */ }
}
```

### 2. Using Sealed Classes for OCP
```kotlin
sealed class PaymentMethod {
    object CreditCard : PaymentMethod()
    object PayPal : PaymentMethod()
    object BankTransfer : PaymentMethod()
}

class PaymentProcessor {
    fun processPayment(amount: Double, method: PaymentMethod) {
        when (method) {
            is PaymentMethod.CreditCard -> processCreditCard(amount)
            is PaymentMethod.PayPal -> processPayPal(amount)
            is PaymentMethod.BankTransfer -> processBankTransfer(amount)
        }
    }
}
```

### 3. Using Extension Functions for ISP
```kotlin
interface Drawable {
    fun draw()
}

interface Resizable {
    fun resize(factor: Double)
}

class Circle : Drawable, Resizable {
    override fun draw() { /* ... */ }
    override fun resize(factor: Double) { /* ... */ }
}

// Extension function for additional functionality
fun Circle.rotate(degrees: Double) {
    println("Rotating circle by $degrees degrees")
}
```

---

## Red Flags to Avoid

### ❌ Don't Say These Things:
- *"I always follow SOLID principles perfectly"* (shows lack of experience)
- *"SOLID principles are always the best approach"* (shows inflexibility)
- *"I've never violated SOLID principles"* (unrealistic)
- *"SOLID principles are just theoretical"* (shows lack of understanding)

### ✅ Say These Instead:
- *"I apply SOLID principles where they add value"*
- *"I've learned to balance perfect design with practical constraints"*
- *"I use SOLID principles as guidelines, not rigid rules"*
- *"I've made mistakes with SOLID principles and learned from them"*

---

## Industry vs Interview Approach

### Interview Level (What to Focus On):
- **Clear definitions** and understanding
- **Simple examples** that are easy to explain
- **Real-world analogies** to demonstrate understanding
- **Problem identification** and solution approach
- **Confidence in explanation** and communication

### Industry Level (What You Actually Do):
- **Practical implementation** with real-world constraints
- **Performance considerations** and optimization
- **Testing strategies** and mocking
- **Dependency injection** frameworks
- **Architecture patterns** and team collaboration
- **Refactoring** existing codebases
- **Making trade-offs** between perfect design and delivery

---

## Quick Memory Aids

### SOLID Acronym:
- **S** - Single job per class
- **O** - Open for extension, closed for modification
- **L** - Like-for-like substitution
- **I** - Interface segregation (small interfaces)
- **D** - Depend on abstractions

### Real-world Analogies:
- **SRP**: Restaurant roles (chef, waiter, cashier)
- **OCP**: USB ports (plug in any device)
- **LSP**: Vehicles (car, truck, motorcycle)
- **ISP**: Swiss Army knife (use only needed tools)
- **DIP**: Universal charger (works with any device)

### Kotlin Features for SOLID:
- **Data classes** for SRP
- **Interfaces** for DIP and ISP
- **Sealed classes** for OCP
- **Extension functions** for ISP
- **Dependency injection** for DIP

---

## Practice Questions

### Easy Level:
1. What does SRP stand for?
2. Give an example of a class that violates SRP.
3. How do interfaces help with DIP?

### Medium Level:
1. Explain OCP with a Kotlin example.
2. How does LSP relate to inheritance?
3. Why is ISP important for testing?

### Hard Level:
1. How would you refactor a legacy codebase to follow SOLID principles?
2. When might you choose to violate a SOLID principle?
3. How do SOLID principles relate to Clean Architecture?

---

## Final Tips for Interviews

1. **Start simple**: Begin with basic definitions before diving into complex examples
2. **Use analogies**: They help interviewers understand your thinking process
3. **Show experience**: Mention real projects where you applied these principles
4. **Be honest**: Admit when you've made mistakes and what you learned
5. **Ask questions**: Show interest in how the company applies these principles
6. **Practice**: Prepare 2-3 examples for each principle that you can explain clearly

Remember: The goal is to show that you understand these principles and can apply them practically, not to demonstrate perfect theoretical knowledge.