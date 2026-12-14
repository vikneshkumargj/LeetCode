class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n = nums.length;
        int n1 = binarysearch(nums,target,true);
        int n2 = binarysearch(nums,target,false);
        return new int[] {n1,n2};
    }


    public static int binarysearch(int[] nums , int target , boolean front){
        int n = nums.length;
        int low = 0;
        int high = n-1;
        int ans = -1;
        while(low<=high){
            int mid = low + (high - low) /2;
            if(nums[mid]>target){
                high = mid -1;
            }
            else if(nums[mid]<target){
                low = mid +1;
            }
            else{
                ans = mid;
                if(front)high = mid -1;
                else low = mid+1;
            }
        }
        return ans;
    }
}