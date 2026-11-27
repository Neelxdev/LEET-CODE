public class removeNode {
    public static void main(String[] args) {
        printList(solution(arrayToList(new int[] {
            6,6,6,5,5,6,6,2,6
        }), 6));
    }

    static Node solution(Node list, int val) {

        while (list != null && list.val == val) {
            list = list.next; 
        }
        Node currNode = list;
        while (currNode.next != null) {
            if (currNode.next.val == val) {
                Node temp = currNode.next;
                currNode.next = temp.next;
                temp.next = null;
            } else {

                currNode = currNode.next;
            }
        }
        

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
