package LinkedList.Remove;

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

    public Node removeLast(){
        if(length ==0) return null;
        Node pre = head;
        Node temp = head;
        while(temp.next!=null){
            pre= temp;
            temp=temp.next;
        }
        tail=pre;
        tail.next=null;
        length--;
        if(length == 0){
            head=null;
            tail=null;
        }
        return temp;
    }

    public Node get(int index){
        if(index<0 || index >=length){
            return null;
        }
        Node temp = head;
        for(int i=0;i<index;i++) {
            temp = temp.next;
        }
        return temp;
    }

    public Node remove(int index){
        if(index<0 || index>=length) return null;
        if(index == 0 ) return removeFirst();
        if(index == length-1) return removeLast();
        Node prev = get(index-1);
        Node temp = prev.next;
        prev.next=temp.next;
        temp.next=null;
        length--;
        return temp;
    }

}
