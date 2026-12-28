class Solution {
    public int countPairs(int[] nums, int k){
        HashMap<Integer,ArrayList<Integer>> map = new HashMap<>();
        int count = 0;
        for(int i = 0;i<nums.length;i++){
            map.putIfAbsent(nums[i],new ArrayList<>());
            for(int j :map.get(nums[i])) if((i*j)%k==0) count++;
            map.get(nums[i]).add(i);
        }return count;
    }
}