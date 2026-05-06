package LinkedList.Remove;

public class Main {
    public static void main(String[] args){
        LinkedList linkedList = new LinkedList(2);
        linkedList.append(3);
        linkedList.append(4);
        linkedList.append(5);
        linkedList.printList();
        linkedList.remove(2);
        linkedList.printList();
    }
}
