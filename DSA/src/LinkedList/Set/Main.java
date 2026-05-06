package LinkedList.Set;

public class Main {
    public static void main(String[] args){
        LinkedList linkedList = new LinkedList(2);
        linkedList.append(3);
        linkedList.prepend(1);
        linkedList.printList();
        System.out.println("Before: "+linkedList.get(1).value);
        linkedList.set(1,5);
        System.out.println("After: "+linkedList.get(1).value);
        linkedList.printList();
    }
}
