import kotlin.math.max

class Solution {
    //        3
    //    9       20              => 3
    //          15   7
    //
    fun maxDepth(root: TreeNode?, depth: Int = 0): Int {
        if (root == null) {
            return depth
        }

        return max(maxDepth(root.left,  depth + 1), maxDepth(root.right, depth + 1))
    }
}

data class TreeNode(
    val `val`: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)
