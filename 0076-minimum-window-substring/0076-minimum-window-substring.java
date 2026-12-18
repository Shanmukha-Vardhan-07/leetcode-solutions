class Solution {
    public String minWindow(String s, String t) {
        int l=0,r=0,cnt=0;
        int minlen=Integer.MAX_VALUE;
        int sindex=-1;

        HashMap<Character,Integer> map=new HashMap<>();

        int n=s.length();
        int m=t.length();
        for(int i=0;i<m;i++){
            char ch=t.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        while(r<n){
            char ch=s.charAt(r);
            if(map.getOrDefault(ch,0)>0){
                cnt++;
            }
            map.put(ch,map.getOrDefault(ch,0)-1);

            while(cnt==m){
                if(r-l+1<minlen){
                    minlen=r-l+1;
                    sindex=l;
                }

                char left=s.charAt(l);
                map.put(left,map.get(left)+1);
                if(map.get(left)>0){
                    cnt--;
                }
                l++;
            }
            r++;
        }
        return sindex==-1?"":s.substring(sindex,sindex+minlen);
    }
}