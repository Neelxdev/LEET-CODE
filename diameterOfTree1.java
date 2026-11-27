import java.util.ArrayDeque;
import java.util.Queue;

public class diameterOfTree1 {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
            8, 4, null, 6, 7, 7, null,null, 8, null, null, 10   
        })));
    }

    static int solution(TreeNode root) {
        if (root == null) {
            return -1;
        }
        int left = height(root.left);
        int right = height(root.right);
        int rootDiameter = left + right;
        int leftDiameter = solution(root.left);
        int rightDiameter = solution(root.right);
        return Math.max(Math.max(leftDiameter, rightDiameter), rootDiameter);
    }

    static int height(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = height(root.left);
        int right = height(root.right);
        return 1 + Math.max(left, right);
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
