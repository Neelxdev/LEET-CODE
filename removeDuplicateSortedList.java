public class removeDuplicateSortedList {
    public static void main(String[] args) {
        printList(solution(arrayToList(new int[] {
            1,1,2,2,3,3
        })));
    }

    static Node solution(Node list) {
        if (list == null || list.next == null) {
            return list;
        }
        Node currNode = list;
        Node ptr = currNode.next;

        while (ptr != null) {
            if (ptr.val != currNode.val) {
                currNode.next = ptr;
                currNode = currNode.next;
            }
            ptr = ptr.next;
        }
        currNode.next = null;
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
