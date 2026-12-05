import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class SolutionTest {

    private val solution = Solution()

    @Test
    fun reverseList() {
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
        val result = solution.reverseList(linkedList)

        assertEquals(
            ListNode(
                5,
                ListNode(
                    4,
                    ListNode(
                        3,
                        ListNode(
                            2,
                            ListNode(1)
                        )
                    )
                )
            ), result
        )
    }

}
