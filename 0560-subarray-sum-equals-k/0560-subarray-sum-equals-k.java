class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        int prefix = 0;
        int count = 0;
        //map.put(0,1);//(prefix , count)
        for(int i=0;i<n;i++){
            prefix += nums[i];
            if(prefix==k)count++;
            int rem = prefix - k;
            if(map.containsKey(rem)){
                count += map.get(rem);
            }

            if(map.containsKey(prefix)){
                map.put(prefix,map.get(prefix)+1);
            }else{
                map.put(prefix,1);
            }
        }
        return count;
    }
}