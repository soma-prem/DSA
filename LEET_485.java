class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int maxcount = 0;
        int j = 0;

        while(j<nums.length){
            if(nums[j]==1){
                count++;
            }else{
                maxcount = Math.max(maxcount,count);
                count = 0;
            }
            j++;
        }
        maxcount = Math.max(maxcount, count);
        return maxcount;
    }
}