class Solution {
    public int solution(int n, int[][] computers) {
        boolean[][] visited = new boolean[n][n];
        
        int answer = 0;
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (visited[i][j]) continue;
                
                if (computers[i][j] == 1) {
                    answer++;
                    visited[i][j] = true;
                    dfs(computers, j, n, visited);
                }
            }
        }
        
        return answer;
    }
    
    void dfs(int[][] computers, int current, int n, boolean[][] visited) {
        for (int i = 0; i < n; i++) {
            if (visited[current][i]) continue;
            
            if (computers[current][i] == 1) {
                visited[current][i] = true;
                dfs(computers, i, n, visited);
            }
        }
    }
}