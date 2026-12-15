class Solution {
    public int mySqrt(int x) {
        int low = 0;
        int high = x/2;
        int ans = 0;
        if(x==0)return 0;
        if(x<4)return 1;
        while(low<=high){
            int mid = low + (high-low) / 2;
            if(mid==0)return 0;
            if(mid<=x/mid){
                ans = mid;
                low = mid + 1;
            }
            else{
                high = mid -1;
            }
        }
        return ans;
    }
}