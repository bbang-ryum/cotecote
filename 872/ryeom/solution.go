package solution

type TreeNode struct {
	Val   int
	Left  *TreeNode
	Right *TreeNode
}

func leafSimilar(root1 *TreeNode, root2 *TreeNode) bool {
	leaves1 := collectLeaves(root1, []int{})
	leaves2 := collectLeaves(root2, []int{})

	if len(leaves1) != len(leaves2) {
		return false
	}

	for i, value := range leaves1 {
		if value != leaves2[i] {
			return false
		}
	}

	return true
}

func collectLeaves(node *TreeNode, leaves []int) []int {
	if node == nil {
		return leaves
	}

	if node.Left == nil && node.Right == nil {
		return append(leaves, node.Val)
	}

	leaves = collectLeaves(node.Left, leaves)
	return collectLeaves(node.Right, leaves)
}
