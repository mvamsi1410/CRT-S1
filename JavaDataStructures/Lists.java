package JavaDataStructures;

import java.util.ArrayList;
import java.util.List;

public class Lists {
    public static void main(String[] args) {
        List lt=new ArrayList();
        lt.add("Teja");
        lt.add("teja");
        List mylist=List.of("teja","malli","Prasad");
        System.out.println(lt);
        System.out.println(mylist);
        System.out.println(lt.lastIndexOf("teja"));
    }
}
