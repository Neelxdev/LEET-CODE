public class mergingSortedList {
    public static void main(String[] args) {
        Node list1 = arrayToList(new int[]{
            9
        });
        Node list2 = arrayToList(new int[]{
            1,3,4
        });
        
        printList(solution(list1, list2));
    }
    
    static Node solution(Node list1, Node list2) {
        Node mergerDummyHead = new Node(0);
        Node currNode = mergerDummyHead;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                currNode.next = list1;
                list1 = list1.next;
            } else {
                currNode.next = list2;
                list2 = list2.next;
            }
            currNode = currNode.next;
        }
        while (list1 != null) {
            currNode.next = list1;
            list1 = list1.next;
            currNode = currNode.next;
        }
        while (list2 != null) {
            currNode.next = list2;
            list2 = list2.next;
            currNode = currNode.next;
        }
        return mergerDummyHead.next;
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
