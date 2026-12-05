class Solution {
    fun leafSimilar(root: TreeNode?, otherRoot: TreeNode?): Boolean {
        if (root == null) {
            return false
        }

        if (otherRoot == null) {
            return false
        }

        val leaves = getLeaves(root)
        val otherLeaves = getLeaves(otherRoot)

        return leaves == otherLeaves
    }

    fun getLeaves(node: TreeNode, leaves: MutableList<Int> = mutableListOf()): List<Int> {
        if (node.left == null && node.right == null) {
            leaves.addLast(node.`val`)
        }

        node.left?.run {
            getLeaves(this, leaves)
        }

        node.right?.run {
            getLeaves(this, leaves)
        }

        return leaves
    }
}


class TreeNode(
    val `val`: Int,
    var left: TreeNode? = null,
    var right: TreeNode? = null
)
