public class mergeNodesBetweenZeros {
    public static void main(String[] args) {
        printList(solution(arrayToList(new int[] {
            0,1,8,0,3,4,5,0
        })));
    }

    static Node solution(Node list) {
        Node dummyHead = new Node(-1);
        Node ptr = dummyHead;
        Node currNode = list;
        int sum = 0;
        while (currNode != null) {
            if (currNode.val != 0) {
                sum += currNode.val;
            } else if(sum != 0){
                ptr.next = new Node(sum);
                ptr = ptr.next;
                sum = 0;
            }
            currNode = currNode.next;
        }
        return dummyHead.next;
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
