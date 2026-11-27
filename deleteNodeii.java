public class deleteNodeii {
    public static void main(String[] args) {
        printList(solution(arrayToList(new int[] {
            1,2,3,4,5   
        }), 1));
    }


    static Node solution(Node list, int idx) {
        Node prevNode = accessedNode(list, idx);
        prevNode.val = prevNode.next.val;
        prevNode.next = prevNode.next.next;
        return list;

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

    static void printList(Node head) {
        if (head == null) {
            throw new IllegalArgumentException("List Not Found");
        }
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) {
                System.out.print(" -> ");
            }
            head = head.next;
        }
    }

    static Node accessedNode(Node list, int idx) {
        Node ptr = list;
        while (idx - 1 > 0) {
            ptr = ptr.next;
            idx--;
        }
        return ptr;
    }
}
