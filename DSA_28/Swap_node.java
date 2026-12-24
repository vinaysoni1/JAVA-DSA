public class Swap_node {
    // Swap Nodes in Pairs
    // Given a linked list, swap every two adjacent nodes and return its head. You
    // must solve the problem without modifying the values in the list's nodes
    // (i.e., only nodes themselves may be changed.)

   Node head;
    int size;

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    // add first node
    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    // add last

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }

        // Traverse
        Node currNode = head;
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

        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + "->");
            currNode = currNode.next;

        }
        System.out.println("NULL");
    }

    public Node swapNode(Node head){
        Node dummy = new Node(0);
        dummy.next=head;
        Node prev= dummy;

        while (prev.next!=null && prev.next.next!=null) {
            Node first= prev.next;
            Node second = first.next;

            // swap
            first.next=second.next;
            second.next=first;
            prev.next=second;

            // move to pair
            prev=first;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        Swap_node list = new Swap_node();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.printList();

        list.head = list.swapNode(list.head);
        list.printList();

        

    }
}
