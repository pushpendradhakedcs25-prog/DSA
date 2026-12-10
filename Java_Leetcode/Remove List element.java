class Solution {
    public ListNode removeElements(ListNode head, int val) {
ListNode pk= new ListNode(0);
        pk.next=head;
        ListNode list = pk;
        while (list.next != null) {
            if (list.next.val == val) {
                list.next = list.next.next;
            } else {
                list = list.next;
            }
        }

        return pk.next;
    }
}
