class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        if(nums.length==0){
            return result;
        }
        int i=0;
        while(i<nums.length){
            int start=nums[i];
            while(i+1<nums.length && nums[i+1] == nums[i]+1){
                i++;
            }
            if(nums[i]==start){
                result.add(String.valueOf(start));
            }
            else{
                result.add(start + "->" + nums[i]);
            }
            i=i+1;
        }
        return result;
    }
}