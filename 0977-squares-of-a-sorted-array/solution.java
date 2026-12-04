class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        int left=0;
        int right=n-1;
        int[] arr=new int[n];
        int index=n-1;
        while(left<=right){
            if(nums[left]*nums[left]<nums[right]*nums[right]){
                arr[index--]=nums[right]*nums[right];
                right--;

            }
            else{
                arr[index--]=nums[left]*nums[left];
                left++;
            }
        }
        return arr;
        
    }
}