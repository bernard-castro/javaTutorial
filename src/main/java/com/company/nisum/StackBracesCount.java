package com.company.nisum;

import java.util.HashMap;
import java.util.Stack;

/* see also /Google Drive/java/tutorial/src/main/java/com/hired/mz/StackBraces.java */

public class StackBracesCount {
    public static void main(String[] args) {
        String input = new String("[()]{}{[()()]()}");
        HashMap<String, Integer> map = new HashMap<>();
        map.put("[]", 0);
        map.put("{}", 0);
        map.put("()", 0);
        Stack<String> stack = new Stack<>();
        for (int i = 0; i < input.length(); i++) {
            String item = String.valueOf(input.charAt(i));
            if (stack.empty()) {
                stack.push(item);
            } else {
                String tmpKey = stack.peek().concat(item);
                if (map.containsKey(tmpKey)) {
                    map.put(tmpKey, map.get(tmpKey) + 1);
                    stack.pop();
                } else {
                    stack.push(item);
                }
            }
        }
        System.out.println("stack: " + stack);
        System.out.println("map: " + map);
    }
}
