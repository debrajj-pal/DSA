class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int max1=nums[nums.length-1];
        int max2=nums[nums.length-2];
        int min1=nums[0];
        int min2=nums[1];
        long prod1=(long)max1*max2*100000L;
        long prod2=(long)min1*min2*100000L;
        long prod3=(long)max1*min1*-100000L;


        return Math.max(prod1,Math.max(prod3,prod2));

        
    }
}