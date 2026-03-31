package McDonalds_Restarunt_Management_System;

import java.util.*;

public class Customer extends User {
    List<Order>orders=new ArrayList<>();
    int credits=0;
    public Customer(int id,String name,int contactNo,String password){
        // this.id=id;
        // this.name=name;
        // this.contactNo=contactNo;
        // this.password=password; 
        super(id, name, contactNo, password);
    }
    public void addOrder(Order order){
        orders.add(order);
    }
    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }

        for (Order o : orders) {
            System.out.println("Order ID: " + o.OrderId);
            System.out.println("Items:");
            for (MenuItem item : o.items) {
                System.out.println(" - " + item.item);
            }
            System.out.println("Total price: " + o.totalamount);
            System.out.println("Status: " + o.status);
            System.out.println("++++++++++++++++++++++++++++++++++++++++++");
        }
    }
    public void placeOrder(Order order, Branch branch){
    if(!order.ProInv(branch)){
        System.out.println("Order failed due to stock issue");
        return;
    }
    order.TotalAmount();
    System.out.println("Total amount: " + order.totalamount);
    orders.add(order);
    }

    public void trackOrder(Order order){
        System.out.println("Order ID: " + order.OrderId);
        System.out.println("Current Status: " + order.status);
    }

    public void giveFeedback(MenuItem item, int rating, String words){
        FeedBack fb = new FeedBack(this, item, rating, words);
        System.out.println("Feedback--submitted");
    }


}
