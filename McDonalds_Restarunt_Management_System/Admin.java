package McDonalds_Restarunt_Management_System;

public class Admin extends User {
    public Admin(int id,String name,int contactNo,String password){
        super(id, name, contactNo, password);
    }
    public void addSupply(Supply supply, String item, int qty, Branch branch){
        supply.supplytoBranch(item, qty, branch);
        System.out.println("Supply added to branch " + branch.branchid);
    }

    public void addStaffToBranch(Staff staff, Branch branch){
        branch.addStaff(staff);
        System.out.println("Staff added to branch " + branch.branchid);
    }
    
}
