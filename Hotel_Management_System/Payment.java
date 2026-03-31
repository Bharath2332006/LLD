public class Payment implements Billing {
    Boolean ispaid=false;
    double amount;
    @Override
    public void pay(double amount){
        this.amount=amount;
        ispaid=true;
    }
}
