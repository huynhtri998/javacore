package dataStructure.linkedList;

public class SingleLinkedList {
    Node head;
    Node tail;
    public int size;

    public Node insert(int data) {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;
        head = newNode;
        tail = newNode;
        size = 1;
        return head;
    }

    public Node insertFirst(int data) {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = head;
        head = newNode;
        return newNode;
    }

    public Node insertLast(int data) {
        Node newNode = new Node();
        newNode.data = data;
        newNode.next = null;
        tail.next = newNode;
        tail = newNode;
        return newNode;
    }

    public void insertLinkedList(int data, int position) {
        Node newNode = new Node();
        newNode.data = data;

        if (head == null) {
            insertFirst(data);
        } else if (position == 0) {
            insertFirst(data);
        } else if (position >= size) {
            insertLast(data);
        } else  {
            Node temp = head;
            int index = 1;
            while (index < position) {
                temp = temp.next;
                index++;
            }
            newNode.next = temp.next;
            temp.next = newNode;

        }
        size++;
    }

    public void traverse(){
        if (head == null) {
            return;
        }else  {
            int index = 1;
            while (index <= size) {
                System.out.print(head.data + " ");
                head = head.next;
                index++;
            }
        }
    }

    public boolean search(int data) {
        if (head == null) {
            return false;
        }else {
            int index = 1;
            while (index <= size) {
                if (head.data == data) {
                    return true;
                }
                head = head.next;
                index++;
            }
        }
        return false;
    }
}
