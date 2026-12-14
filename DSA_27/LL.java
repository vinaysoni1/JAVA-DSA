public class LL {
    Node head;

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

    public static void main(String[] args) {
        LL list = new LL();

        // add first
        // list.addFirst(1);
        // list.addFirst(2);
        // list.addFirst(3);
        // list.addFirst(4);
        // list.printList();

        // add last
        // list.addLast(0);
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.printList();

        list.addFirst(0);
        list.printList();

        list.addLast(4);
        list.printList();
    }
}
