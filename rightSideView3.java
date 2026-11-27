import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
 
public class rightSideView3 {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
            null
        })));
    }

    static List<Integer> solution(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        helper(root, ans, 0);
        return ans;
    }
    
    static void helper(TreeNode root, List<Integer> ans, int level) {
        if (root == null) {
            return;
        }
        // Modified Preorder Traversal: Node-->Right-->left
        if (ans.size() == level) {
            ans.add(root.val);
        }
        helper(root.right, ans, level + 1);
        helper(root.left, ans, level + 1);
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
