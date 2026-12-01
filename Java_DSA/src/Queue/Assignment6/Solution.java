package Queue.Assignment6;

import java.util.Stack;

class Solution {
    public void sortStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }

        int temp = stack.pop();

        sortStack(stack);

        insertSorted(stack, temp);
    }

    public void insertSorted(Stack<Integer> stack, int x) {
        if (stack.isEmpty() || stack.peek() <= x) {
            stack.push(x);
            return;
        }

        int temp = stack.pop();

        insertSorted(stack, x);

        stack.push(temp);
    }
}
