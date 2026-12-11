import java.util.ArrayList;
import java.util.Collections;

class ArrayLists {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<Integer>(); // Integer
        // ArrayList<Boolean> list1 = new ArrayList<Boolean>(); //Boolean
        // ArrayList<String> list2 = new ArrayList<String>(); //String

        // add element
        list.add(0);
        list.add(2);
        list.add(3);
        System.out.println(list);

        // get element
        int a = list.get(1);
        System.out.println(a);

        // Add element in Bitween
        list.add(1, 1);
        System.out.println(list);

        // set element or replace element
        list.set(0, 5);
        System.out.println(list);

        // delete
        list.remove(3);
        System.out.println(list);

        // size
        int size = list.size();
        System.out.println(size);

        // loops
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
        }
        System.out.println();

        // sorting
        Collections.sort(list);
        System.out.println(list);

        // add two list

        ArrayList<String> l1 = new ArrayList<>();
        l1.add("Java");
        l1.add("C++");
        l1.add("Python");

        ArrayList<String> l2 = new ArrayList<>();
        l2.add("C");
        l2.add("AI");
        // Adding elements of
        // l2 at index 2
        l1.addAll(2, l2);

        System.out.println("" + l1);

    }
}