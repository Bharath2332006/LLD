package McDonalds_Restarunt_Management_System;
import java.util.*;
public abstract class User {
    int id;
    String name;
    int contactNo;
    String password;
    public User(int id,String name,int contactNo,String password){
        this.id=id;
        this.name=name;
        this.contactNo=contactNo;
        this.password=password;
    }

    public boolean login(String password) {
        return this.password.equals(password);
    }
}
