1import java.util.PriorityQueue;
2class Solution {
3    public ListNode mergeKLists(ListNode[] lists) {
4        if (lists == null || lists.length == 0) return null;
5        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
6        for (ListNode node : lists) {
7            if (node != null) {
8                pq.add(node);
9            }
10        }
11        ListNode dummy = new ListNode(0);
12        ListNode curr = dummy;
13        while (!pq.isEmpty()) {
14            ListNode node = pq.poll();
15            curr.next = node;
16            curr = curr.next;
17            if (node.next != null) {
18                pq.add(node.next);
19            }
20        }
21        return dummy.next;
22    }
23}