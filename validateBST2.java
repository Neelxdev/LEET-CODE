import java.util.ArrayDeque;
import java.util.Queue;

public class validateBST2 {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
            20,10,30,21,15,25,35
        })));
    }

    static boolean solution(TreeNode root) {
        return helper(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    static boolean helper(TreeNode root, Long min, Long max) {
        if (root == null) {
            return true;
        }
        if (root.val <= min || root.val >= max) {
            return false;
        }
        boolean leftAns = helper(root.left, min, (long) root.val);
        boolean rightAns = helper(root.right, (long) root.val, max);
        return leftAns && rightAns;
    }
    static TreeNode createTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null)
            return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> queue = new ArrayDeque<>();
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
