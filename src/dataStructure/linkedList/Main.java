package dataStructure.linkedList;

import java.util.LinkedList;
import java.util.List;

public class Main {
    static void main() {
//        SingleLinkedList list = new SingleLinkedList();
//        list.insert(10);
//        System.out.println(list.head.data);
//        list.insertLinkedList(5,0);
//        list.insertLinkedList(6,3);
//        list.insertLinkedList(7,2);
//        System.out.println(list.head.next.data);
//        System.out.println(list.size);
//        list.traverse();
//        System.out.println();
//        boolean searchResult = list.search(6);
//        System.out.println(searchResult ? "The number is found" : "The number is not found");

        LinkedList<Integer> list2 = new LinkedList<>();
        list2.add(10);
        System.out.println(list2.getFirst());
        list2.add(0,20);
        list2.addLast(30);
        list2.add(2,40);
        System.out.println(list2.get(1));
        System.out.println(list2.size());
        int i = 0;
        while(i < list2.size()){
            System.out.print(list2.get(i) + " ");
            i++;
        }
        System.out.println();
        int a = list2.remove(1);
        System.out.println(a);
        i = 0;
        while(i < list2.size()){
            System.out.print(list2.get(i) + " ");
            i++;
        }

        String[] h;
        h.length
    }
}
