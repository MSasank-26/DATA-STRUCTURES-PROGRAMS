/*
Question:
Write a Program for Evaluation given postfix expression.
*/

import java.util.Stack;

public class PostfixExpressionEvaluation {

    static int evaluate(String expression) {

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {

            char ch = expression.charAt(i);

            // Ignore spaces
            if (ch == ' ')
                continue;

            // If operand
            if (Character.isDigit(ch)) {
                stack.push(ch - '0');
            }

            // Operator
            else {

                int val2 = stack.pop();
                int val1 = stack.pop();

                switch (ch) {

                    case '+':
                        stack.push(val1 + val2);
                        break;

                    case '-':
                        stack.push(val1 - val2);
                        break;

                    case '*':
                        stack.push(val1 * val2);
                        break;

                    case '/':
                        stack.push(val1 / val2);
                        break;
                }
            }
        }

        return stack.pop();
    }

    public static void main(String[] args) {

        String expression = "23*54*+9-";

        System.out.println("Postfix Expression: " + expression);

        System.out.println("Evaluation Result: " +
                evaluate(expression));
    }
}
