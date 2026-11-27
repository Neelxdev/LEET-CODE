import java.util.LinkedList;
import java.util.Queue;

public class postOrderTraversal {
    public static void main(String[] args) {
        solution(createTree(new Integer[] {
                1, null, 2, 3
        }));
    }

    static void solution(TreeNode root) {
        if (root == null) {
            return;
        }
        solution(root.left);
        solution(root.right);
        System.out.println(root.val);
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
