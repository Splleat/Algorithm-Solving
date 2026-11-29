import java.util.*;

class Solution {
    public int[] solution(int brown, int yellow) {
        // 10, 2 -> 4 x 3
        // 12, 3 -> 5 x 3
        // 14, 6 -> 5 x 4
        // 16, 9 -> 5 x 5
        // 32, 24 -> 14 x 4
        // 26, 24 -> 10 x 5
        List<Integer> list = new ArrayList<>();
        
        int value = brown + yellow;
        
        for (int i = 1; i <= value; i++) {
            if (value % i == 0)
                list.add(i);
        }
        
        int idx = list.size() % 2 == 0 ? list.size() / 2 : list.size() / 2 + 1;
        
        for (int i = 0; i < idx; i++) {
            int x = list.get(list.size() - i - 1);
            int y = list.get(i);
            
            if ((x - 2) * (y - 2) == yellow) {
                return new int[]{x, y};
            }
        }
        
        return new int[]{0, 0};
    }
}