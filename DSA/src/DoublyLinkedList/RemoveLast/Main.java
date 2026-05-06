package DoublyLinkedList.RemoveLast;

public class Main {
    public static void main(String[] args){
        DoublyLinkedList dLL = new DoublyLinkedList(1);
        dLL.append(2);
        dLL.append(3);
        dLL.append(4);
        System.out.println("Removed Node Value: "+ dLL.removeLast().value);
        System.out.println("Removed Node Value: "+ dLL.removeLast().value);
        System.out.println("Removed Node Value: "+ dLL.removeLast().value);
        System.out.println("Removed Node Value: "+ dLL.removeLast().value);
        System.out.println("Removed Node Value: "+ dLL.removeLast());//If we give ".value" it throws the NullpointerException error message
    }
}
