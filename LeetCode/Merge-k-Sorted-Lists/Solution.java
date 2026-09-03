1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode mergeKLists(ListNode[] l) {
13        if(l==null|| l.length==0) return null;
14        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b)->a.val-b.val);
15        for(ListNode n:l){
16            if(n!=null) pq.offer(n);
17        }
18        ListNode res=new ListNode(0);
19        ListNode curr=res;
20        while(!(pq.isEmpty())){
21            ListNode rem=pq.poll();
22            curr.next=rem;
23            curr=curr.next;
24            if(rem.next!=null) pq.offer(rem.next);
25
26        }
27        return res.next;
28
29
30
31        
32    }
33}