class Solution {
    public int maximalRectangle(char[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;

        int[][] prefixsum=new int[n][m];
        int maxarea=0;

        for(int j=0;j<m;j++){
            int sum=0;
            for(int i=0;i<n;i++){
                sum+=matrix[i][j]-'0';

                if(matrix[i][j]=='0'){
                    sum=0;
                }

                prefixsum[i][j]=sum;
            }
           
        }
        for(int i=0;i<n;i++){
            maxarea=Math.max(maxarea,largestRectangleArea(prefixsum[i]));
        }
        return maxarea;
    }
    public int largestRectangleArea(int[] heights){
        int n=heights.length;
        int maxarea=0;
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()]>=heights[i]){
                int element=st.pop();
                int nse=i;
                int pse=st.isEmpty()?-1:st.peek();

                maxarea=Math.max(maxarea,heights[element]*(nse-pse-1));
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int nse=n;
            int element=st.pop();
            int pse=st.isEmpty()?-1:st.peek();

            maxarea=Math.max(maxarea,heights[element]*(nse-pse-1));
        }
        return maxarea;
    }
}