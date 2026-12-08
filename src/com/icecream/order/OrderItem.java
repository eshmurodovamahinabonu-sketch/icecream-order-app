package com.icecream.order;

import com.icecream.decorator.CustomizationFactory;
import com.icecream.decorator.CustomizationType;
import com.icecream.product.Product;

import java.util.ArrayDeque;
import java.util.Deque;
// OrderItem has a Product and it remembers implemented customization type
public class OrderItem implements OrderCost {
    private final Product product;
    private OrderCost current;
    private final Deque<OrderCost> history = new ArrayDeque<>();
    private final Deque<CustomizationType> appliedTypes = new ArrayDeque<>();

    public OrderItem(Product product) {
        this.product = product;
        this.current = product;
    }
    //adding customization, returns true if it was added, false if it is rejected
    public boolean addCustomization(CustomizationType type){
        if (!product.isCustomizable()){
            System.out.println("This product cannot be customized.");
            return false;
        }
        for (CustomizationType applied: appliedTypes){
            if (applied.conflictsWith(type)){
                System.out.println("You cannot add " + type.getLabel() + " together with " + applied.getLabel());
                return false;
            }
        }
        history.push(current);
        current = CustomizationFactory.apply(type, current);
        appliedTypes.push(type);
        return true;


    }
    //undo last choice of customization
    public boolean undoLastCustomization(){
        if (history.isEmpty()){
            System.out.println("No items are found to cancel");
            return false;
        }
        current = history.pop();
        appliedTypes.pop();
        return true;
    }
    public Product getProduct(){
        return product;
    }

    //adds price of current decorator
    @Override
    public double getCost() {
        return current.getCost();
    }

    @Override
    public String getDescription() {
        return current.getDescription();
    }
}
