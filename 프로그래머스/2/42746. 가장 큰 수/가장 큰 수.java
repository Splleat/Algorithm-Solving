import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        List<Integer> list = new ArrayList<>();
        
        for (int n : numbers) {
            list.add(n);
        }
        
        Collections.sort(list, (a, b) -> {
            if (a == 0 || b == 0) {
                return Integer.compare(b, a);
            }
            
            String val1 = String.valueOf(a) + String.valueOf(b);
            String val2 = String.valueOf(b) + String.valueOf(a);
            
            return Integer.compare(Integer.parseInt(val2), Integer.parseInt(val1));
        });
        
        StringBuilder sb = new StringBuilder();
        
        list.forEach(sb::append);
        
        String value = sb.toString();
        
        if (value.startsWith("0")) {
            return "0";
        }
        
        return value;
    }
}