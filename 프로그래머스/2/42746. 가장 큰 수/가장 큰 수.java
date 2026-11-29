import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        List<String> list = new ArrayList<>();
        
        for (int n : numbers) {
            list.add(String.valueOf(n));
        }
        
        Collections.sort(list, (a, b) -> (b + a).compareTo(a + b));
        
        StringBuilder sb = new StringBuilder();
        
        list.forEach(sb::append);
        
        String value = sb.toString();
        
        if (value.startsWith("0")) {
            return "0";
        }
        
        return value;
    }
}