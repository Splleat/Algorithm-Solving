import java.util.Queue;
import java.util.ArrayDeque;

class Solution {
    boolean solution(String s) {
        System.out.println("Hello Java");
        
        Queue<Character> queue = new ArrayDeque<>();
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                queue.offer(s.charAt(i));
            } else {
                Character v = queue.poll();
                
                if (v == null) {
                    return false;
                }
            }
        }

        return queue.isEmpty();
    }
}