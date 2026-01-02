package HCLTraining.HCLassignment2;
import java.util.*;
public class treemapAllMethods {
    public static void main(String[] args) {

        TreeMap<Integer,String> tm1 = new TreeMap<>();
        TreeMap<Integer,String> tm2 = new TreeMap<>(Collections.reverseOrder());
        TreeMap<Integer,String> tm3 = new TreeMap<>(tm1);
        TreeMap<Integer,String> tm4 = new TreeMap<>(tm1);

        tm1.put(1,"A");              // 1 put
        tm1.put(2,"B");
        tm1.put(3,"C");

        tm1.get(1);                 // 2 get
        tm1.remove(2);              // 3 remove

        tm1.containsKey(1);         // 4 containsKey
        tm1.containsValue("A");     // 5 containsValue

        tm1.firstKey();             // 6 firstKey
        tm1.lastKey();              // 7 lastKey

        tm1.headMap(3);             // 8 headMap
        tm1.tailMap(2);             // 9 tailMap
        tm1.subMap(1,3);            // 10 subMap

        tm1.keySet();               // 11 keySet
        tm1.values();               // 12 values
        tm1.entrySet();             // 13 entrySet

        tm1.pollFirstEntry();       // 14 pollFirstEntry
        tm1.pollLastEntry();        // 15 pollLastEntry

        System.out.println(tm1);
    }

}
