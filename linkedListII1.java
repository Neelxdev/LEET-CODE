public class linkedListII1 {
    public static void main(String[] args) {
        System.out.println("Tail connects to node index --> "+solution(createCircularLinkedList(new int[] {
            3,2,0,-4
        }, 1)));
    }

    static int solution(Node list) {
        Node fast = list;
        Node slow = list;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                break;
            }
            
        }
        Node target = fast.next;
        int idx = 0;
        Node currNode = list;
        while (target != currNode) {
            idx++;
            currNode = currNode.next;
        }
        return idx;
    }
    
    static Node createCircularLinkedList(int[] nums, int n) {
        Node dummyHead = new Node(0);
        Node currNode = dummyHead;
        for (int num : nums) {
            currNode.next = new Node(num);
            currNode = currNode.next;
        }
        Node ptr = dummyHead;
        while (n > 0) {
            ptr = ptr.next;
            n--;
        }
        currNode.next = ptr;
        return dummyHead.next;
    }
}
