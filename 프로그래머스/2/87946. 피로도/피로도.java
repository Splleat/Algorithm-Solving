class Solution {
    int answer = 0;
    
    public int solution(int k, int[][] dungeons) {
        
        boolean[] visited = new boolean[dungeons.length];
        
        search(dungeons, k, 0, visited);
        
        return answer;
    }
    
    void search(int[][] dungeons, int k, int count, boolean[] visited) {
        answer = Math.max(count, answer);
        
        for (int i = 0; i < dungeons.length; i++) {
            if (visited[i]) continue;
            if (k < dungeons[i][0]) continue;
            
            visited[i] = true;
            search(dungeons, k - dungeons[i][1], count + 1, visited);
            visited[i] = false;
        }
    }
}