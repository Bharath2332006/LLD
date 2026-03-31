package McDonalds_Restarunt_Management_System;
import java.util.*;
public class Branch {
    int branchid;
    int pincode;
    List<Staff>stafflist=new ArrayList<>();
    Map<String,Integer>inventory=new HashMap<>();

    public Branch(int branchid,int pincode){
        this.branchid=branchid;
        this.pincode=pincode;
    }
    public void addStaff(Staff staff){
        stafflist.add(staff);
    }
    public void addInv(String item,int qty){
        inventory.put(item,inventory.getOrDefault(item,0)+qty);
    }
    public boolean Hassupply(String item,int n){
        return inventory.getOrDefault(item,0)>=n;
    }
    public void supplyused(String item, int qty){
        inventory.put(item,inventory.get(item)-qty);
    }
    public void showInventory(){
        for(Map.Entry<String,Integer> e : inventory.entrySet()){
            System.out.println(e.getKey() + " : " + e.getValue());
        }
    }
}
