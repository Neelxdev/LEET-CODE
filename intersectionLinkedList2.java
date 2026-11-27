
import java.util.Scanner;

public class intersectionLinkedList2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Wana joint node? --> ");
        String response = sc.next();

        Node list1 = arrayToList(new int[] { 1, 2, 3 });
        Node list2 = arrayToList(new int[] { 8, 9 });

        switch (response.toLowerCase()) {
            case "yes":
                Node commNodes = arrayToList(new int[] { 4, 5, 6 });

                Node temp1 = list1;
                while (temp1 != null && temp1.next != null) {
                    temp1 = temp1.next;
                }
                if (temp1 != null) {
                    temp1.next = commNodes;
                }

                Node temp2 = list2;
                while (temp2 != null && temp2.next != null) {
                    temp2 = temp2.next;
                }
                if (temp2 != null) {
                    temp2.next = commNodes;
                }
                break;

            case "no":
                break;

            default:
                System.out.println("Invalid response. Proceeding without joining lists.");
                break;
        }

        printNode(solution(list1, list2));
        sc.close();
    }

    
    static Node solution(Node list1, Node list2) {
        Node ptr1 = list1, ptr2 = list2;
        int length1 = 0;
        int length2 = 0;

        while (ptr1 != null || ptr2 != null) {
            if (ptr1 != null) {
                length1++;
                ptr1 = ptr1.next;
            }
            if (ptr2 != null) {
                length2++;
                ptr2 = ptr2.next;
            }
        }

        Node head1 = list1;
        Node head2 = list2;

        while (length1 != length2) {
            if (length1 > length2) {
                head1 = head1.next;
                length1--;
            } else {
                head2 = head2.next;
                length2--;
            }
        }

        while (head1 != null && head2 != null) {
            if (head1 == head2) {
                return head1;
            }
            head1 = head1.next;
            head2 = head2.next;
        }

        return null;
    }

    static Node arrayToList(int[] nums) {
        Node dummyHead = new Node(0);
        Node currNode = dummyHead;
        for (int num : nums) {
            currNode.next = new Node(num);
            currNode = currNode.next;
        }
        return dummyHead.next;
    }

    static void printNode(Node head) {
        if (head == null) {
            System.out.println("No intersection found");
            return;
        }
        System.out.println("Intersection at node with value: " + head.val);
    }
}

