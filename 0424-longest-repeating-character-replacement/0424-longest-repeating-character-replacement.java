class Solution {
    public int characterReplacement(String s, int k) {
        int l=0;
        int r=0;
        int maxlen=0,maxfreq=0;
        HashMap<Character,Integer> map=new HashMap<>();
        int n=s.length();

        while(r<n){
            char ch=s.charAt(r);
            map.put(ch,map.getOrDefault(ch,0)+1);
            maxfreq=Math.max(maxfreq,map.get(ch));

            if((r-l+1)-maxfreq > k){
                char left=s.charAt(l);
                map.put(left,map.get(left)-1);

                for(int freq:map.values()){
                    maxfreq=Math.max(maxfreq,freq);
                }
                l++;
            }
            if((r-l+1)-maxfreq <=k){
                maxlen=Math.max(maxlen,r-l+1);
            }
            r++;
        }
        return maxlen;
    }
}