import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        // 배포마다 몇 개의 기능?
        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> countList = new ArrayList<>();
        
        for (int i = 0; i < progresses.length; i++) {
            double remain = 100 - progresses[i];
            double speed = speeds[i];
            
            int day = (int) (remain / speed);
            
            if (remain % speed != 0) day++;
            
            queue.offer(day);
        }
        
        while (!queue.isEmpty()) {
            int day = queue.poll();
            int count = 1;
            
            while (!queue.isEmpty() && queue.peek() <= day) {
                queue.poll();
                count++;
            }
            
            countList.add(count);
        }
        
        return countList.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}