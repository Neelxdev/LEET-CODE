import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class validateBST1 {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
                20, 10, 30, 5, 15, 25, 35
        })));
    }

    static boolean solution(TreeNode root) {
        List<Integer> nodes = new ArrayList<>();
        if (root == null) {
            return true;
        }
        helper(root, nodes);
        for (int i = 0; i < nodes.size() - 1; i++) {
            if (nodes.get(i) > nodes.get(i + 1)) {
                return false;
            }
        }
        return true;
    }

    static void helper(TreeNode root, List<Integer> nodes) {
        if (root == null) {
            return;
        }
        helper(root.left, nodes);
        nodes.add(root.val);
        helper(root.right, nodes);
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
