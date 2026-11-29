import java.util.Queue;
import java.util.ArrayDeque;

class Solution {
    boolean solution(String s) {
        Queue<Character> queue = new ArrayDeque<>();
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                queue.offer(s.charAt(i));
            } else {
                if (queue.isEmpty()) {
                    return false;
                }
                
                queue.poll();
            }
        }

        return queue.isEmpty();
    }
}