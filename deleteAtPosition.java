public class Node{
    int val;
    Node next;
}
public static Node deleteAtPosition(Node head, int pos) {

    if (head == null) {
        return null;
    }

    if (pos == 1) {
        head = head.next;
        return head;
    }

    Node temp = head;
    for (int i = 1; i < pos - 1 && temp != null; i++) {
        temp = temp.next;
    }
    if (temp == null || temp.next == null) {
        return head;
    }
    temp.next = temp.next.next;

    return head;
}
