import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class SolutionTest {
    private val solution = Solution()

    @Test
    fun maxDepth_1() {
        val result = solution.maxDepth(
            TreeNode(
                3,
                TreeNode(9),
                TreeNode(
                    20, TreeNode(15), TreeNode(7)
                )
            )
        )

        assertEquals(3, result)
    }

    @Test
    fun maxDepth_2() {
        val result = solution.maxDepth(
            TreeNode(
                3,
                null,
                TreeNode(
                    2
                )
            )
        )

        assertEquals(2, result)
    }
}
