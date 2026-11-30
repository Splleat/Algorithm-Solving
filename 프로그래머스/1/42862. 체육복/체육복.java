import java.util.*;

class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        int answer = 0;
        
        int[] exists = new int[n + 1];
        
        Arrays.fill(exists, 1);
        
        for (int l : lost) {
            exists[l]--;
        }
        
        for (int r : reserve) {
            exists[r]++;
        }
        
        for (int i = 1; i < n + 1; i++) {
            if (exists[i] == 0) {
                if (i > 1 && exists[i-1] > 1) {
                    exists[i]++;
                    exists[i-1]--;
                } else if (i < n && exists[i+1] > 1) {
                    exists[i]++;
                    exists[i+1]--;
                }
            }
        }
        
        for (int i = 1; i < n + 1; i++) {
            if (exists[i] > 0) {
                answer++;
            }
        }
        
        return answer;
    }
}