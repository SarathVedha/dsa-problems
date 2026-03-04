package linkedlist;

import java.util.List;

public class LinkedListProblems {

    // LeetCode: 206. Reverse Linked List
    public static ListNode reverseList(ListNode head) {

        if (head == null) {

            return head;
        }

        ListNode current = head;
        ListNode prev = null;

        while (current != null) {

            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }

    // LeetCode: 2. Add Two Numbers
    @Deprecated
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        // reversing both lists
        ListNode l1Reversed = reverseList(l1);
        ListNode l2Reversed = reverseList(l2);

        int nums1 = 0;
        ListNode temp = l1Reversed;
        while (temp != null) {

            // adding one by one digit
            nums1 = (nums1 * 10) + temp.val;
            temp = temp.next;
        }
        System.out.println("nums1 = " + nums1);

        int nums2 = 0;
        temp = l2Reversed;
        while (temp != null) {

            // adding one by one digit
            nums2 = (nums2 * 10) + temp.val;
            temp = temp.next;
        }
        System.out.println("nums2 = " + nums2);

        // adding two reversed digits
        int sum = nums1 + nums2;
        System.out.println("sum = " + sum);

        // edge case
        if (sum == 0) return new ListNode(0);

        ListNode ans = new ListNode();
        temp = ans;
        while (sum != 0) {

            int lastDig = sum % 10;
            temp.next = new ListNode(lastDig);
            temp = temp.next;

            // removing last digit and setting
            sum = sum / 10;
        }

        return ans.next;
    }

    // LeetCode: 2. Add Two Numbers
    public static ListNode addTwoNumbersWorking(ListNode l1, ListNode l2) {

        ListNode ans = new ListNode();
        ListNode temp = ans;
        int total, carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            total = carry;

            if (l1 != null) {
                total += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                total += l2.val;
                l2 = l2.next;
            }

            // last digit eg: 10 means 0
            int num = total % 10;

            // carry digit eg: 10 means 1
            carry = total / 10;

            temp.next = new ListNode(num);
            temp = temp.next;
        }

        return ans.next;
    }

    public static void main(String[] args) {

        ListNode reverseList = reverseList(fillValues(List.of(1, 2, 3, 4, 5)));
        System.out.print("reverseList = ");
        print(reverseList);

        ListNode addTwoNumbers = addTwoNumbersWorking(fillValues(List.of(9, 9, 9, 9, 9, 9, 9)), fillValues(List.of(9, 9, 9, 9)));
        System.out.print("addTwoNumbers = ");
        print(addTwoNumbers);


    }

    public static class ListNode {

        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    private static ListNode fillValues(List<Integer> list) {

        ListNode head = new ListNode(0);
        ListNode temp = head;
        for (Integer i : list) {

            temp.next = new ListNode(i);
            temp = temp.next;

        }
        return head.next;
    }

    private static void print(ListNode head) {

        ListNode temp = head;
        System.out.print("[");
        while (temp != null) {

            if (temp.next != null) {

                System.out.print(temp.val + ", ");
            } else {

                System.out.print(temp.val);
            }

            temp = temp.next;
        }
        System.out.println("]");
    }
}
