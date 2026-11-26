import java.util.Stack;

class Solution {
    public void reverseString(char[] s) {
        Stack<Character> stack = new Stack<>(); 
        
        
        
        for (int i = 0; i < s.length; i++) {
            stack.push(s[i]);
        }
        
       
        for (int i = 0; i < s.length; i++) {
            s[i] = stack.pop();
        }
    }
    public static void main(String[] args) {
        Solution solution = new Solution();
        char[] s = {'h', 'e', 'l', 'l', 'o'};
        solution.reverseString(s);
        System.out.println(s); 
    }
}