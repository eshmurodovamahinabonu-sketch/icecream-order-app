# icecream-order-app

Java console application for ordering ice cream products with customizations, built with OOP principles and the Factory, Decorator and Observer design patterns. Group coursework for OOP.

## Product type
Ice cream shop ordering system. The user can order physical products (scoop ice cream, ice cream cake) and digital products (gift card, monthly pass), add customizations, pay in different ways and receive a notification about the order. 

## Main features
- Order physical products (ScoopIceCream, Ice CreamCake) and digital products (GiftCard, MonthlyPass)
- Customize an order with caramel sauce, chocolate sauce, nuts, sprinkles, gift box, express delivery or scheduled delivery
- The price and description update after every customization
- Customer profile with a shipping address
- Payment by bank card, bonus balance or QuickPay wallet
- Cashback for payment methods that are eligible for it
- A clear error message when the balance is not enough
- Unique order number for every order
- Notifications about the order by AMA, mobile app or web

## Design patterns

Creational: Factory
Used in ProductFactory and CustomizationFactory (with the CustomizationType). The factories create the products and customizations, so the order code does not need to know which concrete class to build. A new product or topping can be added in one place without changing the rest of the program.

Structural: Decorator
Used in the decorator package: OrderDecorator is the base class, and CaramelSauce, ChocolateSauce, Nuts, Sprinkles, GiftBox, ExpressDelivery and ScheduledDelivery extend it. Each customization wraps the order and adds its own price and description. We chose it because a customer can combine any extras in any amount, and a separate subclass for every combination would be impossible to maintain. 

Behavioural: Observer
Used in the notification package. OrderObserver is the observer interface, and the SMS, mobile and web notifications react when the order status changes. We chose it because the Order class does not need to know how many channels exist or how they work, and a new channel can be added without changing the order code. 

Additional pattern: Adapter (QuickPayAdapter, QuickPayWallet) is used so the external  QuickPay wallet can be used through the same Payable interface as the other payment methods. 

## Git log: usernames and studentIDs
------Student 1-----
Student ID: 20115
Git log username: 20115
Git log email: ikramovaparvina121@gmail.com

------Student 2------
Student ID: 20384
Git log username: Mahinabonu Eshmurodova
Git log email: email:eshmurodovamahinabonu@gmail.com

------Student 3------
Student ID: 20284
Git log username: 20284
Git log email: 00020284@wiut.uz , omonovae88@gmail.com

## Project structure
-adapter: QuickPayAdapter, QuickPayWallet
- customer: Customer, ShippingAddress
- decorator: order customizations and CustomizationFactory
- exception: InsufficientBalanceException
- notification: observer and notification channels
- order: Order, OrderCost, OrderItem, OrderNumberGenerator
- payment: Payable, BankCard, BonusBalance, CashbackEligible
- product: Product, PhysicalProduct, DigitalProduct, ScoopIceCream, IceCreamCake, GiftCard, MonthlyPass, ProductFactory
- Main and RunOrder: entry points of the program

## Notes and assumptions
- Java version: [17], built in IntelliJIDEA 
- Run the program from the class [Main or RunOrder]
- Prices are in [dollars, cents]
- Payment, QuickPay and notifications are simulated, no real money or messages are sent
