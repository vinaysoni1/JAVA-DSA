public class Reverse_LL_2 {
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

     public Node reverseBetween(Node head, int left, int right) {

        // base case
        if(head== null && left==right){
            return head;

        }
        Node dummy = new Node(0);
        dummy.next=head;
        Node prev = dummy;

        // reach node just before left
        for(int i=0; i<left; i++){
            prev= prev.next;
        }
        Node curr =  prev.next;

        // reverse Node btw left and right
        for(int i=1; i<right-left; i++){
            Node next = curr.next;
            curr.next=next.next;
            next.next=prev.next;
            prev.next=next;
        }
        return dummy.next;
    }
    public static void main(String[] args) {
        Reverse_LL_2 list = new Reverse_LL_2();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);
        list.printList();

        list.head = list.reverseBetween(list.head, 2,4);
        list.printList();

    }
}
