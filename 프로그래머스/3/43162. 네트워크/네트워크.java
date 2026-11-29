class Solution {
    public int solution(int n, int[][] computers) {
        int answer = 0;
        
        boolean[] visited = new boolean[n];
        
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                visited[i] = true;
                answer++;
                dfs(computers, i, n, visited);
            }
        }
        return answer;
    }
    
    void dfs(int[][] computers, int current, int n, boolean[] visited) {
        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;
            
            if (computers[current][i] == 1) {
                visited[i] = true;
                dfs(computers, i, n, visited);
            }
        }
    }
}