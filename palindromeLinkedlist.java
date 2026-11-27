import java.util.Stack;

class Node {
    int val;
    Node next;

    Node(int data) {
        this.val = data;
    }

    Node(int data, Node next) {
        this.val = data;
        this.next = next;
    }
}

public class palindromeLinkedlist {
    public static void main(String[] args) {
        System.out.println(solution(arrayToList(new int[] {
                1, 2, 2, 3
        })));
    }

    static boolean solution(Node head) {
        Stack<Integer> st = new Stack<>();
        Node currNode = head;
        while (currNode != null) {
            st.push(currNode.val);
            currNode = currNode.next;
        }
        while (head != null) {
            if (head.val != st.peek()) {
                return false;
            }
            st.pop();
            head = head.next;
        }

        return true;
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
