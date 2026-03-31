package McDonalds_Restarunt_Management_System;
import java.util.*;
public class MenuItem {
    String item;
    int itemid;
    double price;
    Map<String,Integer>Ing=new HashMap<>();
    public MenuItem(String item, int itemid, double price){
        this.item=item;
        this.itemid=itemid;
        this.price=price;
    }
    public void addIng(String item,int qty){
        Ing.put(item,qty);  
    }

}
