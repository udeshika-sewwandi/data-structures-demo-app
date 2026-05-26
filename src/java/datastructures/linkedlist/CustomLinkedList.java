package datastructures.linkedlist;

public class CustomLinkedList {

    private Node head;

    public CustomLinkedList() {
        head = new Node();
    }

    public void addNode(int data) {
        Node temp = head;

        while (temp.getNext() != null) {
            temp = temp.getNext();
        }
        temp.setData(data);
        temp.setNext(new Node());
    }

    public void removeNodeByKey(int data) {
        Node temp = head;
        Node prev = null;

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
        Node temp = head;

        while (temp.getNext() != null) {
            System.out.println(temp.getData());
            temp = temp.getNext();
        }
    }


}