import java.util.*;
public class collection_Framework {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.addFirst(0);
        list.addLast(1);
        list.addLast(2);

        System.out.println(list);

        list.addLast(3);
        System.out.println(list);

        System.out.println(list.size()); //check size list

        for(int i=0; i<list.size(); i++){
            System.out.print(list.get(i) + "->");
        }
        System.out.println("null");

        // delete node

        // list.removeFirst();
        // System.out.println(list);

        // list.removeLast();
        // System.out.println(list);

        // index pass
        list.remove(3);
        System.out.println(list);
    }
}
