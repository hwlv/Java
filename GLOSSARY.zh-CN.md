# 术语表（简体中文）

> 术语对应关系以 [DIRECTORY.md](DIRECTORY.md) 所列模块为基础，旨在保证翻译和注释的一致性。

| English Term | 中文术语 | 适用模块 / 说明 |
| --- | --- | --- |
| Algorithm | 算法 | 通用；参考 `com.thealgorithms` 顶层命名空间 |
| Data Structure | 数据结构 | [`datastructures`](src/main/java/com/thealgorithms/datastructures) |
| Array | 数组 | `datastructures/dynamicarray`、`datastructures/lists` |
| Linked List | 链表 | `datastructures/lists` |
| Stack | 栈 | [`stacks`](src/main/java/com/thealgorithms/stacks) |
| Queue | 队列 | `datastructures/queues` 与 `queues` 实现 |
| Priority Queue | 优先队列 | `datastructures/queues/`、`heaps/` |
| Heap | 堆 | `datastructures/heaps` |
| Binary Heap | 二叉堆 | `datastructures/heaps` |
| Binary Tree | 二叉树 | [`tree`](src/main/java/com/thealgorithms/tree) |
| AVL Tree | AVL 树 | `tree/AVLTree.java` |
| Red-Black Tree | 红黑树 | `tree` 下的相关实现 |
| Trie | 字典树 | `datastructures/trees/Trie.java` 与字符串算法模块 |
| Graph | 图 | [`graph`](src/main/java/com/thealgorithms/graph) |
| Vertex | 顶点 | 图算法上下文 |
| Edge | 边 | 图算法上下文 |
| Breadth-First Search (BFS) | 广度优先搜索 | `graph`、[`searches`](src/main/java/com/thealgorithms/searches) |
| Depth-First Search (DFS) | 深度优先搜索 | `graph`、`searches` |
| Shortest Path | 最短路径 | 图算法；如 Dijkstra、Bellman-Ford |
| Dynamic Programming | 动态规划 | [`dynamicprogramming`](src/main/java/com/thealgorithms/dynamicprogramming) |
| Greedy Algorithm | 贪心算法 | [`greedyalgorithms`](src/main/java/com/thealgorithms/greedyalgorithms) |
| Divide and Conquer | 分治 | [`divideandconquer`](src/main/java/com/thealgorithms/divideandconquer) |
| Backtracking | 回溯 | [`backtracking`](src/main/java/com/thealgorithms/backtracking) |
| Recursion | 递归 | [`recursion`](src/main/java/com/thealgorithms/recursion) |
| Sliding Window | 滑动窗口 | [`slidingwindow`](src/main/java/com/thealgorithms/slidingwindow) |
| Randomized Algorithm | 随机化算法 | [`randomized`](src/main/java/com/thealgorithms/randomized) |
| Sorting | 排序 | [`sorts`](src/main/java/com/thealgorithms/sorts) |
| Merge Sort | 归并排序 | `sorts/MergeSort.java` |
| Quick Sort | 快速排序 | `sorts/QuickSort.java` |
| Counting Sort | 计数排序 | `sorts/CountingSort.java` |
| Search | 搜索 | [`searches`](src/main/java/com/thealgorithms/searches) |
| Binary Search | 二分查找 | `searches/BinarySearch.java` |
| Hash Map | 哈希表 | `datastructures/hashmap` |
| Hash Function | 哈希函数 | 密码学与哈希结构相关模块 |
| Bit Manipulation | 位运算 | [`bitmanipulation`](src/main/java/com/thealgorithms/bitmanipulation) |
| Number Theory | 数论 | [`maths`](src/main/java/com/thealgorithms/maths) |
| Modular Exponentiation | 模重复平方 | 数论与密码学算法 |
| Prime | 质数 | `maths`、`primes` 相关实现 |
| Matrix | 矩阵 | [`matrix`](src/main/java/com/thealgorithms/matrix) |
| Determinant | 行列式 | `matrix` 模块 |
| Geometry | 几何 | [`geometry`](src/main/java/com/thealgorithms/geometry) |
| Convex Hull | 凸包 | 几何模块 |
| Cipher | 密码 | [`ciphers`](src/main/java/com/thealgorithms/ciphers) |
| Caesar Cipher | 凯撒密码 | `ciphers/Caesar.java` |
| Compression | 压缩 | [`compression`](src/main/java/com/thealgorithms/compression) |
| Physics Simulation | 物理模拟 | [`physics`](src/main/java/com/thealgorithms/physics) |
| Puzzle | 谜题 | [`puzzlesandgames`](src/main/java/com/thealgorithms/puzzlesandgames) |
| Utility | 工具类 | [`devutils`](src/main/java/com/thealgorithms/devutils) |

## 使用说明

1. 翻译或编写注释时优先查阅本表，确保关键术语一致。
2. 需要新增术语时，请：
   - 确认英文概念在仓库中确实出现；
   - 在拉取请求中说明推荐译法，并补充到此表格中；
   - 根据需要附上模块引用，方便其他译者定位上下文。
3. 若存在冲突译法，请在拉取请求讨论区@评审者，共同确定最终术语。
