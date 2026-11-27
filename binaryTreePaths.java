import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class binaryTreePaths {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
            1,2,2,null,5
        })));
    }

    static List<String> solution(TreeNode root) {
        List<String> ans = new ArrayList<>();
        helper(root, "", ans);
        return ans;
    }

    static void helper(TreeNode root, String path, List<String> ans) {
        if (root == null) {
            return;
        } else {
            path += root.val;
        }
        if (root.left == null && root.right == null) {
            ans.add(path);
            return;
        }
        helper(root.left, path + "->", ans);
        helper(root.right, path + "->", ans);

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

