import kotlin.math.max

class Solution {
    //중간지점까지 리스트 역전
    //left right to next while next != null
    //return max
    fun pairSum(head: ListNode?): Int {
        if (head == null) {
            return 0
        }

        var (left: ListNode?, right: ListNode?) = divide(head)
        var result = Int.MIN_VALUE

        while (left != null && right != null) {
            result = max(left.`val` + right.`val`, result)
            left = left.next
            right = right.next
        }

        return result
    }

    fun divide(linkedList: ListNode): Pair<ListNode, ListNode> {
        var slow: ListNode? = linkedList
        var fast: ListNode? = linkedList
        var before: ListNode? = null

        while (fast?.next != null) {
            fast = fast.next?.next

            val next = slow?.next
            slow?.next = before
            before = slow
            slow = next
        }

        return Pair(before!!, slow!!)
    }
}

data class ListNode(
    val `val`: Int,
    var next: ListNode? = null
)
