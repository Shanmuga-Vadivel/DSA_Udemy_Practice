package LinkedList.RemoveFirst;

public class LinkedList {
    private Node head;
    private Node tail;
    private int length;

    class Node{
        Node next;
        int value;
        Node(int value){
            this.value=value;
        }
    }

    public LinkedList(int value){
        Node newNode = new Node(value);
        head=newNode;
        tail=newNode;
        length=1;
    }

    public void printList(){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.value);
            temp=temp.next;
        }
    }

    public void append(int value){
        Node newNode = new Node(value);
        if(length == 0){
            head = newNode;
            tail = newNode;
        }else{
            tail.next= newNode;
            tail=newNode;
        }
        length++;
    }

    public Node removeFirst(){
        Node temp = head;
        if(length == 0) return null;
            head = head.next;
            temp.next=null;
            length --;
            if(length == 0) {
                tail = null;
        }
            return temp;
    }
}
