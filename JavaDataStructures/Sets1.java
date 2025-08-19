package JavaDataStructures;

import java.util.HashSet;
import java.util.Set;

public class Sets1 {
    public static void main(String[] args) {
        Set myset=new HashSet();
        myset.add("apple");
        myset.add("banana");
        myset.add("orange");
        System.out.println(myset);
        myset.remove("orange");
        System.out.println(myset);
        System.out.println("The size of the set:"+myset.size());
        Set meore_sets=Set.of("Teja","Malli","Prasad");
        System.out.println(meore_sets);
    }
}
