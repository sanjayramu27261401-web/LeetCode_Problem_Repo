class Solution {
    public int arrayPairSum(int[] nums) {
    Arrays.sort(nums);
    int s=0;
    for(int itr = 0; itr < nums.length; itr += 2){
        s += nums[itr];
    }
    return s;
}
}