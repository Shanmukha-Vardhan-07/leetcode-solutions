class Solution {
    public List<Integer> getRow(int rowIndex) {
        ArrayList<Integer> ans=new ArrayList<>();
        long val=1;
        ans.add((int)val);
        for(int col=1;col<=rowIndex;col++){
            val=val*(rowIndex-col+1)/col;
            ans.add((int)val);
        }
        return ans;
    }
}