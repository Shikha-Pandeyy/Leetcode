class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<bulbs.size(); i++){
            if(!set.contains(bulbs.get(i))){
                set.add(bulbs.get(i));
                list.add(bulbs.get(i));
            }else{
                set.remove(bulbs.get(i));
                list.remove(Integer.valueOf(bulbs.get(i)));
            }
        }
        Collections.sort(list);
        return list;
    }
}