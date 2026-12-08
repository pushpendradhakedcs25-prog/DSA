class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode ans=null;
        ListNode curr=head;
        
        while(curr!=null){
            ListNode p=curr.next;
            curr.next=ans;
            ans=curr;
            curr=p;
        }
        return ans;
    }
}
