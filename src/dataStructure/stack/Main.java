package dataStructure.stack;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Main {
    static void main() {

        // Stack is LIFO structure, Last-in First-out
        // Stack stores element in vertical direction, It looks like a tower of things
        // Push() is using to add element to Stack
        // Pop() to get and delete the element from Stack
        // Peak() to get but not delete
        // Search() to search element

        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println(stack.size());
        stack.add(3,3);
        System.out.println(stack.size());
        System.out.println(stack.search(0));
        int i = 1;
        while (i <= stack.size()) {
            System.out.print(stack.search(i) + " ");
            i++;
        }
    }
}
