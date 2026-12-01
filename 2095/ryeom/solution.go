package solution

type ListNode struct {
	Val  int
	Next *ListNode
}

func deleteMiddle(head *ListNode) *ListNode {
	cur := head
	count := 0

	for cur != nil {
		count++
		cur = cur.Next
	}

	if count <= 1 {
		return nil
	}

	cur = head
	mid := count / 2
	nowIndex := 0
	for cur != nil {
		if nowIndex == mid-1 {
			cur.Next = cur.Next.Next
			break
		}
		cur = cur.Next
		nowIndex++
	}

	return head
}
