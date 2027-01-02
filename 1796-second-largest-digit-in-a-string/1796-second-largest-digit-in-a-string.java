class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        HashSet<Integer> map = new HashSet<>();
        int max = Integer.MIN_VALUE;
        int max2 =-1;

        for(int i=0; i<n; i++){
            char ch = s.charAt(i);
            int number = ch -'0';

            if(Character.isDigit(ch)){
                map.add(number);
            }
        }
        for(int num: map){
            max = Math.max(max, num);
            
        }
        for(int num: map){
            if(num < max){
                max2 = Math.max(max2, num);
            }
        }
        return max2;
 
    }
}