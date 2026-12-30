class Solution {
    public int maximumWealth(int[][] accounts) {
        int[] temp = new int[accounts.length];
        for(int i = 0; i<accounts.length; i++){
            int sum = 0;
            for(int j = 0;j<accounts[i].length;j++){
                sum = sum+accounts[i][j];

            }
            temp[i]=sum;
        }
        Arrays.sort(temp);
        return temp[accounts.length-1];
    }
}