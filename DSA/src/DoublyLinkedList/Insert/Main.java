package DoublyLinkedList.Insert;

public class Main {
    public static void main(String[] args){
        DoublyLinkedList dLL = new DoublyLinkedList(2);
        dLL.prepend(1);
        dLL.append(3);
        dLL.append(4);
        dLL.append(5);
        dLL.insert(2,9);
        dLL.printList();
    }
}
