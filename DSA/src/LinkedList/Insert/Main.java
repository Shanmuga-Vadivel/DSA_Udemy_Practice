package LinkedList.Insert;

public class Main {
    public static void main(String[] args){
        LinkedList linkedList = new LinkedList(2);
        linkedList.append(4);
        linkedList.prepend(1);
        linkedList.insert(2,3);
        linkedList.printList();
    }
}
