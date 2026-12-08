package com.icecream;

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
//        System.out.println("===1. Customer ===");
        ShippingAddress address = new ShippingAddress("Tashkent" ,"Istiqbol", "12");
        Customer customer = new Customer("John Smith", "991234567", "johnjohn@gmail.com", address);
        System.out.println("Name: " + customer.getName());
        System.out.println("Phone number:    " + customer.getPhone());
        System.out.println("Email:  " + customer.getEmail());
        System.out.println("Delivery address: " + customer.getAddress());
        System.out.println("Bonus balance (welcome bonus): " + customer.getBonusBalance());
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
        System.out.println("Your current IceCream: " + scoopItem.getDescription() + " = " + scoopItem.getCost());
        System.out.println();

        System.out.println("=== Cake and GiftCard ===");
        cakeItem.addCustomization(CustomizationType.SCHEDULED_DELIVERY); // delivery is schedules
        cakeItem.addCustomization(CustomizationType.EXPRESS_DELIVERY);   // two delivery types cannot be used for one order
        System.out.println("Your current Cake: " + cakeItem.getDescription() + " = " + cakeItem.getCost());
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









    }
}