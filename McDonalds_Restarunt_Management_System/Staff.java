package McDonalds_Restarunt_Management_System;

public class Staff extends User {
    Branch  branch;
    public Staff(int id,String name,int contactNo,String password,Branch branch){
        super(id, name, contactNo, password);
        this.branch=branch;
    }
}
