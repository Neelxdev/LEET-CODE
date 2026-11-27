public class mergeKLinkedList {
    public static void main(String[] args) {
        printList(solution(new Node[] {
                arrayToList(new int[] {
                1,4,5   
                }), arrayToList(new int[] {
                1,3,4
                }), arrayToList(new int[] {
                2,6
            })
        }));
    }

    static Node solution(Node[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        } else if (arr.length == 1) {
            return arr[0];
        } else {
            Node ans = mergeTwoList(arr[0], arr[1]);
            for (int i = 2; i < arr.length; i++) {
                ans = mergeTwoList(ans, arr[i]);
            }
            return ans;
        }
        
    }
    
    static Node mergeTwoList(Node list1, Node list2) {
        Node ptr1 = list1;
        Node ptr2 = list2;
        Node dummyHead = new Node(-1);
        Node currNode = dummyHead;
        while (ptr1 != null && ptr2 != null) {
            if (ptr1.val < ptr2.val) {
                currNode.next = ptr1;
                ptr1 = ptr1.next;
            } else {
                currNode.next = ptr2;
                ptr2 = ptr2.next;
            }
            currNode = currNode.next;
        }
        while (ptr1 != null) {
            currNode.next = ptr1;
            ptr1 = ptr1.next;
            currNode = currNode.next;
        }
        while (ptr2 != null) {
            currNode.next = ptr2;
            ptr2 = ptr2.next;
            currNode = currNode.next;
        }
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
 