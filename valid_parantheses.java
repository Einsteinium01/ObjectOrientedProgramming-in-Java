class Solution {
    public boolean isValid(String s) {
        int top = -1;
        char[] arr = s.toCharArray();
        if (arr.length % 2 != 0) {
            return false;
        }
        char[] stack = new char[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == '(' || arr[i] == '{' || arr[i] == '[') {
                stack[++top] = arr[i];
            } else {
                if (top < 0) return false;
                if ((arr[i] == ')' && stack[top] != '(') ||
                    (arr[i] == '}' && stack[top] != '{') ||
                    (arr[i] == ']' && stack[top] != '[')) {
                    return false;
                }
                top--;
            }
        }
        return top == -1;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        String s = "({[]})";
        System.out.println(sol.isValid(s)); 
        s = "({[})";
        System.out.println(sol.isValid(s)); 
        s = "({[]})()";
        System.out.println(sol.isValid(s));

    }
}