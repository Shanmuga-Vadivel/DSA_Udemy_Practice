package DoublyLinkedList.Get;

public class Main {
    public static void main(String[] args){
        DoublyLinkedList dLL = new DoublyLinkedList(2);
        dLL.prepend(1);
        dLL.append(3);
        dLL.append(4);
        dLL.append(5);
        System.out.println("Value is: "+dLL.getIndex(2).value);
    }
}
