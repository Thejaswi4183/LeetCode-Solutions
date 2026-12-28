package RemoveDuplicateLetters;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

class Solution {
    public String removeDuplicateLetters(String s) {
        int[] lastIndex = new int[26];
        boolean[] visited = new boolean[26];

        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int index = ch - 'a';

            if (visited[index]) {
                continue;
            }

            while (!stack.isEmpty() && stack.peek() > ch && lastIndex[stack.peek() - 'a'] > i) {

                char removed = stack.pop();
                visited[removed - 'a'] = false;
            }

            stack.push(ch);
            visited[index] = true;
        }

        StringBuilder result = new StringBuilder();

        Iterator<Character> iterator = stack.descendingIterator();

        while (iterator.hasNext()) {
            result.append(iterator.next());
        }

        return result.toString();
    }
}
