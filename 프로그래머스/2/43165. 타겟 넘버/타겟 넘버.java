class Solution {
    public int solution(int[] numbers, int target) {
        int answer = dfs(numbers, 0, 0, target);
        
        return answer;
    }
    
    int dfs(int[] numbers, int count, int value, int target) {
        if (count == numbers.length) {
            if (value == target) {
                return 1;
            }
            
            return 0;
        }
        
        int result1 = dfs(numbers, count + 1, value + numbers[count], target);
        int result2 = dfs(numbers, count + 1, value - numbers[count], target);
        
        return result1 + result2;
    }
}