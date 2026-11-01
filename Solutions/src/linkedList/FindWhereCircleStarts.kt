package linkedList

import util.ListNode

class FindWhereCircleStarts {
    /**
     * This function uses Floyd's circle detection algorithm
     * we use a slow and fast pointer, where slow walks 1 node at a time and fast walks at the speed of 2,
     * if a circle exists in the linked list, slow and fast will eventually meet at the same node.
     *
     * To find the spot where circle starts, we need to reset slow pointer, and this time both slow and fast
     * walk at the speed of 1, the node where slow and fast meets is our answer.
     */
    fun detectCycle(head: ListNode?): ListNode? {
        if (head == null) return head
        var slow = head
        var fast = head

        do {
            slow = slow?.next
            fast = fast?.next?.next
        } while (slow != null && fast != null && slow != fast)

        if (fast == null || slow == null) return fast

        slow = head

        // remember to use while {} instead of do {..} while()
        while (slow != fast) {
            slow = slow?.next
            fast = fast?.next
        }

        return slow
    }
}