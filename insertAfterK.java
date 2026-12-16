import java.util.*;

class Node {
    int val;
    Node next, prev;
}

public class Main {
    static Node insertAfterK(Node head, int k) 
    {
        Node newNode = new Node();
        newNode.val = 999;
        newNode.next = null;
        newNode.prev = null;

        if (k == 0) 
        {
            newNode.next = head;
            if (head != null) 
            { 
                head.prev = newNode;
            }
            return newNode;
        }

        Node temp = head;
        int c = 1;
        while (c++ < k && temp != null) 
        {
            temp = temp.next;
        }

        if (temp == null) 
        { 
            return head;
        }

        Node nextNode = temp.next;
        newNode.next = nextNode;
        temp.next = newNode;
        newNode.prev = temp; 

        if (nextNode != null) 
        {
            nextNode.prev = newNode;
        }

        return head;
    }

    public static void main(String[] args) {
        
    }
}
