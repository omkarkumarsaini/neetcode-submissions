class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int current =0;
        int maxCount =0;
        for(int num : nums){
            if (num==1){
                current++;
                if (current> maxCount){
                    maxCount = current;
                }
            }else{
                current = 0;
            }
        }
        return maxCount;
    }
}