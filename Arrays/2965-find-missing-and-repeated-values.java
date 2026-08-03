class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length;
        int total = n * n;
        
        int a = -1, b = -1;
        
        // har number 1 se n*n tak check karo
        for (int num = 1; num <= total; num++) {
            int count = 0;
            
            // grid mein poora traverse karo aur count karo ye number kitni baar aaya
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] == num) {
                        count++;
                    }
                }
            }
            
            if (count == 2) {
                a = num;  // ye repeat ho raha hai
            } else if (count == 0) {
                b = num;  // ye missing hai
            }
        }
        
        return new int[]{a, b};
    }
}