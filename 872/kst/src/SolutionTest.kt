import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class SolutionTest {
    private val solution = Solution()

    @Test
    fun leafSimilar_1() {
        val result = solution.leafSimilar(
            TreeNode(1, TreeNode(2), TreeNode(3)), TreeNode(1, TreeNode(3), TreeNode(2))
        )

        assertFalse(result)
    }

    @Test
    fun leafSimilar_2() {
        val result = solution.leafSimilar(
            TreeNode(1, TreeNode(2), TreeNode(3)), TreeNode(1, TreeNode(2), TreeNode(3))
        )

        assertTrue(result)
    }
}
