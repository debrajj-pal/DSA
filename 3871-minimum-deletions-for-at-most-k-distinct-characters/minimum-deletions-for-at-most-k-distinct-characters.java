class Solution {
    public int minDeletion(String s, int k) {
         int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        List<Integer> counts=new ArrayList<>();
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                counts.add(freq[i]);
            }
        }
        Collections.sort(counts);

        int distinct = counts.size();

        int d = distinct - k;
        if(d<=0){
            return 0;
        }
        int ans=0;
        for(int i=0;i<d;i++){
            ans+=counts.get(i);
        }
        return ans;


        
    }
}