import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class SolutionTest {
    private val solution = Solution()

    @Test
    fun oddEvenList() {
        val linkedList = ListNode(
            1,
            ListNode(
                2,
                ListNode(
                    3,
                    ListNode(
                        4,
                        ListNode(5)
                    )
                )
            )
        )

        val result = solution.oddEvenList(linkedList)

        assertEquals(
            ListNode(
                1,
                ListNode(
                    3,
                    ListNode(
                        5,
                        ListNode(
                            2,
                            ListNode(4)
                        )
                    )
                )
            ), result
        )
    }
}
