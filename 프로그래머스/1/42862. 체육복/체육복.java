import java.util.*;

class Solution {
    public int solution(int n, int[] lost, int[] reserve) {
        List<Integer> lostList = new ArrayList();
        List<Integer> reserveList = new ArrayList();
        int answer = n - lost.length;
        
        for (int l : lost) {
            lostList.add(l);
        }
        
        for (int r : reserve) {
            reserveList.add(r);
        }
        
        Collections.sort(lostList);
        Collections.sort(reserveList);
        
        List<Integer> duplicate = new ArrayList();
        
        for (int l : lostList) {
            for (int r : reserveList) {
                if (l == r) {
                    answer++;
                    duplicate.add(l);
                    break;
                }
            }
        }
        
        lostList.removeIf(l -> duplicate.contains(l));
        reserveList.removeIf(r -> duplicate.contains(r));
        
        for (int l : lostList) {
            for (int r : reserveList) {
                if (r == l + 1 || r == l - 1) {
                    answer++;
                    reserveList.remove(Integer.valueOf(r));
                    break;
                }
            }
        }
        
        return answer;
    }
}