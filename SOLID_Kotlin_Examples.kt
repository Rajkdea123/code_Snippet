/**
 * SOLID Principles in Kotlin - Practical Examples
 * 
 * This file contains comprehensive examples of SOLID principles
 * implemented in Kotlin, suitable for both industry use and interview preparation.
 */

// ============================================================================
// S - SINGLE RESPONSIBILITY PRINCIPLE (SRP)
// ============================================================================

// ❌ BAD: Violates SRP - User class handles multiple responsibilities
class BadUser {
    private var name: String = ""
    private var email: String = ""
    private var password: String = ""
    
    // Database operations
    fun saveToDatabase() {
        println("Saving user to database...")
    }
    
    fun loadFromDatabase(id: String) {
        println("Loading user from database with id: $id")
    }
    
    // Email operations
    fun sendWelcomeEmail() {
        println("Sending welcome email to $email")
    }
    
    fun sendPasswordResetEmail() {
        println("Sending password reset email to $email")
    }
    
    // Validation operations
    fun validateEmail(): Boolean {
        return email.contains("@") && email.contains(".")
    }
    
    fun validatePassword(): Boolean {
        return password.length >= 8
    }
    
    // Business logic
    fun calculateUserScore(): Int {
        return name.length + email.length
    }
}

// ✅ GOOD: Separated responsibilities
data class User(
    val id: String,
    val name: String,
    val email: String,
    val password: String
)

class UserRepository {
    fun save(user: User) {
        println("Saving user ${user.id} to database...")
    }
    
    fun findById(id: String): User? {
        println("Finding user with id: $id")
        return null // Mock implementation
    }
    
    fun update(user: User) {
        println("Updating user ${user.id} in database...")
    }
    
    fun delete(id: String) {
        println("Deleting user with id: $id")
    }
}

class EmailService {
    fun sendWelcomeEmail(user: User) {
        println("Sending welcome email to ${user.email}")
    }
    
    fun sendPasswordResetEmail(user: User) {
        println("Sending password reset email to ${user.email}")
    }
    
    fun sendNotification(user: User, message: String) {
        println("Sending notification to ${user.email}: $message")
    }
}

class UserValidator {
    fun validateEmail(email: String): Boolean {
        return email.contains("@") && email.contains(".") && email.length > 5
    }
    
    fun validatePassword(password: String): Boolean {
        return password.length >= 8 && password.any { it.isDigit() }
    }
    
    fun validateName(name: String): Boolean {
        return name.isNotBlank() && name.length >= 2
    }
}

class UserScoreCalculator {
    fun calculateScore(user: User): Int {
        var score = 0
        score += user.name.length
        score += user.email.length
        if (user.email.contains("gmail.com")) score += 10
        return score
    }
}

// ============================================================================
// O - OPEN/CLOSED PRINCIPLE (OCP)
// ============================================================================

// ❌ BAD: Violates OCP - Need to modify existing code for new shapes
class BadAreaCalculator {
    fun calculateArea(shapes: List<Any>): Double {
        var totalArea = 0.0
        for (shape in shapes) {
            when (shape) {
                is Rectangle -> totalArea += shape.width * shape.height
                is Circle -> totalArea += Math.PI * shape.radius * shape.radius
                is Triangle -> totalArea += 0.5 * shape.base * shape.height
                // Adding new shape requires modifying this class
            }
        }
        return totalArea
    }
}

// ✅ GOOD: Open for extension, closed for modification
interface Shape {
    fun area(): Double
    fun perimeter(): Double
}

class Rectangle(val width: Double, val height: Double) : Shape {
    override fun area(): Double = width * height
    override fun perimeter(): Double = 2 * (width + height)
}

class Circle(val radius: Double) : Shape {
    override fun area(): Double = Math.PI * radius * radius
    override fun perimeter(): Double = 2 * Math.PI * radius
}

class Triangle(val base: Double, val height: Double, val side1: Double, val side2: Double) : Shape {
    override fun area(): Double = 0.5 * base * height
    override fun perimeter(): Double = base + side1 + side2
}

// Easy to add new shapes without modifying existing code
class Square(val side: Double) : Shape {
    override fun area(): Double = side * side
    override fun perimeter(): Double = 4 * side
}

class AreaCalculator {
    fun calculateTotalArea(shapes: List<Shape>): Double {
        return shapes.sumOf { it.area() }
    }
    
    fun calculateTotalPerimeter(shapes: List<Shape>): Double {
        return shapes.sumOf { it.perimeter() }
    }
}

// ============================================================================
// L - LISKOV SUBSTITUTION PRINCIPLE (LSP)
// ============================================================================

// ❌ BAD: Violates LSP - Square changes the behavior of Rectangle
open class BadRectangle {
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

class BadSquare : BadRectangle() {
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
interface Drawable {
    fun draw()
}

interface Resizable {
    fun resize(factor: Double)
}

interface ShapeWithArea {
    fun area(): Double
}

class GoodRectangle(val width: Double, val height: Double) : Drawable, Resizable, ShapeWithArea {
    override fun draw() {
        println("Drawing rectangle with width: $width, height: $height")
    }
    
    override fun resize(factor: Double) {
        println("Resizing rectangle by factor: $factor")
    }
    
    override fun area(): Double = width * height
}

class GoodSquare(val side: Double) : Drawable, Resizable, ShapeWithArea {
    override fun draw() {
        println("Drawing square with side: $side")
    }
    
    override fun resize(factor: Double) {
        println("Resizing square by factor: $factor")
    }
    
    override fun area(): Double = side * side
}

// Both can be used interchangeably
fun drawShapes(shapes: List<Drawable>) {
    shapes.forEach { it.draw() }
}

fun calculateTotalArea(shapes: List<ShapeWithArea>): Double {
    return shapes.sumOf { it.area() }
}

// ============================================================================
// I - INTERFACE SEGREGATION PRINCIPLE (ISP)
// ============================================================================

// ❌ BAD: Violates ISP - Fat interface forces unnecessary dependencies
interface BadWorker {
    fun work()
    fun eat()
    fun sleep()
    fun code()
    fun design()
    fun test()
    fun deploy()
}

class Developer : BadWorker {
    override fun work() { println("Developer working") }
    override fun eat() { println("Developer eating") }
    override fun sleep() { println("Developer sleeping") }
    override fun code() { println("Developer coding") }
    override fun design() { 
        throw UnsupportedOperationException("Developer doesn't design") 
    }
    override fun test() { 
        throw UnsupportedOperationException("Developer doesn't test") 
    }
    override fun deploy() { 
        throw UnsupportedOperationException("Developer doesn't deploy") 
    }
}

class Designer : BadWorker {
    override fun work() { println("Designer working") }
    override fun eat() { println("Designer eating") }
    override fun sleep() { println("Designer sleeping") }
    override fun code() { 
        throw UnsupportedOperationException("Designer doesn't code") 
    }
    override fun design() { println("Designer designing") }
    override fun test() { 
        throw UnsupportedOperationException("Designer doesn't test") 
    }
    override fun deploy() { 
        throw UnsupportedOperationException("Designer doesn't deploy") 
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

interface Codable {
    fun code()
}

interface Designable {
    fun design()
}

interface Testable {
    fun test()
}

interface Deployable {
    fun deploy()
}

class GoodDeveloper : Workable, Eatable, Sleepable, Codable {
    override fun work() { println("Developer working") }
    override fun eat() { println("Developer eating") }
    override fun sleep() { println("Developer sleeping") }
    override fun code() { println("Developer coding") }
}

class GoodDesigner : Workable, Eatable, Sleepable, Designable {
    override fun work() { println("Designer working") }
    override fun eat() { println("Designer eating") }
    override fun sleep() { println("Designer sleeping") }
    override fun design() { println("Designer designing") }
}

class GoodTester : Workable, Eatable, Sleepable, Testable {
    override fun work() { println("Tester working") }
    override fun eat() { println("Tester eating") }
    override fun sleep() { println("Tester sleeping") }
    override fun test() { println("Tester testing") }
}

class GoodDevOps : Workable, Eatable, Sleepable, Deployable {
    override fun work() { println("DevOps working") }
    override fun eat() { println("DevOps eating") }
    override fun sleep() { println("DevOps sleeping") }
    override fun deploy() { println("DevOps deploying") }
}

// Usage
fun manageWorkers(workers: List<Workable>) {
    workers.forEach { it.work() }
}

fun feedWorkers(workers: List<Eatable>) {
    workers.forEach { it.eat() }
}

// ============================================================================
// D - DEPENDENCY INVERSION PRINCIPLE (DIP)
// ============================================================================

// ❌ BAD: Violates DIP - High-level class depends on concrete implementation
class BadEmailService {
    fun sendEmail(message: String) {
        println("Sending email: $message")
    }
}

class BadSMSService {
    fun sendSMS(message: String) {
        println("Sending SMS: $message")
    }
}

class BadNotificationService {
    private val emailService = BadEmailService() // Direct dependency
    private val smsService = BadSMSService() // Direct dependency
    
    fun sendNotification(message: String, type: String) {
        when (type) {
            "email" -> emailService.sendEmail(message)
            "sms" -> smsService.sendSMS(message)
        }
    }
}

// ✅ GOOD: Depends on abstraction
interface MessageService {
    fun sendMessage(message: String)
    fun isAvailable(): Boolean
}

class EmailService : MessageService {
    override fun sendMessage(message: String) {
        println("Sending email: $message")
    }
    
    override fun isAvailable(): Boolean = true
}

class SMSService : MessageService {
    override fun sendMessage(message: String) {
        println("Sending SMS: $message")
    }
    
    override fun isAvailable(): Boolean = true
}

class PushNotificationService : MessageService {
    override fun sendMessage(message: String) {
        println("Sending push notification: $message")
    }
    
    override fun isAvailable(): Boolean = true
}

class NotificationService(
    private val messageServices: List<MessageService> // Depends on abstraction
) {
    fun sendNotification(message: String, preferredService: String? = null) {
        val service = if (preferredService != null) {
            messageServices.find { it::class.simpleName?.lowercase()?.contains(preferredService) == true }
        } else {
            messageServices.firstOrNull { it.isAvailable() }
        }
        
        service?.sendMessage(message) ?: println("No available service found")
    }
    
    fun sendToAllServices(message: String) {
        messageServices.filter { it.isAvailable() }.forEach { it.sendMessage(message) }
    }
}

// ============================================================================
// COMPREHENSIVE EXAMPLE: E-COMMERCE SYSTEM
// ============================================================================

// This example shows how all SOLID principles work together in a real-world scenario

// Data classes (SRP - single responsibility)
data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val category: String
)

data class Order(
    val id: String,
    val customerId: String,
    val products: List<Product>,
    val totalAmount: Double,
    val status: OrderStatus
)

enum class OrderStatus {
    PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
}

// Interfaces (DIP - dependency inversion)
interface ProductRepository {
    fun findById(id: String): Product?
    fun findAll(): List<Product>
    fun save(product: Product)
}

interface OrderRepository {
    fun save(order: Order)
    fun findById(id: String): Order?
    fun findByCustomerId(customerId: String): List<Order>
}

interface PaymentService {
    fun processPayment(amount: Double, customerId: String): Boolean
}

interface NotificationService {
    fun sendOrderConfirmation(order: Order)
    fun sendShippingUpdate(order: Order)
}

interface PricingService {
    fun calculatePrice(product: Product, quantity: Int): Double
    fun applyDiscount(price: Double, discountCode: String?): Double
}

// Implementations
class InMemoryProductRepository : ProductRepository {
    private val products = mutableMapOf<String, Product>()
    
    override fun findById(id: String): Product? = products[id]
    override fun findAll(): List<Product> = products.values.toList()
    override fun save(product: Product) {
        products[product.id] = product
    }
}

class InMemoryOrderRepository : OrderRepository {
    private val orders = mutableMapOf<String, Order>()
    
    override fun save(order: Order) {
        orders[order.id] = order
    }
    
    override fun findById(id: String): Order? = orders[id]
    override fun findByCustomerId(customerId: String): List<Order> = 
        orders.values.filter { it.customerId == customerId }
}

class CreditCardPaymentService : PaymentService {
    override fun processPayment(amount: Double, customerId: String): Boolean {
        println("Processing credit card payment of $amount for customer $customerId")
        return true // Mock implementation
    }
}

class PayPalPaymentService : PaymentService {
    override fun processPayment(amount: Double, customerId: String): Boolean {
        println("Processing PayPal payment of $amount for customer $customerId")
        return true // Mock implementation
    }
}

class EmailNotificationService : NotificationService {
    override fun sendOrderConfirmation(order: Order) {
        println("Sending order confirmation email for order ${order.id}")
    }
    
    override fun sendShippingUpdate(order: Order) {
        println("Sending shipping update email for order ${order.id}")
    }
}

class SMSNotificationService : NotificationService {
    override fun sendOrderConfirmation(order: Order) {
        println("Sending order confirmation SMS for order ${order.id}")
    }
    
    override fun sendShippingUpdate(order: Order) {
        println("Sending shipping update SMS for order ${order.id}")
    }
}

class StandardPricingService : PricingService {
    override fun calculatePrice(product: Product, quantity: Int): Double {
        return product.price * quantity
    }
    
    override fun applyDiscount(price: Double, discountCode: String?): Double {
        return when (discountCode) {
            "SAVE10" -> price * 0.9
            "SAVE20" -> price * 0.8
            else -> price
        }
    }
}

// Main service class (SRP - single responsibility for order management)
class OrderService(
    private val productRepository: ProductRepository,
    private val orderRepository: OrderRepository,
    private val paymentService: PaymentService,
    private val notificationService: NotificationService,
    private val pricingService: PricingService
) {
    fun createOrder(customerId: String, productIds: List<String>, discountCode: String? = null): Order? {
        // Get products
        val products = productIds.mapNotNull { productRepository.findById(it) }
        if (products.isEmpty()) return null
        
        // Calculate pricing
        val totalAmount = products.sumOf { pricingService.calculatePrice(it, 1) }
        val discountedAmount = pricingService.applyDiscount(totalAmount, discountCode)
        
        // Create order
        val order = Order(
            id = generateOrderId(),
            customerId = customerId,
            products = products,
            totalAmount = discountedAmount,
            status = OrderStatus.PENDING
        )
        
        // Process payment
        if (paymentService.processPayment(discountedAmount, customerId)) {
            val confirmedOrder = order.copy(status = OrderStatus.CONFIRMED)
            orderRepository.save(confirmedOrder)
            notificationService.sendOrderConfirmation(confirmedOrder)
            return confirmedOrder
        }
        
        return null
    }
    
    fun updateOrderStatus(orderId: String, newStatus: OrderStatus) {
        val order = orderRepository.findById(orderId) ?: return
        val updatedOrder = order.copy(status = newStatus)
        orderRepository.save(updatedOrder)
        
        if (newStatus == OrderStatus.SHIPPED) {
            notificationService.sendShippingUpdate(updatedOrder)
        }
    }
    
    private fun generateOrderId(): String = "ORD-${System.currentTimeMillis()}"
}

// Usage example
fun main() {
    // Setup dependencies (DIP - dependency injection)
    val productRepository = InMemoryProductRepository()
    val orderRepository = InMemoryOrderRepository()
    val paymentService = CreditCardPaymentService()
    val notificationService = EmailNotificationService()
    val pricingService = StandardPricingService()
    
    // Add some products
    productRepository.save(Product("1", "Laptop", 999.99, "Electronics"))
    productRepository.save(Product("2", "Mouse", 29.99, "Electronics"))
    productRepository.save(Product("3", "Keyboard", 79.99, "Electronics"))
    
    // Create order service
    val orderService = OrderService(
        productRepository,
        orderRepository,
        paymentService,
        notificationService,
        pricingService
    )
    
    // Create an order
    val order = orderService.createOrder("CUST-001", listOf("1", "2"), "SAVE10")
    println("Created order: $order")
    
    // Update order status
    order?.let { orderService.updateOrderStatus(it.id, OrderStatus.SHIPPED) }
}