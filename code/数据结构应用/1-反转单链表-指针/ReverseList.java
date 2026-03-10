//https://leetcode.cn/problems/reverse-linked-list/description/

// 题目：反转单链表
// 思路：迭代 + 双指针（实际上是三个指针）
// 核心思想：
// 每次把当前节点的 next 指向前一个节点

class ReverseList {
    public ListNode reverseList(ListNode head) {

        // 如果链表为空，直接返回
        if (head == null)
            return null;

        // p：指向已经反转好的链表的头
        ListNode p = null;

        // q：指向当前正在处理的节点
        ListNode q = head;

        // 当还有节点未处理时
        while (q != null) {

            // 1. 暂存当前节点的下一个节点
            // 防止断链
            ListNode tmp = q.next;

            // 2. 将当前节点的 next 指向前一个节点
            // 完成一次“反转”
            q.next = p;

            // 3. p 向前移动
            p = q;

            // 4. q 向前移动
            q = tmp;
        }

        // 循环结束后：
        // p 指向新的头节点
        return p;
    }
}


//===========================

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
