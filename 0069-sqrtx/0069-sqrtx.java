class Solution {
    public int mySqrt(int x) {
        if(x==1)return 1;
        int low = 0;
        int high = x/2;
        while(low<=high){
            int mid = low + (high-low) / 2;
            long sqr = (long)mid*mid;
            if(sqr==x)return mid;
            else if(sqr<x)low = mid +1;
            else high = mid -1;
        }
        return high;
    }
}