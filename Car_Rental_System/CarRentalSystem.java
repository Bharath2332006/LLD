import java.util.*;
public class CarRentalSystem {
    Map<Integer,Car> cars=new HashMap<>();
    Map<Integer,Reservation> reservations=new HashMap<>();
    public void addCar(int id, Car car){
        cars.put(id,car);
    }
    public boolean isCarAvailable(int carId){
        Car car=cars.get(carId);
        if(car!=null){
            return car.isAvailable();
        }
        return false;
    }
    public  void createReservation(int resId,Customer customer, int carId, int startDate, int endDate){
        if(!isCarAvailable(carId)){
            System.out.println("Car is not available for reservation.");
            //return -1;
        }
        
        Car car=cars.get(carId);
        
        car.status=CarStatus.BOOKED;
        Reservation res=new Reservation(resId,customer,car,startDate,endDate);

        reservations.put(resId,res);
        //return resId;
    }
    public void processPayment(int reservationId, String paymentMethod){
        Reservation res=reservations.get(reservationId);
        if(res==null){
            System.out.println("No id there!!!");
            return;
        }
        double amount=res.Tot_Cost();
        PaymentProcess payment;
        if (paymentMethod.equalsIgnoreCase("cash"))
            payment=new CashPayment();
        else if (paymentMethod.equalsIgnoreCase("online"))
            payment=new OnlinePayment();
        else
            payment=new CardPayment();
        System.out.println("Payment  Done - reservation id :" + reservationId);
    }

    public Map<Integer, Car> getCars() {
        return cars;
    }

    public void setCars(Map<Integer, Car> cars) {
        this.cars = cars;
    }

    public Map<Integer, Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(Map<Integer, Reservation> reservations) {
        this.reservations = reservations;
    }
}
