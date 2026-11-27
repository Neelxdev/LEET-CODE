import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class searchInBinaryTree3 {
    public static void main(String[] args) {
        printTree(solution(createTree(new Integer[] {
                4, 2, 7, 1, 3
        }), 2));
    }

    static TreeNode solution(TreeNode root, int target) {
        if (root == null) {
            return null;
        }
        TreeNode temp = root;
        while (temp != null) {
            if (temp.val == target) {
                break;
            } else if (temp.val > target) {
                temp = temp.left;
            } else {
                temp = temp.right;
            }
        }
        return temp;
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
    static void printTree(TreeNode root) {
        if (root == null) {
            System.out.println("Tree Not Found");
            return;
        }
        List<Integer> nodes = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode currNode = q.poll();
                nodes.add(currNode.val);
                if (currNode.left != null) {
                    q.offer(currNode.left);
                }
                if (currNode.right != null) {
                    q.offer(currNode.right);
                }
            }

        }
        System.out.println(nodes);
    }
}
