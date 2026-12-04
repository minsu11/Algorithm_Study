import java.util.*;

class Solution
{
    public int solution(int [][]board)
    {
        int answer = 0;
        int n = board.length;
        int[][] dp = board;
        
        for(int i = 0; i < n; i++){
            for(int j = 0; j < board[i].length ; j++){
                int cur = dp[i][j];
                if(cur == 0){
                    continue;
                }

            
                if(i - 1 >=0 && j -1 >=0){
                    dp[i][j] = Math.min(dp[i-1][j], Math.min(dp[i-1][j-1], dp[i][j-1])) + 1;
                }
                
                if(answer < dp[i][j]){
                    answer = dp[i][j];
                }
                
            }
        }
      
        
        return answer * answer;
    }
}