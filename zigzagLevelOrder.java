import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;



public class zigzagLevelOrder {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
                3, 9, 20, 6, 8, 15, 7
        })));
    }

    static List<List<Integer>> solution(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        List<Integer> currAns = new ArrayList<>();
        Stack<TreeNode> main = new Stack<>();
        Stack<TreeNode> helper = new Stack<>();

        main.push(root);
        int level = 0;
        while (!main.isEmpty()) {
            TreeNode currNode = main.pop();
            currAns.add(currNode.val);
            if (level % 2 == 0) {
                
                if (currNode.left != null) {
                    helper.push(currNode.left);
                }
                if (currNode.right != null) {
                    helper.push(currNode.right);
                }
            } else {
                if (currNode.right != null) {
                    helper.push(currNode.right);
                }
                if (currNode.left != null) {
                    helper.push(currNode.left);
                }
                
            }
            if (main.isEmpty()) {
                ans.add(currAns);
                currAns = new ArrayList<>();
                main = helper;
                helper = new Stack<>();
                level++;
            }
        }
        return ans;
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
