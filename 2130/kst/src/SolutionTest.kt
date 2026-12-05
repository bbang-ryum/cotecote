import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class SolutionTest {
    private val solution = Solution()

    @Test
    fun pairSum() {
        val result = solution.pairSum(
            ListNode(
                5,
                ListNode(
                    4,
                    ListNode(
                        2,
                        ListNode(1)
                    )
                )
            )
        )

        assertEquals(6, result)
    }

    @Test
    fun divide() {
        val result = solution.divide(
            ListNode(
                5,
                ListNode(
                    4,
                    ListNode(
                        2,
                        ListNode(1)
                    )
                )
            )
        )

        assertEquals(
            Pair(
                ListNode(4, ListNode(5)),
                ListNode(2, ListNode(1))
            ), result
        )
    }
}
