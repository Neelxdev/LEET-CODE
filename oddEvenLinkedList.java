public class oddEvenLinkedList {
    public static void main(String[] args) {
        printList(solution(arrayToList(new int[] {
            1,2,3,4,5
        })));
    }

    static Node solution(Node list) {

        if (list == null || list.next == null) {
            return list;
        }

        Node odd = list;
        Node even = odd.next;

        Node evenHead = even;
        while (even != null && even.next != null) {
            odd.next = odd.next.next;
            odd = odd.next;

            even.next = even.next.next;
            even = even.next;
        }
        odd.next = evenHead;
        
        return list;
    }
    
    static Node arrayToList(int[] nums) {
        Node dummyHead = new Node(0);
        Node currNode = dummyHead;
        for (int num : nums) {
            Node newNode = new Node(num);
            currNode.next = newNode;
            currNode = currNode.next;
        }
        return dummyHead.next;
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
