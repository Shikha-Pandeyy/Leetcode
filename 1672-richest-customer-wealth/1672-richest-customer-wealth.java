class Solution {
    public int maximumWealth(int[][] accounts) {
        int jadaAmer =0;

        for(int i =0; i<accounts.length; i++){
            int ameer =0;
            for(int j=0; j<accounts[i].length; j++){
                ameer += accounts[i][j];

                jadaAmer = Math.max(ameer, jadaAmer);
            }
        }
        return jadaAmer;
    }
}