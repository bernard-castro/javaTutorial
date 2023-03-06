package com.hired.mz;
import java.util.Stack;

/* See also /Google Drive/java/tutorial/src/main/java/com/nisium/StackBracesExcercise.java */
public class StackBraces {

    public static void main(String args[]) {
        String[] inputArr = new String[]{"{}()[]","{[()]}","{[(])}","{{[[(())]]}}"};
        for(String input : inputArr){
            System.out.println(input);
        }
        for(String input : inputArr){
            boolean flag = checkBalancedBraces(input);
            if(flag){   
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }       
        }
	}

    /**
    1) Declare a Stack of type String/character.
    2) Now traverse the expression string expression.
        a) If the current character is a opening bracket (‘(‘ or ‘{‘ or ‘[‘) then push it to stack.
        b) If the current character is a closing bracket (‘)’ or ‘}’ or ‘]’) then pop from stack and if the popped character is the matching opening bracket then fine else parenthesis are not balanced.
    3) After complete traversal, if there is some starting bracket left in stack then "not balanced".
     */
    private static boolean checkBalancedBraces(String input){
        Stack<String> stack = new Stack<String>();
        boolean isBalanced = false;

        for(int i=0; i < input.length(); i++){
            String str = String.valueOf(input.charAt(i));        //store characters as String

            //if opening bracket then push into stack
            if(str.equals("(") || str.equals("[") || str.equals("{")){
                stack.push(str);
            }

            //if closing bracket, pop bracket and compare if it's a pair
            if(str.equals(")") || str.equals("]") || str.equals("}")){
                //if stack becomes empty in between then also it's not balanced
                if(stack.isEmpty()){
                    return false;
                }
                String peek = stack.peek();
                if(peek.equals("(") && str.equals(")")
                        || peek.equals("[") && str.equals("]")
                        || peek.equals("{") && str.equals("}")){
                    stack.pop();
                }
            }
        }
        //if stack is empty at end, then its balanced
        if(stack.isEmpty()){
            isBalanced = true;
        }

        return isBalanced;
    }

}