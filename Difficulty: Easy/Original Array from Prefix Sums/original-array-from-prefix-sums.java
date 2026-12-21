class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        int n = presum.length;
        ArrayList<Integer> res = new ArrayList<>();
        res.add(presum[0]);
        for(int i=1;i<n;i++){
            int ans = presum[i] - presum[i-1];
            res.add(ans);
        }

       return res;
    }
}

