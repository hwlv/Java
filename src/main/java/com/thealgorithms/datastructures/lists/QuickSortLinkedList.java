package com.thealgorithms.datastructures.lists;
/*
 *
 * @aurthor - Prabhat-Kumar-42
 * @github - https://github.com/Prabhat-Kumar-42
 *
 * Problem :
  * 翻译：Problem :
 *    QuickSort on Linked List
  * 翻译：QuickSort on Linked List
 *
 * Note: Taking head as pivot in current implementation.
  * 翻译：Note: Taking head as pivot in current implementation.
 *        N represents NULL node
  * N represents NULL 节点
 *    Example:
  * 翻译：Example:
 *
 *      -> Given Linked List :
  * 翻译：-> Given Linked List :
 *            5 -> 3 -> 8 -> 1 -> 10 -> 2 -> 7 -> 4 -> 9 -> 6
  * 翻译：5 -> 3 -> 8 -> 1 -> 10 -> 2 -> 7 -> 4 -> 9 -> 6
 *
 *      -> How Sorting will work according to the QuickSort Algo written below
  * 翻译：-> How Sorting will work according to the QuickSort Algo written below
 *
 *      current pivot : 5
  * 翻译：current pivot : 5
 *      List lessThanPivot : 3 -> 1 -> 2 -> 4
  * 翻译：List lessThanPivot : 3 -> 1 -> 2 -> 4
 *      List greaterThanPivot : 5 -> 8 -> 10 -> 7 -> 9 -> 6
  * 翻译：List greaterThanPivot : 5 -> 8 -> 10 -> 7 -> 9 -> 6
 *
 *      -> reccur for lessThanPivot and greaterThanPivot
  * 翻译：-> reccur for lessThanPivot and greaterThanPivot
 *
 *            lessThanPivot :
  * 翻译：lessThanPivot :
 *                current pivot : 3
  * 翻译：current pivot : 3
 *                lessThanPivot : 1 -> 2
  * 翻译：lessThanPivot : 1 -> 2
 *                greaterThanPivot : 4
  * 翻译：greaterThanPivot : 4
 *
 *             greaterThanPivot:
  * 翻译：greaterThanPivot:
 *                 current pivot : 5
  * 翻译：current pivot : 5
 *                 lessThanPivot : null
  * 翻译：lessThanPivot : null
 *                 greaterThanPivot : 8 -> 10 -> 7 -> 9 -> 6
  * 翻译：greaterThanPivot : 8 -> 10 -> 7 -> 9 -> 6
 *
 *        By following the above pattern, reccuring tree will form like below :
  * By following the above pattern, reccuring 树 will form like below :
 *
 *        List-> 5 -> 3 -> 8 -> 1 -> 10 -> 2 -> 7 -> 4 -> 9 -> 6
  * 翻译：List-> 5 -> 3 -> 8 -> 1 -> 10 -> 2 -> 7 -> 4 -> 9 -> 6
 *
 *        Pivot :                  5
  * 翻译：Pivot :                  5
 *                                /\
  * 翻译：/\
 *                               /  \
  * 翻译：/  \
 *                              /    \
  * 翻译：/    \
 *                             /      \
  * 翻译：/      \
 *                            /        \
  * 翻译：/        \
 *        List: (3 -> 1 -> 2 -> 4)   (5 -> 8 -> 10 -> 7 -> 9 -> 6)
  * 翻译：List: (3 -> 1 -> 2 -> 4)   (5 -> 8 -> 10 -> 7 -> 9 -> 6)
 *        Pivot :          3               5
  * 翻译：Pivot :          3               5
 *                        /\              /\
  * 翻译：/\              /\
 *                       /  \            /  \
  * 翻译：/  \            /  \
 *                      /    \          /    \
  * 翻译：/    \          /    \
 *                     /      \        /      \
  * 翻译：/      \        /      \
 *         List:   (1 -> 2)   (4)   (N)   (8 -> 10 -> 7 -> 9 -> 6)
  * 翻译：List:   (1 -> 2)   (4)   (N)   (8 -> 10 -> 7 -> 9 -> 6)
 *         Pivot:     1        4                8
  * 翻译：Pivot:     1        4                8
 *                   /\       /\               /\
  * 翻译：/\       /\               /\
 *                  /  \     /  \             /  \
  * 翻译：/  \     /  \             /  \
 *                 /    \   /    \           /    \
  * 翻译：/    \   /    \           /    \
 *         List:  (N)  (2) (N)   (N)   (6 -> 7)   (9 -> 10)
  * 翻译：List:  (N)  (2) (N)   (N)   (6 -> 7)   (9 -> 10)
 *         Pivot:       2                  6         9
  * 翻译：Pivot:       2                  6         9
 *                     /\                 /\        /\
  * 翻译：/\                 /\        /\
 *                    /  \               /  \      /  \
  * 翻译：/  \               /  \      /  \
 *                   /    \             /    \    /    \
  * 翻译：/    \             /    \    /    \
 *         List:   (N)   (N)          (N)   (7) (N)   (10)
  * 翻译：List:   (N)   (N)          (N)   (7) (N)   (10)
 *         Pivot:                            7          10
  * 翻译：Pivot:                            7          10
 *                                          /\          /\
  * 翻译：/\          /\
 *                                         /  \        /  \
  * 翻译：/  \        /  \
 *                                        /    \      /    \
  * 翻译：/    \      /    \
 *                                       (N)   (N)   (N)   (N)
  * 翻译：(N)   (N)   (N)   (N)
 *
 *
 *      -> After this the tree will reccur back (or backtrack)
  * -> After this the 树 will reccur back (or backtrack)
 *         and the returning list from left and right subtree will attach
  * and the 返回ing 列表 from left and right sub树 will attach
 *         themselves around pivot.
  * 翻译：themselves around pivot.
 *         i.e. ,
  * 翻译：i.e. ,
 *                  (listFromLeftSubTree) -> (Pivot) -> (listFromRightSubtree)
  * (列表FromLeftSubTree) -> (Pivot) -> (列表FromRightSub树)
 *
 *         This will continue until whole list is merged back
  * This will continue until whole 列表 is merged back
 *
 *          eg :
  * 翻译：eg :
 *             Megring the above Tree back we get :
  * 翻译：Megring the above Tree back we get :
 *
 *          List: (1 -> 2)        (4)           (6 -> 7)         (9 -> 10)
  * 翻译：List: (1 -> 2)        (4)           (6 -> 7)         (9 -> 10)
 *                  \             /                  \             /
  * 翻译：\             /                  \             /
 *                   \           /                    \           /
  * 翻译：\           /                    \           /
 *                    \         /                      \         /
  * 翻译：\         /                      \         /
 *                     \       /                        \       /
  * 翻译：\       /                        \       /
 *                      \     /                          \     /
  * 翻译：\     /                          \     /
 *                       \   /                            \   /
  * 翻译：\   /                            \   /
 *                        \ /                              \ /
  * 翻译：\ /                              \ /
 *          Pivot:         3                                8
  * 翻译：Pivot:         3                                8
 *          List:   (1 -> 2 -> 3 -> 4)            (6 -> 7 -> 8 -> 9 -> 10)
  * 翻译：List:   (1 -> 2 -> 3 -> 4)            (6 -> 7 -> 8 -> 9 -> 10)
 *                                  \              /
  * 翻译：\              /
 *                                   \            /
  * 翻译：\            /
 *                                    \          /
  * 翻译：\          /
 *                                     \        /
  * 翻译：\        /
 *                                      \      /
  * 翻译：\      /
 *                                       \    /
  * 翻译：\    /
 *                                        \  /
  * 翻译：\  /
 *                                         \/
  * 翻译：\/
 *          Pivot:                          5
  * 翻译：Pivot:                          5
 *          List:      (1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9 -> 10)
  * 翻译：List:      (1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9 -> 10)
 *
 *
 *      -> This will result in a sorted Linked List
  * 翻译：-> This will result in a sorted Linked List
 */

public class QuickSortLinkedList {

    private final SinglyLinkedList list; // The linked list to be sorted // The linked 列表 to be sorted
    private SinglyLinkedListNode head; // Head of the list // Head of the 列表

    /**
     * Constructor that initializes the QuickSortLinkedList with a given linked list.
      * Constructor that 初始化s the QuickSortLinkedList with a given linked 列表.
     *
     * @param list The singly linked list to be sorted
     */
    public QuickSortLinkedList(SinglyLinkedList list) {
        this.list = list;
        this.head = list.getHead();
    }

    /**
     * Sorts the linked list using the QuickSort algorithm.
      * Sorts the linked 列表 using the QuickSort 算法.
     * The sorted list replaces the original list within the SinglyLinkedList instance.
      * The sorted 列表 replaces the original 列表 within the SinglyLinkedList instance.
     */
    public void sortList() {
        head = sortList(head);
        list.setHead(head);
    }

    /**
     * Recursively sorts a linked list by partitioning it around a pivot element.
      * Recursively 排序 a linked 列表 by partitioning it around a pivot element.
     *
     * <p>Each recursive call selects a pivot, partitions the list into elements less
     * than the pivot and elements greater than or equal to the pivot, then combines
      * 翻译：than the pivot and elements greater than or equal to the pivot, then combines
     * the sorted sublists around the pivot.</p>
     *
     * @param head The head node of the list to sort
     * @return The head node of the sorted linked list
     */
    private SinglyLinkedListNode sortList(SinglyLinkedListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        SinglyLinkedListNode pivot = head;
        head = head.next;
        pivot.next = null;

        SinglyLinkedListNode lessHead = new SinglyLinkedListNode();
        SinglyLinkedListNode lessTail = lessHead;
        SinglyLinkedListNode greaterHead = new SinglyLinkedListNode();
        SinglyLinkedListNode greaterTail = greaterHead;

        while (head != null) {
            if (head.value < pivot.value) {
                lessTail.next = head;
                lessTail = lessTail.next;
            } else {
                greaterTail.next = head;
                greaterTail = greaterTail.next;
            }
            head = head.next;
        }

        lessTail.next = null;
        greaterTail.next = null;

        SinglyLinkedListNode sortedLess = sortList(lessHead.next);
        SinglyLinkedListNode sortedGreater = sortList(greaterHead.next);

        if (sortedLess == null) {
            pivot.next = sortedGreater;
            return pivot;
        } else {
            SinglyLinkedListNode current = sortedLess;
            while (current.next != null) {
                current = current.next;
            }
            current.next = pivot;
            pivot.next = sortedGreater;
            return sortedLess;
        }
    }
}
