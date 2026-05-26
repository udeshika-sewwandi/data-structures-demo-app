import datastructures.linkedlist.CustomLinkedList;

public class DataStructures {
    public static void main(String[] args) {
        CustomLinkedList customLinkedList = new CustomLinkedList();

        customLinkedList.addNode(10);
        customLinkedList.addNode(18);
        customLinkedList.addNode(53);
        customLinkedList.addNode(36);
        customLinkedList.addNode(27);
        customLinkedList.addNode(46);

        System.out.println("---------------Linked list-----------------");
        customLinkedList.print();

        customLinkedList.removeNodeByKey(53);

        System.out.println("---------------Linked list after removing a middle element-----------------");
        customLinkedList.print();

        customLinkedList.removeNodeByKey(10);

        System.out.println("---------------Linked list after removing a head element-----------------");
        customLinkedList.print();
    }
}