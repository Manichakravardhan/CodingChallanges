package org.example.Day1;


class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

public class MaxsumPairs {
    public static int maxSum(ListNode head) {
        // Step 1: Store values in a list
        java.util.List<Integer> values = new java.util.ArrayList<>();
        ListNode current = head;
        while (current != null) {
            values.add(current.val);
            current = current.next;
        }

        // Step 2: Two-pointer approach
        int maxSum = Integer.MIN_VALUE;
        int i = 0, j = values.size() - 1;

        while (i < j) {
            int sum = values.get(i) + values.get(j);
            maxSum = Math.max(maxSum, sum);
            i++;
            j--;
        }

        return maxSum;
    }

    // Example usage
    public static void main(String[] args) {
        ListNode head = new ListNode(5);
        head.next = new ListNode(4);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(1);

        System.out.println(maxSum(head)); // Output: 6 (5+1 or 4+2)
    }
}
