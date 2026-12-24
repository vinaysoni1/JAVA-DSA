public class Remove_Last_Node {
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

    public int getSize() {
        return size;
    }

    public void reverseLL() {

        if (head == null || head.next == null) {
            return;
        }
        Node prevNode = head;
        Node currNode = head.next;

        while (currNode != null) {
            Node nextNode = currNode.next;
            currNode.next = prevNode;

            // update
            prevNode = currNode;
            currNode = nextNode;
        }
        head.next = null;
        head = prevNode;
    }

   public Node deleteLastNode(Node head , int n ){
           Node dummy= new Node(0);
           dummy.next=head;

           Node slow= dummy;
           Node fast= dummy;
            // Move fast n+1 steps
            for(int i=0; i<=n; i++){
                fast=fast.next;
            }
            while (fast!=null) {
                slow=slow.next;
                fast=fast.next;
                
            }
            // delete node
            slow.next=slow.next.next;

            return dummy.next;
   }

    public static void main(String[] args) {
        Remove_Last_Node list = new Remove_Last_Node();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.printList();

        list.head = list.deleteLastNode(list.head , 3);
        list.printList();

       

    }
}
