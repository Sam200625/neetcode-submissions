class Solution {
    public int climbStairs(int n) {
    if(n <= 2){
        return n;
    }
    else{
        int[] self = new int[n+1];
        self[1] = 1;
        self[2] = 2;
        for(int i = 3; i <= n; i++){
            self[i] = self[i-1] + self[i-2];
        }
        return self[n];
    }
}
}
