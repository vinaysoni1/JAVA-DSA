// import java.util.*;

// import org.w3c.dom.Node;

public class LL_Cycle {
    ListNode head;
    int size;

    class ListNode {
        int data;
        ListNode next;

        ListNode(int data) {
            this.data = data;
            this.next = null;
        }

    }

    // add first node
    public void addFirst(int data) {
        ListNode newNode = new ListNode(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // add last

    public void addLast(int data) {
        ListNode newNode = new ListNode(data);
        if (head == null) {
            head = newNode;
            return;
        }

        // Traverse
        ListNode currNode = head;
        while (currNode.next != null) {
            currNode = currNode.next;

        }
        currNode.next = newNode;
    }

    // print list
    public void printList() {
        if (head == null) {
            System.out.println("List is Empty");
            return;
        }

        ListNode currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + "->");
            currNode = currNode.next;

        }
        System.out.println("NULL");
    }

    public int getSize() {
        return size;
    }

    public void reverseLL() {

        if (head == null || head.next == null) {
            return;
        }
        ListNode prevNode = head;
        ListNode currNode = head.next;

        while (currNode != null) {
            ListNode nextNode = currNode.next;
            currNode.next = prevNode;

            // update
            prevNode = currNode;
            currNode = nextNode;
        }
        head.next = null;
        head = prevNode;
    }

    public ListNode middle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;

        while (fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;

    }


    public boolean hasCycle(ListNode head) {
        ListNode slow = head; // turtle
        ListNode fast = head; // hare

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (fast == slow) {
                return true;
            }
        }
        return false;

    }

    public void createCycle() {
        ListNode temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = head.next;
    }

    public static void main(String[] args) {
        LL_Cycle list = new LL_Cycle();

        list.addLast(3);
        list.addLast(2);
        list.addLast(0);
        list.addLast(-4);
        list.printList();

        list.createCycle();

        // list.reverseLL();
        System.out.println(list.hasCycle(list.head));

    }
}
