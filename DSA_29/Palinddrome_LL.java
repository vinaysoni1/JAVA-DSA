public class Palinddrome_LL {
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

    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public boolean palindrome() {
        if (head == null || head.next == null) {
            return true;
        }

        ListNode firstHalfend = middle(head);
        ListNode secondHalfStart = reverse(firstHalfend.next);
        ListNode firstHalfstart = head;
        while (secondHalfStart != null) {
            if (secondHalfStart.data != firstHalfstart.data) {
                return false;
            }
            secondHalfStart = secondHalfStart.next;
            firstHalfstart = firstHalfstart.next;
        }
        return true;

    }

    public static void main(String[] args) {
        Palinddrome_LL list = new Palinddrome_LL();

        list.addLast(1);
        list.addLast(2);
        list.addLast(1);
        // list.addLast(4);
        list.printList();

        // list.reverseLL();

        if (list.palindrome()) {
            System.out.println("PalinDrome");
        } else {
            System.out.println("Not PalinDrome");
        }

    }
}
