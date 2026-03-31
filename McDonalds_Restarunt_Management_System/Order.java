package McDonalds_Restarunt_Management_System;
import java.util.*;
public class Order {
    int OrderId;
    Customer customer;
    List<MenuItem>items=new ArrayList<>();
    double totalamount;
    OrderStatus status;
    Payment payment;

    public Order(int OrderId,Customer customer){
        this.OrderId=OrderId;
        this.customer=customer;
        this.status=OrderStatus.PLACED;
    }
    public void addItem(MenuItem item){
        items.add(item);
    }
    public void TotalAmount(){
        totalamount=0;
        for(MenuItem item:items){
            totalamount+=item.price;
        }
    }
    public boolean ProInv(Branch branch){
        for(MenuItem item: items){
            for(String ing: item.Ing.keySet()){
                int n=item.Ing.get(ing);
                if(!branch.Hassupply(ing,n)){
                    System.out.println("sorry No supply  here"+ing);
                    return false;
                }

            }
            
        }
        for(MenuItem item: items){
            for(String ing: item.Ing.keySet()){
                branch.supplyused(ing, item.Ing.get(ing));
            }
        }
        return true;
    }
    public void PaymentProcess(Payment payment){
        this.payment=payment;
        payment.pay(totalamount);
    }
    public void changestatus(OrderStatus status){
        this.status=status;
    }
    public void trackStatus(){
    System.out.println("Order ID: " + OrderId + " Status: " + status);
}

}
