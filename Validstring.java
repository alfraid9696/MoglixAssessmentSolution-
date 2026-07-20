import java.util.Scanner;
import java.util.Stack;

public class Validstring {
    public int validstring(String s) {
        int maxlen = 0;
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                stack.push(i);
            } else { 
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxlen = Math.max(maxlen, i - stack.peek());
                }
            }
        }return maxlen;
     }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string");
        String input = sc.nextLine();
        Validstring obj = new Validstring();
        int ans = obj.validstring(input);
        System.out.println("Longest valid parentheses substring: " + ans);

    }
}