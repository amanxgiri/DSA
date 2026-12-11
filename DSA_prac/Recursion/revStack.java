// package DSA_prac.Recursion;

import java.util.*;

public class revStack {

    public static void reverseStack(Deque<Integer> stack) {

        if (stack.isEmpty()) {
            return;
        }

        int top = stack.pop();
        reverseStack(stack);
        // insertAtBottom with auxilliary space - O(N)

        Deque<Integer> temp = new ArrayDeque<>();
        while (!stack.isEmpty()) {
            temp.push(stack.pop());
        }

        stack.push(top);
        while (!temp.isEmpty()) {
            stack.push(temp.pop());
        }

    }

    public static void insertAtBottom(Deque<Integer> stack, int element) {
        if (stack.isEmpty()) {
            stack.push(element);
            return;
        }

        int top = stack.pop();
        insertAtBottom(stack, element);
        stack.push(top);
    }

    // this takes Auxiliary space as O(1) because we are using
    // a recursive fun insertAtBottom to insert at bottom of the stack
    //
    public static void revStackNew(Deque<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }

        int top = stack.pop();
        revStackNew(stack);
        insertAtBottom(stack, top);
    }

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);

        System.out.println("Stack before reverse " + stack);
        revStackNew(stack);
        System.out.println("stack after reverse: " + stack);
    }

    // will java support passing by reference -
    // java automatically passes by reference but to send copy we use
    // Array.copyOf() method
}
