import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class kthSmallestElement2 {
    public static void main(String[] args) {
        System.out.println(solution(creaTreeNode(new Integer[] {
                30, 29, 40, 5, 100, 20, 45
        }), 2));
    }
    // In BST tree inorder traversal give sorted output
    static List<Integer> ans = new ArrayList<>();
    static int solution(TreeNode root, int k) {
        helper(root);
        return ans.get(k - 1);
    }

    static void helper(TreeNode root) {
        if (root == null) {
            return;
        }
        helper(root.left);
        ans.add(root.val);
        helper(root.right);
    }
    static TreeNode creaTreeNode(Integer[] nums) {
        if (nums.length == 0) {
            return null;
        }
        Queue<TreeNode> q = new LinkedList<>();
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
