import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        List<Integer> list = new ArrayList<>();
        
        for (int n : numbers) {
            list.add(n);
        }
        
        Collections.sort(list, (a, b) -> {            
            String val1 = String.valueOf(a) + String.valueOf(b);
            String val2 = String.valueOf(b) + String.valueOf(a);
            
            return (val2 + val1).compareTo(val1 + val2);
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