public class removeNthNodeFromEnd2 {
    public static void main(String[] args) {
        printList(solution(arrayToList(new int[] {
            1,2,3,4,5
        }), 6));
    }

    static Node solution(Node list, int n) {
        Node fast = list;
        Node slow = list;
        
        while (fast.next != null) {
            if(n>0){
                n--;
            }else{
                slow = slow.next; 
            }
            fast = fast.next;
        }
        if (n > 0) {
            return list.next;
        }
        Node temp = slow.next;
        slow.next = slow.next.next;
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
