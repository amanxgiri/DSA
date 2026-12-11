// package DSA_prac.stacks;

// import java.util.ArrayList;
import java.util.*;

public class basicsOfStacks {

    public static void main(String[] args) {

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < 5; i++) {
            stack.push(i + 1);
        }
        for (Integer element : stack) {
            System.out.println(element);
        }

        int top = stack.pop();
        System.out.println("Top Element : " + top);

        System.out.println("Stack after Pop Operation");
        for (Integer element : stack) {
            System.out.println(element);
        }
    }
}
