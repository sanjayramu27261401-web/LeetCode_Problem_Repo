class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int a=0;
        int b=0;
        for(int n:nums){
            if(n==1){
                b++;
            }
            else{
                a=Math.max(a,b);
                b=0;
            }
        }
        return a>b ? a : b;
    }
}