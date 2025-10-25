/**
 * SOLID Principles - Executable Kotlin Examples
 * Run this file to see all SOLID principles in action
 */

import kotlin.math.PI

// ============================================================================
// 1. SINGLE RESPONSIBILITY PRINCIPLE (SRP)
// ============================================================================

println("=" .repeat(70))
println("1. SINGLE RESPONSIBILITY PRINCIPLE (SRP)")
println("=" .repeat(70))

// ❌ BAD Example
class UserBad(val name: String, val email: String) {
    fun saveToDatabase() {
        println("Saving user to database...")
    }
    
    fun sendEmail(message: String) {
        println("Sending email to $email: $message")
    }
    
    fun generateReport(): String {
        return "User Report for $name"
    }
}

// ✅ GOOD Example
data class User(val name: String, val email: String)

class UserRepository {
    fun save(user: User) {
        println("✓ Saving ${user.name} to database...")
    }
}

class EmailService {
    fun sendEmail(user: User, message: String) {
        println("✓ Sending email to ${user.email}: $message")
    }
}

class ReportGenerator {
    fun generateUserReport(user: User): String {
        return "✓ User Report for ${user.name}"
    }
}

// Demo SRP
println("\n--- SRP in Action ---")
val user = User("Alice", "alice@example.com")
val repository = UserRepository()
val emailService = EmailService()
val reportGen = ReportGenerator()

repository.save(user)
emailService.sendEmail(user, "Welcome!")
println(reportGen.generateUserReport(user))

// ============================================================================
// 2. OPEN/CLOSED PRINCIPLE (OCP)
// ============================================================================

println("\n" + "=" .repeat(70))
println("2. OPEN/CLOSED PRINCIPLE (OCP)")
println("=" .repeat(70))

// ✅ GOOD Example - Open for extension, closed for modification
interface Shape {
    fun calculateArea(): Double
    fun name(): String
}

class Circle(private val radius: Double) : Shape {
    override fun calculateArea(): Double = PI * radius * radius
    override fun name(): String = "Circle"
}

class Rectangle(private val width: Double, private val height: Double) : Shape {
    override fun calculateArea(): Double = width * height
    override fun name(): String = "Rectangle"
}

class Triangle(private val base: Double, private val height: Double) : Shape {
    override fun calculateArea(): Double = 0.5 * base * height
    override fun name(): String = "Triangle"
}

// New shape added WITHOUT modifying AreaCalculator
class Pentagon(private val side: Double) : Shape {
    override fun calculateArea(): Double = 1.72 * side * side
    override fun name(): String = "Pentagon"
}

class AreaCalculator {
    fun calculateTotalArea(shapes: List<Shape>): Double {
        return shapes.sumOf { it.calculateArea() }
    }
    
    fun printAreas(shapes: List<Shape>) {
        shapes.forEach { 
            println("✓ ${it.name()}: Area = ${"%.2f".format(it.calculateArea())}")
        }
    }
}

// Demo OCP
println("\n--- OCP in Action ---")
val shapes = listOf(
    Circle(5.0),
    Rectangle(4.0, 6.0),
    Triangle(3.0, 4.0),
    Pentagon(5.0)
)

val calculator = AreaCalculator()
calculator.printAreas(shapes)
println("Total Area: ${"%.2f".format(calculator.calculateTotalArea(shapes))}")

// ============================================================================
// 3. LISKOV SUBSTITUTION PRINCIPLE (LSP)
// ============================================================================

println("\n" + "=" .repeat(70))
println("3. LISKOV SUBSTITUTION PRINCIPLE (LSP)")
println("=" .repeat(70))

// ✅ GOOD Example - Proper abstraction hierarchy
interface Bird {
    fun eat()
    fun move()
}

interface FlyingBird : Bird {
    fun fly()
}

class Sparrow : FlyingBird {
    override fun eat() = println("✓ Sparrow eating seeds")
    override fun move() = println("✓ Sparrow flying around")
    override fun fly() = println("✓ Sparrow flying high!")
}

class Eagle : FlyingBird {
    override fun eat() = println("✓ Eagle eating prey")
    override fun move() = println("✓ Eagle soaring")
    override fun fly() = println("✓ Eagle flying majestically!")
}

class Penguin : Bird {
    override fun eat() = println("✓ Penguin eating fish")
    override fun move() = println("✓ Penguin swimming or walking")
}

class Ostrich : Bird {
    override fun eat() = println("✓ Ostrich eating plants")
    override fun move() = println("✓ Ostrich running fast")
}

// Functions that work with LSP
fun makeBirdEat(bird: Bird) {
    bird.eat()
}

fun makeBirdFly(bird: FlyingBird) {
    bird.fly() // Type-safe: only flying birds accepted
}

// Demo LSP
println("\n--- LSP in Action ---")
val birds: List<Bird> = listOf(Sparrow(), Eagle(), Penguin(), Ostrich())
println("All birds can eat:")
birds.forEach { makeBirdEat(it) }

println("\nOnly flying birds can fly:")
val flyingBirds: List<FlyingBird> = listOf(Sparrow(), Eagle())
flyingBirds.forEach { makeBirdFly(it) }

// ============================================================================
// 4. INTERFACE SEGREGATION PRINCIPLE (ISP)
// ============================================================================

println("\n" + "=" .repeat(70))
println("4. INTERFACE SEGREGATION PRINCIPLE (ISP)")
println("=" .repeat(70))

// ✅ GOOD Example - Segregated interfaces
interface Workable {
    fun work()
}

interface Eatable {
    fun eat()
}

interface Sleepable {
    fun sleep()
}

interface Chargeable {
    fun charge()
}

class HumanWorker(val name: String) : Workable, Eatable, Sleepable {
    override fun work() = println("✓ $name is working")
    override fun eat() = println("✓ $name is eating lunch")
    override fun sleep() = println("✓ $name is sleeping")
}

class RobotWorker(val model: String) : Workable, Chargeable {
    override fun work() = println("✓ Robot $model is working 24/7")
    override fun charge() = println("✓ Robot $model is charging battery")
}

class AIAssistant(val name: String) : Workable {
    override fun work() = println("✓ AI $name is processing data")
}

// Demo ISP
println("\n--- ISP in Action ---")
val human = HumanWorker("Bob")
val robot = RobotWorker("R2D2")
val ai = AIAssistant("GPT")

println("Human worker:")
human.work()
human.eat()
human.sleep()

println("\nRobot worker:")
robot.work()
robot.charge()

println("\nAI assistant:")
ai.work()

// ============================================================================
// 5. DEPENDENCY INVERSION PRINCIPLE (DIP)
// ============================================================================

println("\n" + "=" .repeat(70))
println("5. DEPENDENCY INVERSION PRINCIPLE (DIP)")
println("=" .repeat(70))

// ✅ GOOD Example - Depend on abstractions
interface Database {
    fun save(data: String)
    fun fetch(id: String): String
}

class MySQLDatabase : Database {
    override fun save(data: String) {
        println("✓ Saving to MySQL: $data")
    }
    
    override fun fetch(id: String): String {
        return "MySQL data for $id"
    }
}

class PostgreSQLDatabase : Database {
    override fun save(data: String) {
        println("✓ Saving to PostgreSQL: $data")
    }
    
    override fun fetch(id: String): String {
        return "PostgreSQL data for $id"
    }
}

class MongoDatabase : Database {
    override fun save(data: String) {
        println("✓ Saving to MongoDB: $data")
    }
    
    override fun fetch(id: String): String {
        return "MongoDB data for $id"
    }
}

// High-level module depends on abstraction
class UserService(private val database: Database) {
    fun createUser(userName: String) {
        database.save("User: $userName")
    }
    
    fun getUser(userId: String): String {
        return database.fetch(userId)
    }
}

// Notification example
interface NotificationService {
    fun send(message: String)
}

class EmailNotification : NotificationService {
    override fun send(message: String) {
        println("✓ Email sent: $message")
    }
}

class SMSNotification : NotificationService {
    override fun send(message: String) {
        println("✓ SMS sent: $message")
    }
}

class PushNotification : NotificationService {
    override fun send(message: String) {
        println("✓ Push notification sent: $message")
    }
}

class NotificationManager(private val notificationService: NotificationService) {
    fun notify(message: String) {
        notificationService.send(message)
    }
}

// Demo DIP
println("\n--- DIP in Action ---")

println("Different database implementations:")
val mysqlService = UserService(MySQLDatabase())
val postgresService = UserService(PostgreSQLDatabase())
val mongoService = UserService(MongoDatabase())

mysqlService.createUser("John")
postgresService.createUser("Jane")
mongoService.createUser("Bob")

println("\nDifferent notification implementations:")
val emailManager = NotificationManager(EmailNotification())
val smsManager = NotificationManager(SMSNotification())
val pushManager = NotificationManager(PushNotification())

emailManager.notify("Welcome to our app!")
smsManager.notify("Your verification code is 1234")
pushManager.notify("You have a new message")

// ============================================================================
// BONUS: Real-World Scenario - E-Commerce System
// ============================================================================

println("\n" + "=" .repeat(70))
println("BONUS: Real-World E-Commerce System (All SOLID Principles)")
println("=" .repeat(70))

// Domain Models (SRP)
data class Product(val id: String, val name: String, val price: Double)
data class Order(val orderId: String, val products: List<Product>, val totalAmount: Double)

// Payment Abstraction (DIP + OCP)
interface PaymentProcessor {
    fun processPayment(amount: Double): Boolean
    fun refund(amount: Double): Boolean
}

class CreditCardProcessor : PaymentProcessor {
    override fun processPayment(amount: Double): Boolean {
        println("✓ Processing $${amount} via Credit Card")
        return true
    }
    
    override fun refund(amount: Double): Boolean {
        println("✓ Refunding $${amount} to Credit Card")
        return true
    }
}

class PayPalProcessor : PaymentProcessor {
    override fun processPayment(amount: Double): Boolean {
        println("✓ Processing $${amount} via PayPal")
        return true
    }
    
    override fun refund(amount: Double): Boolean {
        println("✓ Refunding $${amount} to PayPal")
        return true
    }
}

class CryptoProcessor : PaymentProcessor {
    override fun processPayment(amount: Double): Boolean {
        println("✓ Processing $${amount} via Cryptocurrency")
        return true
    }
    
    override fun refund(amount: Double): Boolean {
        println("✓ Refunding $${amount} to Crypto Wallet")
        return true
    }
}

// Notification interfaces (ISP)
interface OrderNotifier {
    fun notifyOrderPlaced(order: Order)
}

interface ShippingNotifier {
    fun notifyShipped(order: Order)
}

// Concrete notification implementations
class CustomerNotificationService : OrderNotifier, ShippingNotifier {
    override fun notifyOrderPlaced(order: Order) {
        println("✓ Customer notified: Order ${order.orderId} placed successfully")
    }
    
    override fun notifyShipped(order: Order) {
        println("✓ Customer notified: Order ${order.orderId} has been shipped")
    }
}

// Order Service (DIP + SRP)
class OrderService(
    private val paymentProcessor: PaymentProcessor,
    private val orderNotifier: OrderNotifier
) {
    fun placeOrder(order: Order): Boolean {
        println("\n--- Processing Order ${order.orderId} ---")
        
        // Process payment
        val paymentSuccess = paymentProcessor.processPayment(order.totalAmount)
        
        if (paymentSuccess) {
            // Notify customer
            orderNotifier.notifyOrderPlaced(order)
            println("✓ Order ${order.orderId} completed successfully!")
            return true
        } else {
            println("✗ Order ${order.orderId} failed - payment unsuccessful")
            return false
        }
    }
}

// Demo E-Commerce System
println("\n--- E-Commerce System Demo ---")

val products = listOf(
    Product("P1", "Laptop", 1200.0),
    Product("P2", "Mouse", 25.0),
    Product("P3", "Keyboard", 75.0)
)

val order1 = Order("ORD-001", products, 1300.0)
val order2 = Order("ORD-002", products, 1300.0)
val order3 = Order("ORD-003", products, 1300.0)

val notificationService = CustomerNotificationService()

// Same order processed with different payment methods (DIP in action)
println("\nOrder with Credit Card:")
val creditCardService = OrderService(CreditCardProcessor(), notificationService)
creditCardService.placeOrder(order1)

println("\nOrder with PayPal:")
val paypalService = OrderService(PayPalProcessor(), notificationService)
paypalService.placeOrder(order2)

println("\nOrder with Cryptocurrency:")
val cryptoService = OrderService(CryptoProcessor(), notificationService)
cryptoService.placeOrder(order3)

println("\n" + "=" .repeat(70))
println("All SOLID Principles Demonstrated Successfully! ✓")
println("=" .repeat(70))
