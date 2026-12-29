public class swap_Node_LL {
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
    public ListNode swaNodes(ListNode head, int k) {
        ListNode first = head;
        ListNode second = head;

        // find kth node
        for (int i = 1; i < k; i++) {
            first = first.next;
        }

        ListNode NewFast = first;

        while (NewFast.next != null) {
            NewFast = NewFast.next;
            second = second.next;
        }
        int temp = first.data;
        first.data = second.data;
        second.data = temp;

        return head;

    }

    public static void main(String[] args) {
        swap_Node_LL list = new swap_Node_LL();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.printList();

        list.head = list.swaNodes(list.head, 2);
        list.printList();

    }

}
