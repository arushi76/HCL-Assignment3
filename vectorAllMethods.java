package HCLTraining.HCLassignment2;
import java.util.*;

public class vectorAllMethods {
    public static void main(String[] args) {

        Vector<Integer> v1 = new Vector<>();
        Vector<Integer> v2 = new Vector<>(5);
        Vector<Integer> v3 = new Vector<>(5, 3);
        Vector<Integer> v4 = new Vector<>(Arrays.asList(1,2,3));

        v1.add(10);                 // 1 add
        v1.addElement(20);          // 2 addElement
        v1.insertElementAt(15,1);   // 3 insertElementAt

        System.out.println(v1.elementAt(0)); // 4 elementAt
        System.out.println(v1.firstElement()); // 5 firstElement
        System.out.println(v1.lastElement());  // 6 lastElement

        v1.removeElement(15);       // 7 removeElement
        v1.removeElementAt(0);      // 8 removeElementAt

        System.out.println(v1.size()); // 9 size
        System.out.println(v1.capacity()); // 10 capacity

        v1.contains(20);            // 11 contains
        v1.indexOf(20);             // 12 indexOf
        v1.isEmpty();               // 13 isEmpty

        v1.clear();                 // 14 clear
        v1.trimToSize();            // 15 trimToSize

        System.out.println(v1);
    }
}

