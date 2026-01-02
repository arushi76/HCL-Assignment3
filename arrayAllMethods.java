package HCLTraining.HCLassignment2;
import java.util.*;

public class arrayAllMethods {
    public static void main(String[] args) {

        // Constructors
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>(5);
        ArrayList<Integer> list3 = new ArrayList<>(list1);

        // Methods
        list1.add(10);                      // 1 add
        list1.add(20);
        list1.add(1, 15);                  // 2 add(index, element)
        list1.addAll(Arrays.asList(30,40));// 3 addAll

        list1.remove(1);                   // 4 remove(index)
        list1.remove(Integer.valueOf(30)); // 5 remove(object)

        list1.set(1, 25);                  // 6 set
        System.out.println(list1.get(0));  // 7 get

        System.out.println(list1.size());  // 8 size
        System.out.println(list1.contains(25)); // 9 contains

        System.out.println(list1.indexOf(25)); // 10 indexOf
        System.out.println(list1.isEmpty());   // 11 isEmpty

        Object[] arr = list1.toArray();    // 12 toArray
        list1.clear();                     // 13 clear

        list1.add(100);
        list1.ensureCapacity(20);          // 14 ensureCapacity
        list1.trimToSize();                // 15 trimToSize

        System.out.println(list1);
    }
}

