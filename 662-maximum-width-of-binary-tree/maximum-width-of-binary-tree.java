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
    class Pair{
        TreeNode node;
        long index;
        Pair(TreeNode node, long index){
            this.node= node;
            this.index=index;
        }

        
    }
    public int widthOfBinaryTree(TreeNode root) {
        Queue<Pair> queue=new LinkedList<>();
        queue.offer(new Pair(root,0));
        int maxwidth=0;
        while(!queue.isEmpty()){
            int size=queue.size();
            long first=queue.peek().index;
                long last=first;
            for(int i=0;i<size;i++){
                
                Pair curr=queue.poll();
                last=curr.index;
                if(curr.node.left!=null){
                    queue.offer(new Pair(curr.node.left,2*curr.index));
                }
                if(curr.node.right!=null){
                    queue.offer(new Pair(curr.node.right,2*curr.index+1));
                }
            }
            
        maxwidth=Math.max(maxwidth,(int)(last-first+1));
        }
        return maxwidth;
        
    }
}