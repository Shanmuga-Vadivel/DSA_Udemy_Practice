package LinkedList.Get;

public class Main {
    public static void main(String[] args){
        LinkedList linkedList = new LinkedList(2);
        linkedList.append(3);
        linkedList.prepend(1);
        linkedList.printList();
        System.out.println(linkedList.get(1).value);
    }
}
