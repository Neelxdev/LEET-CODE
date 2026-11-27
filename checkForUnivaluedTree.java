class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class checkForUnivaluedTree {
    public static void main(String[] args) {
        System.out.println(solution(createTree(new Integer[] {
            1,1,2,1,null,1
        }, 0)));
    }

    static boolean solution(TreeNode root) {
        return helper(root, root.val);
    }

    static boolean helper(TreeNode root, int val) {
        if (root == null) {
            return true;
        }
        if (root.val != val) {
            return false;
        }
        boolean left = helper(root.left, val);
        boolean right = helper(root.right, val);
        return left && right;
        
    }
    
    static TreeNode createTree(Integer[] arr, int i) {
        if (i >= arr.length || arr[i] == null) {
            return null;
        }
        TreeNode root = new TreeNode(arr[i]);
        root.left = createTree(arr, 2 * i + 1);
        root.right = createTree(arr, 2 * i + 2);
        return root;
    }

    static void printTree(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.print(root.val+ " ");
        printTree(root.left);
        printTree(root.right);
    }
}
