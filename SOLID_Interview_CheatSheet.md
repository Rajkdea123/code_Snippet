# SOLID Principles - Interview Cheat Sheet 🎯

## Quick Memory Aid: "SOLID"

**S** - Single Responsibility  
**O** - Open/Closed  
**L** - Liskov Substitution  
**I** - Interface Segregation  
**D** - Dependency Inversion

---

## 1-Minute Elevator Pitch for Each Principle

### 🔹 Single Responsibility Principle (SRP)
**One-liner**: *"One class, one job, one reason to change."*

**Explain**: "A class should focus on a single responsibility. For example, a User class should only represent user data, not handle database operations or send emails. We separate these into UserRepository and EmailService."

**When interviewer asks "Why?"**: "Makes code easier to maintain, test, and modify. When email logic changes, I only touch EmailService, not User."

---

### 🔹 Open/Closed Principle (OCP)
**One-liner**: *"Open for extension, closed for modification."*

**Explain**: "You should be able to add new features without changing existing code. We achieve this using interfaces and polymorphism. For example, when adding a new payment method, we don't modify the payment processor—we just add a new class implementing the PaymentProcessor interface."

**When interviewer asks "Why?"**: "Prevents breaking existing, tested code. New features don't introduce bugs in old features."

---

### 🔹 Liskov Substitution Principle (LSP)
**One-liner**: *"Subclasses should be drop-in replacements for their parent classes."*

**Explain**: "If you have a parent class Bird with a fly() method, don't create a Penguin subclass that throws an exception when fly() is called. Instead, separate the concept—have FlyingBird and NonFlyingBird interfaces."

**When interviewer asks "Why?"**: "Ensures polymorphism works correctly. You can use any subclass without unexpected behavior or runtime errors."

---

### 🔹 Interface Segregation Principle (ISP)
**One-liner**: *"Many small, focused interfaces are better than one large interface."*

**Explain**: "Don't force classes to implement methods they don't use. Instead of one Worker interface with work(), eat(), and sleep(), split it into Workable, Eatable, and Sleepable. Then a Robot can implement only Workable without needing dummy eat() and sleep() methods."

**When interviewer asks "Why?"**: "Keeps classes lean, reduces coupling, and prevents implementing unused methods."

---

### 🔹 Dependency Inversion Principle (DIP)
**One-liner**: *"Depend on abstractions, not concrete implementations."*

**Explain**: "High-level classes shouldn't depend on low-level classes directly. Both should depend on interfaces. For example, UserService should depend on a Database interface, not directly on MySQLDatabase. This way, I can inject PostgreSQL or MongoDB without changing UserService."

**When interviewer asks "Why?"**: "Makes code testable with mocks, flexible to swap implementations, and reduces tight coupling."

---

## 🎤 Interview Response Template

### When asked: "Explain [Principle]"

1. **Definition** (10 seconds)
   > "[One-liner definition]"

2. **Simple Example** (30 seconds)
   > "For example, [concrete scenario]..."

3. **Code Snippet** (if whiteboard/code editor available)
   > Show violation vs. correct implementation

4. **Benefit** (10 seconds)
   > "This helps with [maintainability/testability/flexibility] because..."

---

## ⚡ Quick Code Examples (Memorize These!)

### SRP - Quick Example
```kotlin
// Bad: Multiple responsibilities
class User {
    fun save() { /* DB logic */ }
    fun sendEmail() { /* Email logic */ }
}

// Good: Single responsibility
class User(val name: String)
class UserRepository { fun save(user: User) }
class EmailService { fun sendEmail(user: User) }
```

### OCP - Quick Example
```kotlin
// Bad: Modify for each new shape
fun calculateArea(shape: Any): Double = when(shape) {
    is Circle -> /* ... */
    is Rectangle -> /* ... */
    // Add new case for triangle - MODIFICATION!
}

// Good: Extend without modification
interface Shape { fun area(): Double }
class Circle(val r: Double): Shape { 
    override fun area() = Math.PI * r * r 
}
// Add new shape without touching existing code
class Triangle(val b: Double, val h: Double): Shape {
    override fun area() = 0.5 * b * h
}
```

### LSP - Quick Example
```kotlin
// Bad: Breaks substitution
open class Bird { open fun fly() {} }
class Penguin: Bird() { 
    override fun fly() { throw Exception() } // BREAKS LSP
}

// Good: Proper hierarchy
interface FlyingBird { fun fly() }
interface Bird { fun eat() }
class Sparrow: FlyingBird, Bird
class Penguin: Bird // No fly method
```

### ISP - Quick Example
```kotlin
// Bad: Fat interface
interface Worker {
    fun work()
    fun eat()
    fun sleep()
}
class Robot: Worker {
    override fun eat() { throw Exception() } // Forced!
}

// Good: Segregated interfaces
interface Workable { fun work() }
interface Eatable { fun eat() }
class Robot: Workable { override fun work() {} }
class Human: Workable, Eatable
```

### DIP - Quick Example
```kotlin
// Bad: Tight coupling
class UserService {
    private val db = MySQLDatabase() // TIGHT COUPLING
}

// Good: Depend on abstraction
interface Database { fun save(data: String) }
class MySQLDatabase: Database
class UserService(private val db: Database) // Flexible!
```

---

## 💬 Common Interview Questions & Answers

### Q: "Which SOLID principle is most important?"
**Answer**: "It depends on the context, but I'd say SRP and DIP are foundational. SRP keeps code organized from the start, while DIP enables testing and flexibility. In my experience, violating these causes the most long-term maintenance issues."

### Q: "Can you give a real example from your projects?"
**Answer Template**:
- "In [project name], we had [problem]"
- "I applied [principle] by [specific action]"
- "This resulted in [concrete benefit]"

**Example**: "In our payment system, we initially had hardcoded Stripe logic. I applied DIP by creating a PaymentProcessor interface. This let us easily add PayPal without touching existing code, and made testing much easier with mock implementations."

### Q: "Isn't SOLID over-engineering for small projects?"
**Answer**: "SOLID principles can add abstraction layers, which might feel like overkill for small scripts. However, even in small projects, SRP and ISP cost little but pay dividends when the project grows. The key is pragmatism—apply principles where they add value, not dogmatically everywhere."

### Q: "How do SOLID principles relate to design patterns?"
**Answer**: "Design patterns often embody SOLID principles. For example:
- Strategy Pattern → OCP (add new strategies without modification)
- Decorator Pattern → OCP (extend behavior dynamically)
- Factory Pattern → DIP (depend on interfaces, not concrete classes)
- Repository Pattern → SRP + DIP (separate data access)"

---

## 🧠 Memory Tricks

### Acronym Memory Aid
**S**ingleton? No, **S**ingle job!  
**O**pen? Yes, but **C**losed too!  
**L**iskov is about safe **L**egacy substitution  
**I**nterfaces should be **S**mall (segregated)  
**D**on't **D**epend on details, depend on abstractions

### Visual Memory
- **SRP**: One box, one item
- **OCP**: A plugin system (add plugins, don't modify core)
- **LSP**: Lego blocks (any block should fit where parent fits)
- **ISP**: Multiple small doors vs. one huge door
- **DIP**: Pyramid upside-down (top and bottom both point to middle interface)

---

## ⚠️ Common Mistakes to Avoid in Interviews

1. ❌ Confusing principles (e.g., mixing up ISP and DIP)
2. ❌ Only giving abstract definitions without examples
3. ❌ Claiming to always follow SOLID 100% (be honest and pragmatic)
4. ❌ Criticizing codebases that don't follow SOLID (be diplomatic)
5. ❌ Not mentioning testability benefits (especially for DIP)

---

## ✅ Interview Success Checklist

Before the interview, make sure you can:

- [ ] Recite all 5 principles by name in order
- [ ] Give a one-liner definition for each
- [ ] Provide at least one code example for each
- [ ] Explain the real-world benefit of each
- [ ] Answer "Why does this principle matter in production?"
- [ ] Relate principles to testing and maintainability
- [ ] Give at least one personal project example
- [ ] Handle the "isn't this over-engineering?" question

---

## 🚀 Last-Minute Review (5 Minutes Before Interview)

1. **SOLID** = Single responsibility, Open/closed, Liskov, Interface segregation, Dependency inversion
2. **Key themes**: Maintainability, Testability, Flexibility
3. **Core technique**: Use interfaces and abstractions
4. **Remember**: Always provide code examples
5. **Be pragmatic**: SOLID is a guide, not a law

---

## 📱 Bonus: Relating to Android/Kotlin Frameworks

- **Hilt/Koin**: DIP (dependency injection)
- **ViewModel**: SRP (separate UI logic from UI)
- **Repository Pattern**: SRP + DIP (separate data logic)
- **Sealed Classes**: LSP (type-safe polymorphism)
- **Extension Functions**: OCP (extend without modifying)

---

## 🎯 Final Pro Tip

**Interviewer's Secret**: They're not just testing knowledge—they're testing:
1. Can you explain complex concepts simply?
2. Do you write maintainable code?
3. Can you make pragmatic decisions?

**Your approach**: Be clear, give examples, show you've used it in practice, and demonstrate pragmatism (not dogmatism).

---

**Good luck! You've got this! 💪**

Print this cheat sheet and review it before your interview. Practice explaining each principle out loud in under 60 seconds.
