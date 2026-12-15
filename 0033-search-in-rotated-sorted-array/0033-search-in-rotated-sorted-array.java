class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        if(n==1 && target==nums[0])return (0);
        int peak = -1;
        int low = 0;
        int high = nums.length-1;

        while(low<=high){
            int mid = low + (high-low) / 2;
            if(mid<high && nums[mid]>nums[mid+1]){
                peak = mid;
                break;
            }
            else if(low<mid && nums[mid]<nums[mid-1]){
                peak = mid-1;
                break;
            }
            else if(nums[mid]<=nums[low]){
                high = mid -1;
            }
            else{
                low = mid +1;
            }
        }
        
        int ans = -1;
        if(peak!=-1){
            ans = bs(nums,target,0,peak);
            if(ans==-1){
               ans = bs(nums,target,peak+1,n-1); 
            }
        }
        else{
            ans = bs(nums,target,0,n-1);
        }
        return ans;
    }

    public static int bs(int[] nums,int target , int low , int high){
        int n = nums.length;
        while(low<=high){
            int mid = low + (high-low) / 2;
            if(nums[mid]==target)return mid;
            else if(nums[mid] > target)high = mid - 1;
            else low = mid + 1;
        }
        return -1;
    }
}