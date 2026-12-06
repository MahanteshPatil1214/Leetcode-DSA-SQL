class Solution {
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;

        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = prev.next.next;

            // Swapping the pair
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Advance prev two nodes forward for the next pair
            prev = first;
        }

        return dummy.next;
    }
}

