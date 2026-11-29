import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
        int answer = 0;
        
        Queue<Process> q = new ArrayDeque<>();
        PriorityQueue<Integer> priority = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        
        for (int i = 0; i < priorities.length; i++) {
            q.offer(new Process(i, priorities[i]));
            priority.offer(priorities[i]);
        }
        
        while (!q.isEmpty()) {
            Process target = q.poll();
            int targetPriority = priority.peek();
            
            if (target.priority == targetPriority) {
                answer++;
                priority.poll();
                
                if (target.number == location) {
                    return answer;
                }
            } else {
                q.offer(target);
            }
        }
        
        return -1;
    }
    
    record Process(int number, int priority) {}
}