import java.util.ArrayDeque;
import java.util.Queue;

public class validateBST {
    public static void main(String[] args) {

    }

    static boolean solution(TreeNode root) {
        if (root == null) {
            return true;
        }
        if (root.val < root.left.val ||root.val > root.right.val) {
            return false;
        }
        boolean leftAns = solution(root.left);
        boolean rightAns = solution(root.right);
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
