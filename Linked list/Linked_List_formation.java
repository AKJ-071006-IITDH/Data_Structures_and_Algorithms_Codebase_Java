public class Linked_List_formation
{
    public static class Node
    {
        int data;
        Node next;
        
        public Node(int data)
        {
            this.data = data;
            this.next = null;
        }
    }

    public Node head, tail;


    public static void main(String args[])
    {
        Linked_List_formation ll = new Linked_List_formation();
        ll.head = new Node(1);
        ll.head.next = new Node(2);

        while(ll.head !=null)
        {
            System.out.print(ll.head.data+" ");
            ll.head = ll.head.next;
        }
    }
}
