package datastructures.linkedlist;

public class GenericLinkedList<T> {
    private GenericNode<T> head;

    public GenericLinkedList() {
        head = new GenericNode<>();
    }

    public void addNode(T data) {
        GenericNode<T> temp = head;

        while (temp.getNext() != null) {
            temp = temp.getNext();
        }
        temp.setData(data);
        temp.setNext(new GenericNode<>());
    }

    public void removeNodeByKey(T data) {
        GenericNode<T> temp = head;
        GenericNode<T> prev = null;

        if(head != null && head.getData()== data) {
            head = head.getNext();
            return;
        }

        while (temp != null && temp.getData() != data) {
            prev = temp;
            temp = temp.getNext();
        }

        prev.setNext(temp.getNext());
        temp = temp.getNext();
    }

    public void print() {
        GenericNode<T> temp = head;

        while (temp.getNext() != null) {
            System.out.println(temp.getData());
            temp = temp.getNext();
        }
    }
}
