import java.util.LinkedList;
import java.util.Queue;

public class balancedBinaryTree {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
                3, 9, 20, 6, null, null, 15, 7, null, null, 9
        })));
    }

    static boolean solution(TreeNode root) {
        if (root == null) {
            return true;
        }
        
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);
        if (Math.abs(leftHeight - rightHeight) > 1) {
            return false;
        }
        boolean leftTreeAns = solution(root.left);
        boolean rightTreeAns = solution(root.right);
        return leftTreeAns && rightTreeAns;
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
        if (arr.length == 0) {
            return null;
        }
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode root = new TreeNode(arr[0]);
        q.offer(root);
        int i = 1;
        while (!q.isEmpty() && i < arr.length) {
            TreeNode currNode = q.poll();
            if (i < arr.length && arr[i] != null) {
                currNode.left = new TreeNode(arr[i]);
                q.offer(currNode.left);
            }
            i++;
            if (i < arr.length && arr[i] != null) {
                currNode.right = new TreeNode(arr[i]);
                q.offer(currNode.right);
            }
            i++;
        }
        return root;
    }
}
