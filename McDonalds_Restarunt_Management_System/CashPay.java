package McDonalds_Restarunt_Management_System;

public class CashPay implements Payment {
    public void pay(double amount){
        System.out.println(amount+" : Paid by cash ");
    }
}
