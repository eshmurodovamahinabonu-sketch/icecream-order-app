package com.icecream;

import com.icecream.adapter.QuickPayAdapter;
import com.icecream.adapter.QuickPayWallet;
import com.icecream.customer.Customer;
import com.icecream.customer.ShippingAddress;
import com.icecream.decorator.CustomizationType;
import com.icecream.exception.InsufficientBalanceException;
import com.icecream.notification.*;
import com.icecream.order.Order;
import com.icecream.order.OrderItem;
import com.icecream.payment.BankCard;
import com.icecream.payment.Payable;
import com.icecream.product.ProductFactory;

public class RunOrder {
    public static void main(String[] args) {
        System.out.println("Welcome to Trio Ice Cream Shop!");
//        System.out.println("=== Customer ===");
        ShippingAddress address = new ShippingAddress("Tashkent" ,"Istiqbol", "12");
        Customer customer = new Customer("John Smith", "991234567", "johnjohn@gmail.com", address);
        System.out.println("Name: " + customer.getName());
        System.out.println("Phone number: " + customer.getPhone());
        System.out.println("Email:  " + customer.getEmail());
        System.out.println("Delivery address: " + customer.getAddress());
        System.out.println("Bonus balance (welcome bonus): $" + customer.getBonusBalance().getBalance());
        System.out.println();


        // different notification channels are sent to customer
        System.out.println("=== Notification ===");
        Notification sms = new SmsNotification(new SmsChannel(customer.getPhone()));
        Notification web = new WebNotification(new WebChannel(customer.getEmail()));
        Notification mobile = new MobileNotification(new MobileChannel(customer.getName()));

        NotificationChannel direct = new SmsChannel(customer.getPhone());
        direct.deliver("Welcome to Trio Ice Cream Shop, " + customer.getName() + "!");
        System.out.println();

        System.out.println("=== Order and items form Menu ===");
        Order order = new Order(customer);
        order.subscribe(sms);
        order.subscribe(web);
        order.subscribe(mobile);
        System.out.println("New order:  " + order.getOrderNumber());

        //customer picks products from menu
        OrderItem scoopItem = new OrderItem(ProductFactory.create(1));    // vanilla scoop
        OrderItem cakeItem = new OrderItem(ProductFactory.create(4));     // ice cream cake
        OrderItem giftItem = new OrderItem(ProductFactory.create(5));     // giftcard
        System.out.println();

        System.out.println("=== Customizations of decorations ===");
        scoopItem.addCustomization(CustomizationType.CHOCOLATE_SAUCE); //chocolate sauce is added
        scoopItem.addCustomization(CustomizationType.CARAMEL_SAUCE);   // second sauce is cannot be added
        scoopItem.addCustomization(CustomizationType.SPRINKLES);   // sprinkles added
        scoopItem.undoLastCustomization();                         // sprinkles removed
        scoopItem.addCustomization(CustomizationType.NUTS);    // nuts added
        System.out.println("Your current IceCream: " + scoopItem.getDescription() + " = $" + scoopItem.getCost());
        System.out.println();

        System.out.println("=== Cake and GiftCard ===");
        cakeItem.addCustomization(CustomizationType.SCHEDULED_DELIVERY); // delivery is schedules
        cakeItem.addCustomization(CustomizationType.EXPRESS_DELIVERY);   // two delivery types cannot be used for one order
        System.out.println("Your current Cake: " + cakeItem.getDescription() + " = $" + cakeItem.getCost());
        giftItem.addCustomization(CustomizationType.GIFT_BOX);           // gift cards cannot be customized
        System.out.println();

        System.out.println("=== Adding Items to Order ===");
        order.addItem(scoopItem); //each additem 3 notifies message channels
        order.addItem(cakeItem);
        System.out.println("Items in the order box: " + order.getItems().size());
        System.out.println("Order total: $" + order.getTotal());

        System.out.println();

        System.out.println("=== Paying with Bonus ===");
        try {
            order.pay(customer.getBonusBalance());
        } catch (InsufficientBalanceException e) {
            System.out.println("Cannot be paid by bonus balance: " + e.getMessage());

        }
        System.out.println("Status after failed payment: " + order.getStatus());
        System.out.println(

        );
        System.out.println("=== Paying with band card ===");
        Payable card = new BankCard("1234567887654321", 100.00);
        try {
            order.pay(card);
        } catch (InsufficientBalanceException e) {
            System.out.println("Order is not paid by card: " + e.getMessage());

        }

        System.out.println("Current order status: " + order.getStatus());
        System.out.println("Bonus balance after 2% cashback: " + customer.getBonusBalance().getBalance());

        try {
            order.pay(card);
        } catch (InsufficientBalanceException e){
            System.out.println("Order cannot be paid twice: " + e.getMessage());

        }

        System.out.println();
        System.out.println("=== QuickPay wallet ===");
        Order giftOrder = new Order(customer);
        giftOrder.subscribe(web);
        giftOrder.addItem(new OrderItem(ProductFactory.create(5))); //it is a second gif card
        Payable quickPay = new QuickPayAdapter(new QuickPayWallet("QR-0001", 5000)); // adapter makes QuickPayWallet Payable
        try {
            giftOrder.pay(quickPay);
        } catch (InsufficientBalanceException e) {
            System.out.println("Order is not paid by QuickPay: " + e.getMessage());

        }
        System.out.println("Gift order status: " + giftOrder.getStatus());
        System.out.println();

        System.out.println("=== Payment ===");
        Payable[] methods = {customer.getBonusBalance(), card, quickPay};
        for (Payable method : methods){     //we loop through every payment method and show balance
            System.out.println(method.getName() + " : balance " + method.getBalance());

        }
        System.out.println();

        System.out.println("=== Cancelling the Order ===");
        Order cancelled = new Order(customer);
        cancelled.subscribe(sms);
        cancelled.addItem(new OrderItem(ProductFactory.create(6))); // in the menu product 6 is monthly pass, so it adds one monthly pass to the cancelled order
        cancelled.cancel();
        System.out.println("Cancelled order status: " + cancelled.getStatus());
        System.out.println();

        System.out.println("=== Paying for empty Order ===");
        Order empty = new Order(customer); //creating empty order
        try {
            empty.pay(customer.getBonusBalance());
        } catch (InsufficientBalanceException e) {
            System.out.println("Not paid: " + e.getMessage());
        } // gives a message that order is empty nothing to pay
        System.out.println("Empty order? " + empty.isEmpty()); //if order is empty returns true

        System.out.println();

        System.out.println("=== Order Summary ===");
        System.out.println("Your Order number: " + order.getOrderNumber() + " status: " + order.getStatus());
        for (OrderItem item : order.getItems()){
            System.out.println(item.getDescription() + " = $" + item.getCost() + "\nDelivery: " + item.getProduct().getDeliveryMethod());
        }
        System.out.println("Total: $" + order.getTotal() );
        System.out.println("Gift Order " + giftOrder.getOrderNumber() + ": " + giftOrder.getStatus()
                + ", total $" + giftOrder.getTotal());
        System.out.println("Cancelled order: " + cancelled.getOrderNumber() + ", " + cancelled.getStatus());
        System.out.println("Final bonus Balance: $" + customer.getBonusBalance().getBalance());
        System.out.println("Thank You for choosing Trio IceCream Shop!\nLook Forward To See You Again!");














    }
}