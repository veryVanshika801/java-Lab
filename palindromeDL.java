import java.util.Scanner;

class Node 
{
    int val;
    Node next;
    Node prev;
}

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        Node head=null;
        Node tail=null;

       
        for (int i=0;i<n;i++) 
        {
            Node newNode=new Node();
            newNode.val=sc.nextInt();

            if (head==null) 
            {
                head=newNode;
                tail=newNode;
            } 
            else 
            {
                tail.next=newNode;
                newNode.prev=tail;
                tail=newNode;
            }
        }

      
        Node left=head;
        Node right=tail;
        boolean isPalindrome=true;

        for (int i=0;i<n/2;i++) 
        {
            if (left.val!=right.val) 
            {
                isPalindrome = false;
                break;
            }
            left = left.next;
            right = right.prev;
        }

      
        if (isPalindrome) 
        {
            System.out.println("Yes");
        } 
        else 
        {
            System.out.println("No");
        }
    }
}
