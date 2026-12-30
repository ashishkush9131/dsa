class Solution {
    public int firstMissingPositive(int[] nums){
        HashSet<Integer> set = new HashSet<>();
        int g = 0;
        for(int i = 0;i<nums.length;i++){
            if(g<nums[i]&& nums[i]>0) g=nums[i];
        }
        for(int i = 0;i<nums.length;i++){
            set.add(nums[i]);
        }
        for(int i = 1;i<=g;i++){
            if(set.contains(i))continue;
            else return i;
        }
        return (g+1);
        
    }
}