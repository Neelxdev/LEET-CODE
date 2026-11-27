public class deleteMiddleNode2 {
    public static void main(String[] args) {
        printList(solution(arrayToList(new int[] {
                1,2,3,4,5
        })));
    }

    static Node solution(Node list) {
        if (list == null || list.next == null) {
            return null;
        }
        Node prev = null;
        Node fast = list, slow = list;
        while (fast != null && fast.next != null ) {
            prev = slow;
            fast = fast.next.next;
            slow = slow.next;
        }
        
        prev.next = slow.next;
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
}
