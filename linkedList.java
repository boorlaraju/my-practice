import java.util.*;
class ListNode{
    int data;
    ListNode next;
    ListNode(int data)
    {
        this.data=data;
        next=null;
    }
    ListNode(int data,ListNode next)
    {
        this.data=data;
        this.next=next;
    }
}

public class linkedList {


    public void traversal(ListNode head)
    {
        ListNode temp=head;
        while(temp!=null)
        {
            System.out.print(" "+temp.data+"-->");
            temp=temp.next;
        }
        System.out.print("null");
    }
    public ListNode reverse(ListNode head)
    {
        ListNode prev=null;
        ListNode current=head;
        ListNode next=head;
        while(current!=null)
        {
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }
        head=prev;
        return head;

    }

    public void search(ListNode head,int target)
    {
        ListNode temp=head;
        while(temp!=null)
        {
            if(temp.data==target)
            {
                System.out.println("element found");
                break;
            }
            temp=temp.next;
        }
        //System.out.println("element not found");
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of nodes");
        int n=sc.nextInt();
        System.out.println("enter data of nodes");
        
        int data=sc.nextInt();
        ListNode prev=new ListNode(data);
        ListNode head=prev;
        for(int i=0;i<n-1;i++)
        {
             data=sc.nextInt();
            ListNode node=new ListNode(data);
            
            prev.next=node;
            prev=node;
        }
        linkedList l = new linkedList();
        l.traversal(head);
        head=l.reverse(head);
        l.traversal(head);

        System.out.println("enter element to search");
        int target=sc.nextInt();
        l.search(head, target);




        sc.close();
    }
    
}
