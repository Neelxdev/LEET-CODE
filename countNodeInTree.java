public class countNodeInTree {
    public static void main(String[] args) {
        System.err.println(solution(createTree(new Integer[] {
            1,2,3,4,5,6,7
        }, 0)));
    }

    static int solution(TreeNode root) {
        return countNodes(root);
    }

    static int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = countNodes(root.left);
        int right = countNodes(root.right);

        return left + right + 1;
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
}
