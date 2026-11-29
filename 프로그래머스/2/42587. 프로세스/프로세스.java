import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;
        
        Queue<Process> q = new ArrayDeque<>();
        
        for (int i = 0; i < priorities.length; i++) {
            q.offer(new Process(i, priorities[i]));
        }
        
        while (!q.isEmpty()) {
            Process target = q.poll();
            
            boolean mustChanged = q.stream()
                .anyMatch(p -> p.priority > target.priority);
            
            if (mustChanged) {
                q.offer(target);
            } else {
                answer++;
                
                if (target.number == location) {
                    return answer;
                }
            }
        }
        
        return -1;
    }
    
    record Process(int number, int priority) {}
}