import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
public class levelOrderTraversal2 {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
                3, 9, 20, null, null, 15, 7
        })));
    }

    static List<List<Integer>> solution(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> main = new LinkedList<>();

        if (root == null) {
            return ans;
        }
        main.add(root);
        while (!main.isEmpty()) {
            int size = main.size();
            List<Integer> currAns = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode currNode = main.poll();
                currAns.add(currNode.val);
                if (currNode.left != null) {
                    main.add(currNode.left);
                }
                if (currNode.right != null) {
                    main.add(currNode.right);
                }
            }
            ans.add(currAns);
        }
        return ans;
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
