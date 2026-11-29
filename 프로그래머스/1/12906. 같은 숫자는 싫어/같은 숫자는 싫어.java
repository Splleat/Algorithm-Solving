import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
        int memory = arr[0];
        
        List<Integer> result = new ArrayList<Integer>();
        
        result.add(arr[0]);
        
       for (int value : arr) {
           if (value == memory) continue;
           
           result.add(value);
           memory = value;
       }

        return result.stream()
            .mapToInt(Integer::intValue)
            .toArray();
    }
}