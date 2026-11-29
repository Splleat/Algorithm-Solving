import java.util.*;

class Solution {
    public int solution(int[][] maps) {
        int answer = 0;
        
        int n = maps.length;
        int m = maps[0].length;
        
        int[] dx = { -1, 1, 0, 0 };
        int[] dy = { 0, 0, -1, 1 };
        
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{0, 0});
        
        int[][] dist = new int[n][m];
        dist[0][0] = 1;
        
        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int curX = current[0];
            int curY = current[1];
            
            if (curX == n - 1 && curY == m - 1) return dist[curX][curY];
            
            for (int i = 0; i < 4; i++) {
                int nextX = curX + dx[i];
                int nextY = curY + dy[i];
                
                if (nextX < 0 || nextY < 0 || nextX >= n || nextY >= m) continue;
                if (maps[nextX][nextY] == 0) continue;
                if (dist[nextX][nextY] != 0) continue;
                
                queue.offer(new int[]{nextX, nextY});
                dist[nextX][nextY] = dist[curX][curY] + 1;
            }
        }
        
        
        return -1;
    }
}