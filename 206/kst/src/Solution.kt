class Solution {
    //[1, 2, 3, 4, 5] => [5, 4, 3, 2, 1]
    fun reverseList(head: ListNode?): ListNode? {
        if (head == null) {
            return null
        }

        var before: ListNode? = null
        var current = head

        while (current != null) {
            val next = current.next


            current.next = before
            before = current
            current = next
        }

        return before
    }
}

data class ListNode(
    val value: Int,
    var next: ListNode? = null
)
