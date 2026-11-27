public class doublingNumberInList {
    public static void main(String[] args) {
        printList(reverse(solution(reverse(arrayToList(new int[] {
            1,8,9
        })))));
    }

    static Node solution(Node list) {
        Node dummyNode = new Node(0);
        Node currNode = dummyNode;
        int carry = 0;
        Node ptr = list;
        while (ptr != null) {
            int mul = ptr.val * 2 + carry;
            int digit = mul % 10;
            carry = mul / 10;
            currNode.next = new Node(digit);
            currNode = currNode.next;
            ptr = ptr.next;
        }
        if (carry != 0) {
            currNode.next = new Node(carry);
        }
        return dummyNode.next;
    }

    static Node reverse(Node head) {
        Node prev = null;
        Node currNode = head;
        while (currNode != null) {
            Node next = currNode.next;
            currNode.next = prev;
            prev = currNode;
            currNode = next;
        }
        return prev;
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
