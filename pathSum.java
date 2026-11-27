import java.util.LinkedList;
import java.util.Queue;

public class pathSum {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
            5,4,8,11,null,13,4,7,2,null,1
        }), 26));
    }

    static boolean solution(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        if (root.left == null && root.right == null && root.val == targetSum) {
            return true;
        }
        boolean ans1 = solution(root.left, targetSum - root.val);
        boolean ans2 = solution(root.right, targetSum - root.val);
        return ans1 || ans2;
    }
    static TreeNode createTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null)
            return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int i = 1;

        while (!queue.isEmpty() && i < arr.length) {
            TreeNode curr = queue.poll();

            if (i < arr.length && arr[i] != null) {
                curr.left = new TreeNode(arr[i]);
                queue.offer(curr.left);
            }
            i++;

            if (i < arr.length && arr[i] != null) {
                curr.right = new TreeNode(arr[i]);
                queue.offer(curr.right);
            }
            i++;
        }
        return root;
    }
}
