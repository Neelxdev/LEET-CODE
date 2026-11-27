import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class nextGreaterNode2 {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(solution(arrayToList(new int[] {
            2,7,4,3,5
        }))));
       
    }

    static int[] solution(Node list) {
        ArrayList<Integer> helper = new ArrayList<>();
        while (list != null) {
            helper.add(list.val);
            list = list.next;
        }
        int[] ans = new int[helper.size()];
        Stack<Integer> idx = new Stack<>();

        for (int index = 0; index < ans.length; index++) {
            while (!idx.isEmpty() && helper.get(index) > helper.get(idx.peek())) {
                ans[idx.pop()] = helper.get(index);
            }
            idx.push(index);
        }
        return ans;

    }
    
    static Node arrayToList(int[] nums) {
        Node dummyhead = new Node(0);
        Node currNode = dummyhead;
        for (int num : nums) {
            Node newNode = new Node(num);
            currNode.next = newNode;
            currNode = currNode.next;
        }
        return dummyhead.next;
    }
}
