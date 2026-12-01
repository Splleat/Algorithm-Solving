import java.util.*;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        List<Integer> list = new ArrayList();
        List<Integer> answer = new ArrayList();
        
        for (int v : array) {
            list.add(v);
        }
        
        for (int i = 0; i < commands.length; i++) {
            int a = commands[i][0];
            int b = commands[i][1];
            int k = commands[i][2];
            
            List<Integer> subList = new ArrayList<>();
            
            for (int j = a - 1; j < b; j++) {
                subList.add(list.get(j));
            }
            
            Collections.sort(subList);
            
            answer.add(subList.get(k-1));
        }
        
        return answer.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}