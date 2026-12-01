import java.util.*;

public class StackQueue {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = Integer.parseInt(in.nextLine().trim());

        for (int k = 0; k < t; k++) {
            String line = in.nextLine();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int i = 0; i < line.length(); i++) {
                char ch = line.charAt(i);
                if (Character.isLetter(ch)) {
                    stack.push(ch);                    // letter -> push
                } else if (ch == '*') {
                    if (!stack.isEmpty())
                        queue.add(stack.pop());        // pop, then enqueue
                }
            }

            // stack content (from top), then queue content (from front)
            String out = "[ ";
            while (!stack.isEmpty())
                out += stack.pop() + " ";
            out += "] [ ";
            while (!queue.isEmpty())
                out += queue.remove() + " ";
            out += "]";
            System.out.println(out);
        }
    }
}
