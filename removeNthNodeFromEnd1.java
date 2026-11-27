public class removeNthNodeFromEnd1 {
    public static void main(String[] args) {
        printList(solution(arrayToList(new int[] {
            1,2,3,4,5
        }), 5));
    }

    static Node solution(Node list, int idx) {
        int length = 0;
        Node currNode = list;
        while (currNode != null) {
            length++;
            currNode = currNode.next;
        }
        
        int revisedIdx = length - idx;
        Node ptr = list;
        if (revisedIdx == 0) {
            return list.next;
        } else {
            
            while (ptr != null && revisedIdx - 1 > 0) {
                
                revisedIdx--;
                ptr = ptr.next;
            }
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
