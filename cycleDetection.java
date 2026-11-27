import java.util.Scanner;

public class cycleDetection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Want to create circular linkedlist? -> ");
        String x = sc.next();
        int[] nums = { 1, 2, 3, 4, 5 };
        Node list = arrayToList(nums);
        switch (x.toLowerCase()) {
            case "yes":
                list = createCircularLinkedList(nums, 3);
                break;
            case "no":
                break;
            default:
                System.out.println("Wrong input");
                break;
        }
        System.out.println(solution(list));
        sc.close();
        
    }

    static boolean solution(Node list) {
        if (list == null || list.next == null) {
            return false;
        }
        Node fast = list;
        Node slow = list;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (fast == slow) {
                return true;
            }
        }
        return false;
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
}
