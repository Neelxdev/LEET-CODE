import java.util.LinkedList;
import java.util.Queue;

public class tree {
    public static void main(String[] args) {

    }

    static TreeNode creareTree(Integer[] nums) {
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

    static TreeNode createTreeFromList(Integer[] nums, int i) {
        if (i >= nums.length|| nums[i] == null) {
            return null;
        }
        TreeNode root = new TreeNode(nums[i]);
        TreeNode currNode = root;
        currNode.left = createTreeFromList(nums, 2 * i + 1);
        currNode.right = createTreeFromList(nums, 2 * i + 2);
        
        return root;

    }
}
