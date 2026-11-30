import java.util.*;

class Solution {
    public int solution(int[] scoville, int K) {
        int answer = 0;
        
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        
        for (int s : scoville) {
            heap.offer(s);
        }
        
        while (true) {
            int s1 = heap.poll();
            
            if (s1 >= K) {
                return answer;
            }
            
            if (heap.isEmpty()) {
                return -1;
            }
            
            int s2 = heap.poll();
            
            int mixed = s1 + (s2 * 2);
            heap.offer(mixed);
            
            answer++;
        }
    }
}