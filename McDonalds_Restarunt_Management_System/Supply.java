package McDonalds_Restarunt_Management_System;
import java.util.*;
public class Supply {
    int supplyid;
    public Supply(int supplyid){
        this.supplyid=supplyid;
    }
    public void supplytoBranch(String item,int qty, Branch branch){
        branch.addInv(item,qty);
    }
}
