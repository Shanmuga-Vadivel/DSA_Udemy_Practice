package DoublyLinkedList.Append;

public class Main {
    public static void main(String[] args){
        DoublyLinkedList dLL = new DoublyLinkedList(7);
        dLL.append(9);
        dLL.getHead();
        dLL.getTail();
        dLL.getLength();

        dLL.printList();
    }
}
