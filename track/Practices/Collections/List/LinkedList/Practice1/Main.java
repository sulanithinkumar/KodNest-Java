
class Main {

    public static void main(String[] args) {

        ListNode first = new ListNode(10);
        ListNode second = new ListNode(20);
        ListNode third = new ListNode(30);

        first.next = second;
        second.next = third;

        ListNode head = first;

        ListNode.printNode(head);

        // Inserting new node
        ListNode newNode = new ListNode(25);
        second.next = newNode;
        newNode.next = third;
        System.out.println("");
        System.out.println("After inserting new node");
        ListNode.printNode(head);

        // deleting the 25
        second.next = third;
        newNode.next = null;
        System.out.println("");
        System.out.println("After deleting 25");
        ListNode.printNode(head);

        System.out.println("");
        System.out.println("After reversing List");
        ListNode.printNode(ListNode.reverseNode(head));

    }
}
