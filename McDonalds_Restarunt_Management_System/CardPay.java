package McDonalds_Restarunt_Management_System;

public class CardPay implements Payment {
    public void pay(double amount){
        System.out.println(amount+" : Paid by Card ");
    }
}
