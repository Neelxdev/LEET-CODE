public class deleteMiddleNode1 {
    public static void main(String[] args) {
        printList(solution(arrayToList(new int[]{
            1
        })));
    }

    static Node solution(Node list) {
        if (list == null || list.next == null) {
            return null;
        }
        Node ptr = list;
        int length = 0;
        while (ptr != null) {
            length++;
            ptr = ptr.next;
        }
        
        int midIdx = length / 2;
        ptr = list;
        while (midIdx - 1 > 0) {
            ptr = ptr.next;
            midIdx--;
        }
        Node temp = ptr.next;
        ptr.next = ptr.next.next;
        temp.next = null;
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
