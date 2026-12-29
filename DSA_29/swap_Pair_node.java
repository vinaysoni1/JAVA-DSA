public class swap_Pair_node {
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

    // public int getSize() {
    // return size;
    // }

    // Swap Nodes in Pairs
    public ListNode swapNodes(ListNode head, int k) {
            ListNode  dummy= new ListNode(0);

            dummy.next = head;
            ListNode prev=dummy;

            while (prev.next != null && prev.next.next !=null) {
                ListNode first= prev.next;
                ListNode second = first.next;

                // swap
                first.next=second.next;
                second.next=first;
                prev.next=second;

                // update prev
                prev=first;
            }
            return dummy.next;
        
    }

    public static void main(String[] args) {
        swap_Pair_node list = new swap_Pair_node();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.printList();

      list.head= list.swapNodes(list.head, 2);
       list.printList();

    }
}
