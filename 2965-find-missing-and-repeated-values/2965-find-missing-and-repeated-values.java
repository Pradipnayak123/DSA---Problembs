class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int row = grid.length;
        long n = (long)row*row;
        long sn = (n*(n+1))/2;
        long sn2 = (n*(n+1)*(2*n+1))/6;
        long s= 0;
        long s2 = 0;
        for(int i=0;i<row;i++){
            for(int j=0;j<grid[i].length;j++){
                s+=grid[i][j];
                s2+=(long)grid[i][j] * (long)grid[i][j];
            }
        }
        long val1 = s-sn;
        long val2 = s2-sn2;
        val2 = val2/val1;
        long x = (val1+val2)/2;
        long y = val2 - x;

        return new int[]{(int)x,(int)y};

    }
}