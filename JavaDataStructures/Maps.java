package JavaDataStructures;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Maps {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Map fruets=new HashMap();
        fruets.put("Teja",1);
        fruets.put("Prasad",2);
        fruets.put("Malli",3);
        System.out.println(fruets);
        System.out.print("Enter your name found:");
        String name=sc.nextLine();
        System.out.println("Get name="+fruets.get(name));
    }
}
