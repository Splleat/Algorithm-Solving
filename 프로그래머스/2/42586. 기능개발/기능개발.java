import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        int[] answer = {};
        
        Queue<Integer> jobQueue = new ArrayDeque<>();
        List<Integer> results = new ArrayList<>();
        
        for (int i = 0; i < progresses.length; i++) {
            int day = (int) Math.ceil((double) (100 - progresses[i]) / (double) speeds[i]);
            
            jobQueue.offer(day);
        }
        
        while (!jobQueue.isEmpty()) {
            int next = jobQueue.poll();
            int count = 1;
            
            while (!jobQueue.isEmpty() && next >= jobQueue.peek()) {
                count++;
                jobQueue.poll();
            }
            
            results.add(count);
        }
        
        return results.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}