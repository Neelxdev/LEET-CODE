import java.util.LinkedList;
import java.util.Queue;

public class kthSmallestElement3 {
    static int ans = -1;
    static int count = 0;
    public static void main(String[] args) {
        System.out.println(solution(creaTreeNode(new Integer[] {
                30, 20, 40, 5, 1, 20, 45
        }), 2));
    }

    static int solution(TreeNode root, int k) {
        helper(root, k);
        return ans;
    }

    static void helper(TreeNode root, int k) {
        if (root == null) {
            return;
        }
        helper(root.left, k);
        count = count + 1;
        if (count == k) {
            ans = root.val;    
        }
        helper(root.right, k);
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
