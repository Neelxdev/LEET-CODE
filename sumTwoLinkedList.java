public class sumTwoLinkedList {
    public static void main(String[] args) {
        printList(solution(arrayToList(new int[] {
            4,3,1  
        }), arrayToList(new int[] {
            5,7,9,2
        })));
    }

    static Node solution(Node list1, Node list2) {
        Node ptr1 = list1, ptr2 = list2;
        int carry = 0;
        Node dummyHead = new Node(0);
        Node currNode = dummyHead;
        while (ptr1 != null || ptr2 != null) {
            if (ptr1 == null && ptr2 != null) {
                ptr1 = new Node(0);
            }
            if (ptr2 == null && ptr1 != null) {
                ptr2 = new Node(0);
            }
            
                int sum = ptr1.val + ptr2.val + carry;
                int digit = sum % 10;
                
                carry = sum / 10;
                currNode.next = new Node(digit);
                currNode = currNode.next;
                ptr1 = ptr1.next;
                ptr2 = ptr2.next;
        }
        if (carry != 0) {
            currNode.next = new Node(carry);
        }
        return dummyHead.next;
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
