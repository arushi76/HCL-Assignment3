package HCLTraining.HCLassignment2;
import java.util.*;
public class hashtableAllMethods {
    public static void main(String[] args) {

        Hashtable<Integer,String> ht1 = new Hashtable<>();
        Hashtable<Integer,String> ht2 = new Hashtable<>(10);
        Hashtable<Integer,String> ht3 = new Hashtable<>(10,0.75f);
        Hashtable<Integer,String> ht4 = new Hashtable<>(ht1);

        ht1.put(1,"Java");           // 1 put
        ht1.put(2,"Python");

        ht1.get(1);                 // 2 get
        ht1.remove(2);              // 3 remove

        ht1.containsKey(1);         // 4 containsKey
        ht1.containsValue("Java");  // 5 containsValue

        ht1.size();                 // 6 size
        ht1.isEmpty();              // 7 isEmpty

        ht1.keySet();               // 8 keySet
        ht1.values();               // 9 values
        ht1.entrySet();             // 10 entrySet

        ht1.putIfAbsent(3,"C++");   // 11 putIfAbsent
        ht1.replace(1,"JS");        // 12 replace

        ht1.clone();                // 13 clone
        ht1.clear();                // 14 clear
        ht1.hashCode();             // 15 hashCode

        System.out.println(ht1);
    }
}


