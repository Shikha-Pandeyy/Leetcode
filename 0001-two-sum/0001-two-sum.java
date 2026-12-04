class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        int num = 0;

        for(int i=0; i<nums.length; i++){
            num =target - nums[i];
            if(!map.containsKey(num)){
                map.put(nums[i], i);
            }else{
            return new int[]{map.get(num), i};
            }
        }
        return new int[]{};
    }
}