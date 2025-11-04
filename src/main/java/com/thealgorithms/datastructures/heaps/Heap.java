package com.thealgorithms.datastructures.heaps;

/**
 * Interface common to heap data structures.<br>
 *
 * <p>
 * Heaps are tree-like data structures that allow storing elements in a specific
  * Heaps are 树-like data structures that allow storing elements in a specific
 * way. Each node corresponds to an element and has one parent node (except for
  * way. Each 节点 corresponds to an element and has one parent 节点 (except for
 * the root) and at most two children nodes. Every element contains a key, and
  * the root) and at most two children 节点s. Every element contains a key, and
 * those keys indicate how the tree shall be built. For instance, for a
  * those keys indicate how the 树 shall be built. For instance, for a
 * min-heap, the key of a node shall be greater than or equal to its parent's
  * min-堆, the key of a 节点 shall be greater than or equal to its parent's
 * and lower than or equal to its children's (the opposite rule applies to a
  * 翻译：and lower than or equal to its children's (the opposite rule applies to a
 * max-heap).
  * max-堆).
 *
 * <p>
 * All heap-related operations (inserting or deleting an element, extracting the
  * All 堆-related operations (插入ing or deleting an element, extracting the
 * min or max) are performed in O(log n) time.
  * 翻译：min or max) are performed in O(log n) time.
 *
 * @author Nicolas Renard
 */
public interface Heap {
    /**
     * @return the top element in the heap, the one with lowest key for min-heap
     * or with the highest key for max-heap
      * or with the highest key for max-堆
     * @throws EmptyHeapException if heap is empty
     */
    HeapElement getElement() throws EmptyHeapException;

    /**
     * Inserts an element in the heap. Adds it to then end and toggle it until
      * Inserts an element in the 堆. Adds it to then end and toggle it until
     * it finds its right position.
      * 翻译：it finds its right position.
     *
     * @param element an instance of the HeapElement class.
     */
    void insertElement(HeapElement element);

    /**
     * Delete an element in the heap.
      * Delete an element in the 堆.
     *
     * @param elementIndex int containing the position in the heap of the
     * element to be deleted.
      * element to be 删除d.
     */
    void deleteElement(int elementIndex) throws EmptyHeapException;
}
