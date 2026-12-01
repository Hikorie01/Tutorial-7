import java.util.*;

public class PalindromePhrase {
    public static boolean isPalindrome(String str) {
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = Character.toLowerCase(str.charAt(i));
            if (Character.isLetterOrDigit(ch)) {      // ignore spaces and punctuation
                stack.push(ch);
                queue.add(ch);
            }
        }

        // stack gives the characters backward, queue gives them forward
        while (!stack.isEmpty()) {
            if (stack.pop() != queue.remove())
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = Integer.parseInt(in.nextLine().trim());

        for (int k = 0; k < t; k++) {
            String line = in.nextLine();
            if (isPalindrome(line))
                System.out.println("Yes");
            else
                System.out.println("No");
        }
    }
}
