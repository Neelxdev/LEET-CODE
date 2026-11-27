import java.util.Arrays;

public class nextGreaterNode1 {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(solution(arrayToList(new int[] {
            2,1,5,5,0,6
        }))));
        
    }

    static int[] solution(Node list) {
        int length = 0;
        Node currNode = list;
        while (currNode != null) {
            currNode = currNode.next;
            length++;
        }
        currNode = list;
        int[] ans = new int[length];
        Node ptr = list;
        for (int i = 0; i < length; i++) {

            while (ptr != null) {
                if (currNode.val < ptr.val) {
                    ans[i] = ptr.val;
                    break;
                }
                ptr = ptr.next;
            }
            currNode = currNode.next;
            ptr = currNode;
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
