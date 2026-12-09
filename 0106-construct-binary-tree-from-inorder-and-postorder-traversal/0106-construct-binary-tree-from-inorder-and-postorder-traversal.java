/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        Map<Integer,Integer> inMap=new HashMap<>();

        for(int i=0;i<inorder.length;i++){
            inMap.put(inorder[i],i);
        }

        TreeNode root=buildTree(postorder,0,postorder.length-1,inorder,0,inorder.length-1,inMap);

        return root;
    }
    public TreeNode buildTree(int[] postorder,int poststart,int postend,int[] inorder,int instart,int inend,Map<Integer,Integer> inMap){
        if(poststart>postend || instart>inend){
            return null;
        }
        TreeNode root=new TreeNode(postorder[postend]);
        int inRoot=inMap.get(root.val);
        int numsleft=inRoot-instart;

        root.left=buildTree(postorder,poststart,poststart+numsleft-1,inorder,instart,inRoot-1,inMap);

        root.right=buildTree(postorder,poststart+numsleft,postend-1,inorder,inRoot+1,inend,inMap);

        return root;
    }
}