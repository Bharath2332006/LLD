import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class main {
    static int Reservationid=1;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CarRentalSystem Rsystem = new CarRentalSystem(); 
        while(true){
            System.out.println("Enter Role:");
            System.out.println("ADMIN - 1 ");
            System.out.println("CUSTOMER - 2");
            System.out.println("Exit- -1");
            int role=sc.nextInt(); 
            if(role==1){
                while(true){
                    System.out.println("Enter Car Details:");
                    System.out.println("Car ID:");
                    int carid=sc.nextInt();
                    System.out.println("Make:");
                    String make=sc.next();
                    System.out.println("Model:");
                    String model=sc.next();
                    System.out.pritln("Year:");
                    int year=sc.nextInt();
                    System.out.println("license plate Number:");
                    String licensePlate=sc.next();
                    System.out.println("Rental Price:");
                    double rentalPrice=sc.nextDouble();
                    System.out.println("Car Type:");
                    System.out.println("1. 4 SEATER");
                    System.out.println("2. 5 SEATER");
                    System.out.println("3. 8 SEATER");  
                    System.out.println("4. LUXURY");
                    int type=sc.nextInt();
                    CarType carType;
                    if(type==1) carType=CarType.FOUR_SEATER;
                    
                    else if(type==2) carType=CarType.FIVE_SEATER;
                    
                    else if(type==3) carType=CarType.SEVEN_SEATER;
        
                    else carType=CarType.LUXURY;
                    
                    Car car = new Car(carid,make, model, year, licensePlate, rentalPrice, carType);   
                    Rsystem.addCar(carid, car);
                    System.out.println("****Car added successfully***");
                    System.out.println(":::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::");
                
                    System.out.println("Continue add car or end ??( 1, 0)");
                    int a=sc.nextInt();
                    if(a==0) break;
                }

            }
            else if(role==2){
                
                    sc.nextLine();
                    //CarRentalSystem Rsystem = new CarRentalSystem();
                    System.out.println("Create customer Login");
                    System.out.println("Enter Name:");
                    String name=sc.nextLine();
                    System.out.println("Enter phone Number:");
                    String contactNumber=sc.nextLine();
                    System.out.println("Enter Driving License Details [Name , DOB, License Number]:");
                    List<String> licenses=new ArrayList<>();
                    for(int i=0;i<3;i++){
                        licenses.add(sc.next());
                    }
                    Customer cust=new Customer(name, contactNumber, licenses);
                while(true){
                    System.out.println("Enter OPTIONS ");
                    System.out.println("1-BROWSE CARS");
                    System.out.println("2-RESERVE CAR");
                    System.out.println("-1-EXIT");
                    int op=sc.nextInt();
                    int Bookcar=-1;
                    if(op==-1) break;
                    else if(op==1){
                        System.out.println("AVAILABLE CARS:");
                        for(Car car:Rsystem.getCars().values()){
                            if(car.isAvailable()){
                                System.out.println("car ID: " +car.carid);
                                System.out.println("car Make"+car.make);
                                System.out.println("car Model"+car.model);
                                System.out.println("car year"+car.year);
                                System.out.println("car Type"+car.type);
                                System.out.println("car License Plate"+car.licensePlate);
                                System.out.println("car Rental Price"+car.rentalPrice);
                                System.err.println("_________________________________________________________");
                            }
                        }
                        System.out.println("Want to Book any car [ Enter car id or -1 to exit]");
                        Bookcar=sc.nextInt();
                        if(Bookcar==-1) break;
                    }
                    else if(op==2 ){
                        System.out.println("Enter Start Date this Month:");
                        int startDate=sc.nextInt();
                        System.out.println("Enter end  Date this Month:");
                        int endDate=sc.nextInt();
                        
                        if(Bookcar==-1){
                            System.out.println("Enter car id to reserve:");
                            Bookcar=sc.nextInt();
                        }
                        int id=Reservationid;
                        Rsystem.createReservation(id, cust, Bookcar, startDate, endDate);
                        System.out.println("Enter Payment Method:");
                        System.out.println("Cash");
                        System.out.println("Online");
                        System.out.println("Card");
                        String payment=sc.next();
                        System.out.println("Enter amount:");
                        double amount=sc.nextDouble();
                        Rsystem.processPayment(id, payment);
                        Reservationid++;
                        System.out.println("Car renatl Booked successfully - reservation id: "+id);

                    }
                }
                    
            }
            else {
                System.out.println("Thank YOU byee byee!!!");
                break;
            }
            
        }

    }
}
