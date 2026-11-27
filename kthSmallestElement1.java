import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;


public class kthSmallestElement1 {
    public static void main(String[] args) {
        System.out.println(solution(creaTreeNode(new Integer[] {
            3,1,4,null,2, null, 0
        }), 2));
    }

    static int solution(TreeNode root, int k) {
        List<Integer> ele = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode currNode = q.poll();
            ele.add(currNode.val);
            if (currNode.left != null) {
                q.offer(currNode.left);
            }
            if (currNode.right != null) {
                q.offer(currNode.right);
            }

        }
        Collections.sort(ele);
        return ele.indexOf(k - 1);
    }

    static TreeNode creaTreeNode(Integer[] nums) {
        if (nums.length == 0) {
            return null;
        }
        Queue<TreeNode> q = new LinkedList<>();
        TreeNode root = new TreeNode(nums[0]);
        q.offer(root);
        int i = 1;
        while (i < nums.length && !q.isEmpty()) {
            TreeNode currNode = q.poll();
            if (i < nums.length && nums[i] != null) {
                currNode.left = new TreeNode(nums[i]);
                q.offer(currNode.left);
            }
            i++;
            if (i < nums.length && nums[i] != null) {
                currNode.right = new TreeNode(nums[i]);
                q.offer(currNode.right);
            }
            i++;
        }
        return root;
    }
}
