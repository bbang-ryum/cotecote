class Solution {
    //[1, 2, 3, 4, 5] => [1, 3, 5, 2, 4]
    //odd = head
    //even = odd.next
    //evenHead = even
    //while (even.next != null) {
    // odd.next = even.next
    // odd = odd.next
    // even.next = odd.next
    // even = even.next
    // }
    //
    //odd.next = evenHead
    //return head
    fun oddEvenList(head: ListNode?): ListNode? {
        if (head == null) {
            return null
        }

        var odds = head
        var evens = odds.next
        val evenHead = evens

        while (evens?.next != null) {
            odds?.next = evens.next
            odds = odds?.next

            evens.next = odds?.next
            evens = evens.next
        }

        odds?.next = evenHead

        return head
    }
}

data class ListNode(
    val `val`: Int,
    var next: ListNode? = null
)
