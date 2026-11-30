class Solution {
    public int solution(int[] numbers, int target) {   
        return dfs(numbers, 0, 0, target);
    }
    
    int dfs(int[] numbers, int index, int value, int target) {
        if (index >= numbers.length) {
            if (value == target) return 1;
            
            return 0;
        }
        int val1 = dfs(numbers, index + 1, value + numbers[index], target);
        int val2 = dfs(numbers, index + 1, value - numbers[index], target);
        
        return val1 + val2;
    }
}