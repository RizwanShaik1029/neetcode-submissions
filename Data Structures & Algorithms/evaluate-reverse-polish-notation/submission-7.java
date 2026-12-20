class Solution {
    public int evalRPN(String[] s) {
        int ans = 0;
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < s.length; i++) {
            if (s[i].equals("+") || s[i].equals("-") || s[i].equals("*") || s[i].equals("/")) {
                int op1 = Integer.parseInt(stack.pop());
                int op2 = Integer.parseInt(stack.pop());
                if (s[i].equals("+")) {
                    ans = op2 + op1;
                } else if (s[i].equals("-")) {
                    ans = op2 - op1;
                } else if (s[i].equals("*")) {
                    ans = op2 * op1;
                } else {
                    ans = op2 / op1;
                }
                stack.push(String.valueOf(ans));
            } else {
                stack.push(s[i]);
            }
        }
        return Integer.parseInt(stack.pop());

        /*
        Stack<String> st1 = new Stack<>();
        boolean flag = false;
        int val1 = Integer.parseInt(tokens[0]);

        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].equals("+") || tokens[i].equals("*") || tokens[i].equals("/")
                || tokens[i].equals("-")) {
                st1.push(tokens[i]);
                flag = true;
            }
            if ((!tokens[i].equals("+") && !tokens[i].equals("*") && !tokens[i].equals("/")
                    && !tokens[i].equals("-"))) {
                st1.push(tokens[i]);
            }

            if (!st1.isEmpty() && flag == true) {
                String opera = st1.pop();
                int val2 = Integer.parseInt(st1.pop());
                val1 = Integer.parseInt(st1.pop());
                if (opera.equals("+")) {
                    val1 = val1 + val2;
                } else if (opera.equals("*")) {
                    val1 = val1 * val2;
                } else if (opera.equals("/")) {
                    val1 = val1 / val2;
                } else if (opera.equals("-")) {
                    val1 = val1 - val2;
                }
                st1.push(String.valueOf(val1));
                flag = false;
            }
        }
        return val1;
*/
        /*
        Stack<String> st1 = new Stack<>();
        Stack<String> st2 = new Stack<>();
        int val1 = Integer.parseInt(tokens[0]);

        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].equals("+") || tokens[i].equals("*") || tokens[i].equals("/")
                || tokens[i].equals("-")) {
                st1.push(tokens[i]);
            }
            if ((!tokens[i].equals("+") && !tokens[i].equals("*") && !tokens[i].equals("/")
                    && !tokens[i].equals("-"))) {
                st2.push(tokens[i]);
            }

            if (!st1.isEmpty()) {
                String opera = st1.peek();
                int val2 = Integer.parseInt(st2.pop());
                 val1 = Integer.parseInt(st2.pop());
                if (opera.equals("+")) {
                    val1 = val1 + val2;
                } else if (opera.equals("*")) {
                    val1 = val1 * val2;
                } else if (opera.equals("/")) {
                    val1 = val1 / val2;
                } else if (opera.equals("-")) {
                    val1 = val1 - val2;
                }
                st1.pop();
                st2.push(String.valueOf(val1));
            }
        }
        return val1;

        */
    }
}
