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
    public boolean isBalanced(TreeNode root) {
        if(root==null){
            return true;
        }
            Queue<TreeNode> queue=new LinkedList<>();
            queue.offer(root);
            while(!queue.isEmpty()){
                TreeNode node=queue.poll();
                int leftHeight=height(node.left);
                int rightHeight=height(node.right);
              if ( Math.abs(leftHeight-rightHeight)>1){
               return false;
              }


            
            if(node.left!=null){
                queue.offer(node.left);
            }
            if(node.right!=null){
                queue.offer(node.right);
            }
            }
            return true;
        
    }
        private int height(TreeNode root){
            if(root==null){
                return 0;
            }
            Queue<TreeNode> queue=new LinkedList<>();
            queue.offer(root);
            int height=0;
            while(!queue.isEmpty()){
                int size=queue.size();
                while(size-->0){
                    TreeNode node=queue.poll();
                    if(node.left!=null){
                        queue.offer(node.left);
                    }
                    if(node.right!=null){
                        queue.offer(node.right);
                    }
                }
                height++;
            }
            return height;
        
        }
        }
        
    
