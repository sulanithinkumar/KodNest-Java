
class ListNode {

    int value;
    ListNode next;

    ListNode(int value) {

        this.value = value;
        next = null;
    }

    static void printNode(ListNode head) {
        ListNode current = head;

        while (current != null) {
            System.out.print(current.value + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    static ListNode reverseNode(ListNode head) {

        ListNode prevous = null;
        ListNode current = head;

        while (current != null) {
            ListNode nextNode = current.next;
            current.next = prevous;
            prevous = current;
            current = nextNode;
        }
        return prevous;
    }
}
