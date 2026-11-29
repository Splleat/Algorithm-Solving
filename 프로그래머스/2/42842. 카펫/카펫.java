class Solution {
    public int[] solution(int brown, int yellow) {
        int area = brown + yellow;
        
        for (int i = 3; i * i <= area; i++) {
            if (area % i != 0) continue;
            
            int y = i;
            int x = area / i;
            
            if ((x - 2) * (y - 2) == yellow) {
                return new int[]{x, y};
            }
        }
        
        return new int[]{};
    }
}