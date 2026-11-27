import java.util.ArrayDeque;
import java.util.Queue;

public class lowestCommonAncestor2 {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
                6, 2, 8, 0, 4, 7, 9, null, null, 3, 5
        }), new TreeNode(3), new TreeNode(5)).val);
    }
    //ONLY APPLICABLE FOR BST
    static TreeNode solution(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return null;
        }
        TreeNode currNode = root;
        while (currNode != null) {
            if (currNode.val > p.val && currNode.val > q.val) {
                currNode = currNode.left;
            } else if (currNode.val < p.val && currNode.val < q.val) {
                currNode = currNode.right;
            } else {
                break;
            }
        }
        return currNode;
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
