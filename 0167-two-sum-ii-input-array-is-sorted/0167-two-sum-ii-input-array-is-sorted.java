class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int num = 0;

        for(int i=0; i<numbers.length; i++){
            num =target - numbers[i];
            if(!map.containsKey(num)){
                map.put(numbers[i], i);
            }else{
            return new int[]{map.get(num)+1, i+1};
            }
        }
        return new int[]{};        
    }        
}