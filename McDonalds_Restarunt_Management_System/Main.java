package McDonalds_Restarunt_Management_System;

import java.util.*;
public class Main {
    public static void main(String[] args) {

        System.out.println("______________Welcome to Mcdonalds Restaurant Management System___________");

        Scanner sc = new Scanner(System.in);

        Branch branch1 = new Branch(1, 641001);
        branch1.addInv("Bun", 10);
        branch1.addInv("patties", 10);
        branch1.addInv("sauce", 10);
        branch1.addInv("beverages", 10);
        Branch branch2 = new Branch(2, 641002);
        branch2.addInv("Bun", 10);
        branch2.addInv("patties", 10);
        branch2.addInv("sauce", 10);
        branch2.addInv("beverages", 10);

        Supply s1 = new Supply(1);

        MenuItem burger1 = new MenuItem("plain Burger", 1, 150);
        burger1.addIng("Bun", 1);
        burger1.addIng("patties", 1);
        burger1.addIng("sauce", 1);

        MenuItem burger2 = new MenuItem("large Burger", 2, 200);
        burger2.addIng("Bun", 1);
        burger2.addIng("patties", 1);
        burger2.addIng("sauce", 1);

        List<MenuItem> menu = Arrays.asList(burger1, burger2);

        int orderId = 1;
        int userId = 1;

        while (true) {

            System.out.println("\nEnter role :");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("0. Exit");

            int role = sc.nextInt();

            if (role == 1) {

                System.out.println("Enter your name :");
                String name = sc.next();

                System.out.println("Enter your Phone number :");
                int phonenum = sc.nextInt();

                System.out.println("Enter your Password :");
                String pw = sc.next();

                Customer customer = new Customer(userId++, name, phonenum, pw);

                while (true) {

                    System.out.println("\n1. Place Order");
                    System.out.println("2. Track Order");
                    System.out.println("3. View Order History");
                    System.out.println("4. Give Feedback");
                    System.out.println("0. Back");

                    int op = sc.nextInt();

                    if (op == 1) {

                        Order order = new Order(orderId++, customer);

                        for (MenuItem item : menu) {
                            System.out.println(item.itemid + " : " + item.item + " price " + item.price);
                        }

                        while (true) {
                            System.out.println("Enter item id or -1:");
                            int id = sc.nextInt();

                            if (id == -1) break;

                            for (MenuItem item : menu) {
                                if (item.itemid == id) {
                                    order.addItem(item);
                                }
                            }
                        }

                        customer.placeOrder(order, branch1);

                        order.TotalAmount();

                        System.out.println("Choose Payment:");
                        System.out.println("1. Cash 2. Card 3. Online");

                        int p = sc.nextInt();

                        Payment payment;

                        if (p == 1) payment = new CashPay();
                        else if (p == 2) payment = new CardPay();
                        else payment = new OnlinePay();

                        order.PaymentProcess(payment);

                        order.changestatus(OrderStatus.PREPARING);
                        order.trackStatus();

                        order.changestatus(OrderStatus.DELIVERED);
                        order.trackStatus();

                        System.out.println("Order Completed");
                    }

                    else if (op == 2) {

                        if (customer.orders.size() == 0) {
                            System.out.println("No orders");
                        } else {
                            Order last = customer.orders.get(customer.orders.size() - 1);
                            customer.trackOrder(last);
                        }
                    }

                    else if (op == 3) {
                        customer.viewOrders();
                    }

                    else if (op == 4) {

                        System.out.println("Enter item id:");
                        int id = sc.nextInt();

                        MenuItem selected = null;

                        for (MenuItem item : menu) {
                            if (item.itemid == id) {
                                selected = item;
                            }
                        }

                        if (selected != null) {
                            System.out.println("Enter rating:");
                            int rating = sc.nextInt();
                            sc.nextLine();
                            System.out.println("Enter feedback:");
                            String words = sc.nextLine();

                            customer.giveFeedback(selected, rating, words);
                        }
                    }

                    else {
                        break;
                    }
                }
            }

            else if (role == 2) {

                Admin admin = new Admin(userId++, "admin", 9999, "admin");

                while (true) {

                    System.out.println("\n1. Add Supply");
                    System.out.println("2. Add Staff");
                    System.out.println("0. Back");

                    int op = sc.nextInt();

                    if (op == 1) {

                        System.out.println("Enter item:");
                        String item = sc.next();

                        System.out.println("Enter quantity:");
                        int qty = sc.nextInt();
                        System.out.println("Branch :");
                        int b=sc.nextInt();
                        if(b==1) {
                            admin.addSupply(s1, item, qty, branch1);
                        }
                        else if(b==2){
                            admin.addSupply(s1, item, qty, branch2);
                        }
                    }

                    else if (op == 2) {

                        System.out.println("Enter staff name:");
                        String name = sc.next();

                        System.out.println("Enter phone:");
                        int phone = sc.nextInt();

                        System.out.println("Enter password:");
                        String pw = sc.next();

                        Staff staff = new Staff(userId++, name, phone, pw, branch1);

                        admin.addStaffToBranch(staff, branch1);
                    }

                    else {
                        break;
                    }
                }
            }

            else {
                break;
            }
        }

        System.out.println("*****************Thank you for using our MC donalds service....");
    }
}