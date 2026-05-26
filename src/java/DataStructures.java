import datastructures.linkedlist.CustomLinkedList;
import datastructures.linkedlist.GenericLinkedList;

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

        GenericLinkedList<String> genericLinkedList = new GenericLinkedList<>();

        genericLinkedList.addNode("John");
        genericLinkedList.addNode("Adam");
        genericLinkedList.addNode("Jack");
        genericLinkedList.addNode("Roy");
        genericLinkedList.addNode("Dan");
        genericLinkedList.addNode("Larry");

        System.out.println("---------------Generic Linked list-----------------");
        genericLinkedList.print();

        genericLinkedList.removeNodeByKey("Jack");

        System.out.println("---------------Generic Linked list after removing a middle element-----------------");
        genericLinkedList.print();

        genericLinkedList.removeNodeByKey("John");

        System.out.println("---------------Generic Linked list after removing a head element-----------------");
        genericLinkedList.print();
    }
}