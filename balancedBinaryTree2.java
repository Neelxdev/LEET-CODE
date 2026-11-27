import java.util.ArrayDeque;
import java.util.Queue;

public class balancedBinaryTree2 {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
        9,4,15,null,null,10,20,5,null,null,null,4
      })));  
    }
    
    static boolean solution(TreeNode root) {
        int h = optimizedHeight(root);
        return isBalanced;
        
    }
    public static boolean isBalanced = true;

    static int optimizedHeight(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftHeight = optimizedHeight(root.left);
        int rightHeight = optimizedHeight(root.right);
        if (Math.abs(rightHeight - leftHeight) > 1) {
            isBalanced = false;
        }
        return 1 + Math.max(leftHeight, rightHeight);
    }

    static TreeNode createTree(Integer[] nums) {
        if (nums.length == 0) {
            return null;
        }
        Queue<TreeNode> q = new ArrayDeque<>();
        TreeNode root = new TreeNode(nums[0]);
        q.offer(root);
        int i = 1;
        while (i < nums.length && !q.isEmpty()) {
            TreeNode currNode = q.poll();
            if (i < nums.length && nums[i] != null) {
                currNode.left = new TreeNode(nums[i]);
                q.offer(currNode.left);
            }
            i++;
            if (i < nums.length && nums[i] != null) {
                currNode.right = new TreeNode(nums[i]);
                q.offer(currNode.right);
            }
            i++;
        }
        return root;

    }
}
