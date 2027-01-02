# LeetCode Solutions in Java

Daily LeetCode practice in Java — 3 problems a day, topic by topic.
I solve on LeetCode myself under `engineer_viraj`; this repo is my organised
reference copy, with the approach and complexity written on each file so I can
revise fast before interviews.

By Viraj Kumar ([engineer-viraj](https://github.com/engineer-viraj)).

## How it's organised

One folder per topic. Inside a folder, files are named
`NNNN-problem-name-difficulty.java`, so the problem number and difficulty are
visible without opening the file.

## Progress

| Day | Date | Topic | Problems |
| --- | --- | --- | --- |
| 1 | 13 Nov 2026 | Arrays & Hashing | 3 |
| 2 | 14 Nov 2026 | Two Pointers | 3 |
| 3 | 15 Nov 2026 | Sliding Window | 3 |
| 4 | 16 Nov 2026 | Stack | 3 |
| 5 | 17 Nov 2026 | Binary Search | 3 |
| 6 | 18 Nov 2026 | Linked List | 3 |
| 7 | 19 Nov 2026 | Trees | 3 |
| 8 | 20 Nov 2026 | Dynamic Programming | 3 |
| 9 | 21 Nov 2026 | Greedy | 3 |
| 10 | 22 Nov 2026 | Graphs | 3 |
| 11 | 23 Nov 2026 | Heap / Priority Queue | 3 |
| 12 | 24 Nov 2026 | Backtracking | 3 |
| 13 | 25 Nov 2026 | Bit Manipulation | 3 |
| 14 | 26 Nov 2026 | Intervals | 3 |
| 15 | 27 Nov 2026 | Strings | 3 |
| 16 | 28 Nov 2026 | Trie | 3 |
| 17 | 29 Nov 2026 | Math | 3 |
| 18 | 30 Nov 2026 | Sorting | 4 |
| 19 | 1 Dec 2026 | Prefix Sum | 4 |
| 20 | 2 Dec 2026 | Design | 4 |
| 21 | 3 Dec 2026 | Union Find | 4 |
| 22 | 4 Dec 2026 | Monotonic Stack | 4 |
| 23 | 5 Dec 2026 | Matrix | 4 |
| 24 | 6 Dec 2026 | Binary Search Tree | 4 |
| 25 | 7 Dec 2026 | Recursion | 4 |
| 26 | 8 Dec 2026 | Breadth-First Search | 4 |
| 27 | 9 Dec 2026 | Depth-First Search | 4 |
| 28 | 10 Dec 2026 | Topological Sort | 4 |
| 29 | 11 Dec 2026 | Two Heaps | 4 |
| 30 | 12 Dec 2026 | Divide and Conquer | 4 |
| 31 | 13 Dec 2026 | Segment Tree / Fenwick Tree | 4 |
| 32 | 14 Dec 2026 | Game Theory | 4 |
| 33 | 15 Dec 2026 | Shortest Path | 4 | 
 | 34 | 16 Dec 2026 | Knapsack DP | 4 |
| 35 | 17 Dec 2026 | Bitmask DP | 4 |
| 36 | 18 Dec 2026 | String Matching | 4 |
| 37 | 19 Dec 2026 | Combinatorics / Counting DP | 4 |
| 38 | 20 Dec 2026 | Simulation | 4 |
| 39 | 21 Dec 2026 | Geometry | 4 |
| 40 | 22 Dec 2026 | Tree DP | 4 |
| 41 | 23 Dec 2026 | Queue / Deque | 4 |
| 42 | 24 Dec 2026 | Hash Table | 4 |
| 43 | 25 Dec 2026 | LCA / Binary Lifting | 4 |
| 44 | 26 Dec 2026 | String DP | 4 |
| 45 | 27 Dec 2026 | Sweep Line / Difference Array | 4 |
| 46 | 28 Dec 2026 | Binary Search on Answer | 4 |
| 47 | 29 Dec 2026 | Number Theory | 4 |
| 48 | 30 Dec 2026 | Palindrome DP | 4 |
| 49 | 31 Dec 2026 | XOR / Binary Trie | 4 | 
| 50 | 1 Jan 2027 | Counting / Bucket Sort | 3 |
| 51 | 2 Jan 2027 | Minimum Spanning Tree | 3 |

## Arrays & Hashing

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 1 | [Two Sum](https://leetcode.com/problems/two-sum/) | Easy | HashMap | [0001-two-sum-easy.java](arrays-hashing/0001-two-sum-easy.java) |
| 49 | [Group Anagrams](https://leetcode.com/problems/group-anagrams/) | Medium | Sorted key + HashMap | [0049-group-anagrams-medium.java](arrays-hashing/0049-group-anagrams-medium.java) |
| 347 | [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | HashMap + min-heap of size k | [0347-top-k-frequent-elements-medium.java](arrays-hashing/0347-top-k-frequent-elements-medium.java) |

## Two Pointers

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 11 | [Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Two pointers, move the shorter line | [0011-container-with-most-water-medium.java](two-pointers/0011-container-with-most-water-medium.java) |
| 125 | [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) | Easy | Two pointers, skip non-alphanumeric | [0125-valid-palindrome-easy.java](two-pointers/0125-valid-palindrome-easy.java) |
| 167 | [Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | Two pointers on sorted array | [0167-two-sum-ii-input-array-is-sorted-medium.java](two-pointers/0167-two-sum-ii-input-array-is-sorted-medium.java) |

## Sliding Window

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 3 | [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/) | Medium | Sliding window + last-index map | [0003-longest-substring-without-repeating-characters-medium.java](sliding-window/0003-longest-substring-without-repeating-characters-medium.java) |
| 121 | [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Track min price, best profit so far | [0121-best-time-to-buy-and-sell-stock-easy.java](sliding-window/0121-best-time-to-buy-and-sell-stock-easy.java) |
| 424 | [Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/) | Medium | Sliding window, at most k replacements | [0424-longest-repeating-character-replacement-medium.java](sliding-window/0424-longest-repeating-character-replacement-medium.java) |

## Stack

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 20 | [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/) | Easy | Stack of openers, match on closer | [0020-valid-parentheses-easy.java](stack/0020-valid-parentheses-easy.java) |
| 150 | [Evaluate Reverse Polish Notation](https://leetcode.com/problems/evaluate-reverse-polish-notation/) | Medium | Stack of operands, apply operator to top two | [0150-evaluate-reverse-polish-notation-medium.java](stack/0150-evaluate-reverse-polish-notation-medium.java) |
| 155 | [Min Stack](https://leetcode.com/problems/min-stack/) | Medium | Second stack tracking min at each level | [0155-min-stack-medium.java](stack/0155-min-stack-medium.java) |

## Binary Search

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 33 | [Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | Binary search, one half is always sorted | [0033-search-in-rotated-sorted-array-medium.java](binary-search/0033-search-in-rotated-sorted-array-medium.java) |
| 153 | [Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | Binary search on the rotation point | [0153-find-minimum-in-rotated-sorted-array-medium.java](binary-search/0153-find-minimum-in-rotated-sorted-array-medium.java) |
| 704 | [Binary Search](https://leetcode.com/problems/binary-search/) | Easy | Classic binary search | [0704-binary-search-easy.java](binary-search/0704-binary-search-easy.java) |

## Linked List

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 19 | [Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | Medium | Two pointers with a fixed gap, dummy head | [0019-remove-nth-node-from-end-of-list-medium.java](linked-list/0019-remove-nth-node-from-end-of-list-medium.java) |
| 143 | [Reorder List](https://leetcode.com/problems/reorder-list/) | Medium | Find middle, reverse second half, weave halves | [0143-reorder-list-medium.java](linked-list/0143-reorder-list-medium.java) |
| 206 | [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/) | Easy | Iterative three-pointer reversal | [0206-reverse-linked-list-easy.java](linked-list/0206-reverse-linked-list-easy.java) |

## Trees

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 98 | [Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | In-order traversal, strictly increasing | [0098-validate-binary-search-tree-medium.java](trees/0098-validate-binary-search-tree-medium.java) |
| 102 | [Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | Medium | BFS, one queue pass per level | [0102-binary-tree-level-order-traversal-medium.java](trees/0102-binary-tree-level-order-traversal-medium.java) |
| 226 | [Invert Binary Tree](https://leetcode.com/problems/invert-binary-tree/) | Easy | Recursion, swap children at every node | [0226-invert-binary-tree-easy.java](trees/0226-invert-binary-tree-easy.java) |

## Dynamic Programming

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 70 | [Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Fibonacci recurrence, two rolling variables | [0070-climbing-stairs-easy.java](dp/0070-climbing-stairs-easy.java) |
| 198 | [House Robber](https://leetcode.com/problems/house-robber/) | Medium | Take-or-skip DP, two rolling variables | [0198-house-robber-medium.java](dp/0198-house-robber-medium.java) |
| 322 | [Coin Change](https://leetcode.com/problems/coin-change/) | Medium | Bottom-up DP, fewest coins per amount | [0322-coin-change-medium.java](dp/0322-coin-change-medium.java) |

## Greedy

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 55 | [Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy, farthest reachable index | [0055-jump-game-medium.java](greedy/0055-jump-game-medium.java) |
| 134 | [Gas Station](https://leetcode.com/problems/gas-station/) | Medium | Greedy, skip failed stretches, check total | [0134-gas-station-medium.java](greedy/0134-gas-station-medium.java) |
| 455 | [Assign Cookies](https://leetcode.com/problems/assign-cookies/) | Easy | Sort both, smallest sufficient cookie per child | [0455-assign-cookies-easy.java](greedy/0455-assign-cookies-easy.java) |

## Graphs

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 133 | [Clone Graph](https://leetcode.com/problems/clone-graph/) | Medium | DFS + map from original node to its clone | [0133-clone-graph-medium.java](graphs/0133-clone-graph-medium.java) |
| 200 | [Number of Islands](https://leetcode.com/problems/number-of-islands/) | Medium | DFS, sink each island in place | [0200-number-of-islands-medium.java](graphs/0200-number-of-islands-medium.java) |
| 733 | [Flood Fill](https://leetcode.com/problems/flood-fill/) | Easy | DFS from the start pixel, recoloring marks visited | [0733-flood-fill-easy.java](graphs/0733-flood-fill-easy.java) |

## Heap / Priority Queue

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 215 | [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Min-heap of size k, root is the kth largest | [0215-kth-largest-element-in-an-array-medium.java](heap/0215-kth-largest-element-in-an-array-medium.java) |
| 973 | [K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Medium | Max-heap of size k by squared distance | [0973-k-closest-points-to-origin-medium.java](heap/0973-k-closest-points-to-origin-medium.java) |
| 1046 | [Last Stone Weight](https://leetcode.com/problems/last-stone-weight/) | Easy | Max-heap, smash the two heaviest, push back the difference | [1046-last-stone-weight-easy.java](heap/1046-last-stone-weight-easy.java) |

## Backtracking

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 46 | [Permutations](https://leetcode.com/problems/permutations/) | Medium | Backtracking, used array, record full paths | [0046-permutations-medium.java](backtracking/0046-permutations-medium.java) |
| 78 | [Subsets](https://leetcode.com/problems/subsets/) | Medium | Backtracking, record every node, start index avoids duplicates | [0078-subsets-medium.java](backtracking/0078-subsets-medium.java) |
| 401 | [Binary Watch](https://leetcode.com/problems/binary-watch/) | Easy | Try all 720 times, match set-bit count to turnedOn | [0401-binary-watch-easy.java](backtracking/0401-binary-watch-easy.java) |

## Bit Manipulation

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 136 | [Single Number](https://leetcode.com/problems/single-number/) | Easy | XOR the whole array, pairs cancel | [0136-single-number-easy.java](bit-manipulation/0136-single-number-easy.java) |
| 137 | [Single Number II](https://leetcode.com/problems/single-number-ii/) | Medium | Two masks count each bit mod 3 | [0137-single-number-ii-medium.java](bit-manipulation/0137-single-number-ii-medium.java) |
| 371 | [Sum of Two Integers](https://leetcode.com/problems/sum-of-two-integers/) | Medium | XOR for sum, AND + shift for carry, repeat | [0371-sum-of-two-integers-medium.java](bit-manipulation/0371-sum-of-two-integers-medium.java) |

## Intervals

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 56 | [Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Sort by start, sweep and extend the last merged interval | [0056-merge-intervals-medium.java](intervals/0056-merge-intervals-medium.java) |
| 57 | [Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | One pass in three phases: before, merge, after | [0057-insert-interval-medium.java](intervals/0057-insert-interval-medium.java) |
| 228 | [Summary Ranges](https://leetcode.com/problems/summary-ranges/) | Easy | Single scan, group runs of consecutive numbers | [0228-summary-ranges-easy.java](intervals/0228-summary-ranges-easy.java) |

## Strings

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 5 | [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/) | Medium | Expand around every centre, keep the longest span | [0005-longest-palindromic-substring-medium.java](strings/0005-longest-palindromic-substring-medium.java) |
| 242 | [Valid Anagram](https://leetcode.com/problems/valid-anagram/) | Easy | One 26-slot count array, +1 for s, -1 for t, all zeros | [0242-valid-anagram-easy.java](strings/0242-valid-anagram-easy.java) |
| 647 | [Palindromic Substrings](https://leetcode.com/problems/palindromic-substrings/) | Medium | Expand around every centre, count each valid expansion | [0647-palindromic-substrings-medium.java](strings/0647-palindromic-substrings-medium.java) |

## Trie

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 14 | [Longest Common Prefix](https://leetcode.com/problems/longest-common-prefix/) | Easy | Horizontal scan, shrink the first string until it prefixes all | [0014-longest-common-prefix-easy.java](trie/0014-longest-common-prefix-easy.java) |
| 208 | [Implement Trie (Prefix Tree)](https://leetcode.com/problems/implement-trie-prefix-tree/) | Medium | Trie node with 26 child slots + end-of-word flag | [0208-implement-trie-prefix-tree-medium.java](trie/0208-implement-trie-prefix-tree-medium.java) |
| 211 | [Design Add and Search Words Data Structure](https://leetcode.com/problems/design-add-and-search-words-data-structure/) | Medium | Trie + DFS, '.' branches into every child | [0211-design-add-and-search-words-data-structure-medium.java](trie/0211-design-add-and-search-words-data-structure-medium.java) |

## Math

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 7 | [Reverse Integer](https://leetcode.com/problems/reverse-integer/) | Medium | Peel digits, overflow check before each push | [0007-reverse-integer-medium.java](math/0007-reverse-integer-medium.java) |
| 9 | [Palindrome Number](https://leetcode.com/problems/palindrome-number/) | Easy | Reverse only the second half, compare halves | [0009-palindrome-number-easy.java](math/0009-palindrome-number-easy.java) |
| 50 | [Pow(x, n)](https://leetcode.com/problems/powx-n/) | Medium | Binary exponentiation on abs(n), invert the result | [0050-powx-n-medium.java](math/0050-powx-n-medium.java) |

## Sorting

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 23 | [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) | Hard | Min-heap of the k list heads, pop smallest, push its next | [0023-merge-k-sorted-lists-hard.java](sorting/0023-merge-k-sorted-lists-hard.java) |
| 75 | [Sort Colors](https://leetcode.com/problems/sort-colors/) | Medium | Dutch National Flag, three pointers, one pass | [0075-sort-colors-medium.java](sorting/0075-sort-colors-medium.java) |
| 88 | [Merge Sorted Array](https://leetcode.com/problems/merge-sorted-array/) | Easy | Merge from the back into the empty tail, O(1) space | [0088-merge-sorted-array-easy.java](sorting/0088-merge-sorted-array-easy.java) |
| 148 | [Sort List](https://leetcode.com/problems/sort-list/) | Medium | Top-down merge sort, split with slow/fast pointers | [0148-sort-list-medium.java](sorting/0148-sort-list-medium.java) |

## Prefix Sum

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 42 | [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) | Hard | Two pointers, water level is the shorter of the two running maxima | [0042-trapping-rain-water-hard.java](prefix-sum/0042-trapping-rain-water-hard.java) |
| 238 | [Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Prefix and suffix products in two passes, no division | [0238-product-of-array-except-self-medium.java](prefix-sum/0238-product-of-array-except-self-medium.java) |
| 560 | [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/) | Medium | Prefix sum + HashMap of earlier prefix counts | [0560-subarray-sum-equals-k-medium.java](prefix-sum/0560-subarray-sum-equals-k-medium.java) |
| 1480 | [Running Sum of 1d Array](https://leetcode.com/problems/running-sum-of-1d-array/) | Easy | Running sum in place, each entry builds on the previous | [1480-running-sum-of-1d-array-easy.java](prefix-sum/1480-running-sum-of-1d-array-easy.java) |

## Design

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 146 | [LRU Cache](https://leetcode.com/problems/lru-cache/) | Medium | HashMap + doubly linked list with sentinel nodes, most recent at the front | [0146-lru-cache-medium.java](design/0146-lru-cache-medium.java) |
| 355 | [Design Twitter](https://leetcode.com/problems/design-twitter/) | Medium | Global timestamp + per-user tweet lists, min-heap of the 10 newest | [0355-design-twitter-medium.java](design/0355-design-twitter-medium.java) |
| 460 | [LFU Cache](https://leetcode.com/problems/lfu-cache/) | Hard | Frequency buckets in recency order + minFreq pointer | [0460-lfu-cache-hard.java](design/0460-lfu-cache-hard.java) |
| 705 | [Design HashSet](https://leetcode.com/problems/design-hashset/) | Easy | Direct addressing, boolean array indexed by the key | [0705-design-hashset-easy.java](design/0705-design-hashset-easy.java) |

## Union Find

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 547 | [Number of Provinces](https://leetcode.com/problems/number-of-provinces/) | Medium | Union-Find, union connected cities, count distinct roots | [0547-number-of-provinces-medium.java](union-find/0547-number-of-provinces-medium.java) |
| 684 | [Redundant Connection](https://leetcode.com/problems/redundant-connection/) | Medium | Union edges in order, first edge inside one component is redundant | [0684-redundant-connection-medium.java](union-find/0684-redundant-connection-medium.java) |
| 765 | [Couples Holding Hands](https://leetcode.com/problems/couples-holding-hands/) | Hard | Union couples sharing a seat pair, answer is n minus components | [0765-couples-holding-hands-hard.java](union-find/0765-couples-holding-hands-hard.java) |
| 1971 | [Find if Path Exists in Graph](https://leetcode.com/problems/find-if-path-exists-in-graph/) | Easy | Union-Find, source and destination share a root | [1971-find-if-path-exists-in-graph-easy.java](union-find/1971-find-if-path-exists-in-graph-easy.java) |

## Monotonic Stack

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 84 | [Largest Rectangle in Histogram](https://leetcode.com/problems/largest-rectangle-in-histogram/) | Hard | Increasing stack, popped bar's walls are the current bar and the new stack top | [0084-largest-rectangle-in-histogram-hard.java](monotonic-stack/0084-largest-rectangle-in-histogram-hard.java) |
| 496 | [Next Greater Element I](https://leetcode.com/problems/next-greater-element-i/) | Easy | Decreasing stack maps each value to its next greater, then answer queries | [0496-next-greater-element-i-easy.java](monotonic-stack/0496-next-greater-element-i-easy.java) |
| 739 | [Daily Temperatures](https://leetcode.com/problems/daily-temperatures/) | Medium | Decreasing stack of indices, wait is the index difference | [0739-daily-temperatures-medium.java](monotonic-stack/0739-daily-temperatures-medium.java) |
| 901 | [Online Stock Span](https://leetcode.com/problems/online-stock-span/) | Medium | Decreasing stack of (price, span) pairs, accumulate spans when popping | [0901-online-stock-span-medium.java](monotonic-stack/0901-online-stock-span-medium.java) |

## Matrix

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 48 | [Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | Transpose, then reverse each row | [0048-rotate-image-medium.java](matrix/0048-rotate-image-medium.java) |
| 54 | [Spiral Matrix](https://leetcode.com/problems/spiral-matrix/) | Medium | Four shrinking walls, guard the last row and column | [0054-spiral-matrix-medium.java](matrix/0054-spiral-matrix-medium.java) |
| 85 | [Maximal Rectangle](https://leetcode.com/problems/maximal-rectangle/) | Hard | Per-row histogram heights, monotonic-stack rectangle per row | [0085-maximal-rectangle-hard.java](matrix/0085-maximal-rectangle-hard.java) |
| 867 | [Transpose Matrix](https://leetcode.com/problems/transpose-matrix/) | Easy | Fresh n x m result, result[c][r] = matrix[r][c] | [0867-transpose-matrix-easy.java](matrix/0867-transpose-matrix-easy.java) |

## Binary Search Tree

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 99 | [Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) | Hard | In-order walk, spot the order drops, swap the two misplaced values | [0099-recover-binary-search-tree-hard.java](bst/0099-recover-binary-search-tree-hard.java) |
| 230 | [Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Iterative in-order with a stack, stop at the kth node visited | [0230-kth-smallest-element-in-a-bst-medium.java](bst/0230-kth-smallest-element-in-a-bst-medium.java) |
| 450 | [Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) | Medium | Find the node, replace with inorder successor for the two-child case | [0450-delete-node-in-a-bst-medium.java](bst/0450-delete-node-in-a-bst-medium.java) |
| 700 | [Search in a Binary Search Tree](https://leetcode.com/problems/search-in-a-binary-search-tree/) | Easy | Walk down using the BST property, left if smaller, right if larger | [0700-search-in-a-binary-search-tree-easy.java](bst/0700-search-in-a-binary-search-tree-easy.java) |

## Recursion

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 10 | [Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/) | Hard | Recursion with memoisation on the two positions, star matches zero or one more | [0010-regular-expression-matching-hard.java](recursion/0010-regular-expression-matching-hard.java) |
| 22 | [Generate Parentheses](https://leetcode.com/problems/generate-parentheses/) | Medium | Backtracking, add '(' while open remains, ')' only while it stays behind open | [0022-generate-parentheses-medium.java](recursion/0022-generate-parentheses-medium.java) |
| 39 | [Combination Sum](https://leetcode.com/problems/combination-sum/) | Medium | Backtracking with a start index so each combination is built once, reuse allowed | [0039-combination-sum-medium.java](recursion/0039-combination-sum-medium.java) |
| 509 | [Fibonacci Number](https://leetcode.com/problems/fibonacci-number/) | Easy | Memoised recursion, each fib(i) computed once | [0509-fibonacci-number-easy.java](recursion/0509-fibonacci-number-easy.java) |

## Breadth-First Search

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 111 | [Minimum Depth of Binary Tree](https://leetcode.com/problems/minimum-depth-of-binary-tree/) | Easy | BFS level by level, first leaf reached is the nearest | [0111-minimum-depth-of-binary-tree-easy.java](bfs/0111-minimum-depth-of-binary-tree-easy.java) |
| 127 | [Word Ladder](https://leetcode.com/problems/word-ladder/) | Hard | BFS over words, neighbours by one-letter changes, unvisited set | [0127-word-ladder-hard.java](bfs/0127-word-ladder-hard.java) |
| 417 | [Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | BFS uphill from both ocean borders, answer is the intersection | [0417-pacific-atlantic-water-flow-medium.java](bfs/0417-pacific-atlantic-water-flow-medium.java) |
| 542 | [01 Matrix](https://leetcode.com/problems/01-matrix/) | Medium | Multi-source BFS from all zeros, first wave gives the shortest distance | [0542-01-matrix-medium.java](bfs/0542-01-matrix-medium.java) |

## Depth-First Search

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 104 | [Maximum Depth of Binary Tree](https://leetcode.com/problems/maximum-depth-of-binary-tree/) | Easy | Recursive DFS, 1 plus the deeper subtree's depth | [0104-maximum-depth-of-binary-tree-easy.java](dfs/0104-maximum-depth-of-binary-tree-easy.java) |
| 113 | [Path Sum II](https://leetcode.com/problems/path-sum-ii/) | Medium | DFS with backtracking, record root-to-leaf paths matching the target sum | [0113-path-sum-ii-medium.java](dfs/0113-path-sum-ii-medium.java) |
| 212 | [Word Search II](https://leetcode.com/problems/word-search-ii/) | Hard | Trie of words + grid DFS, prune paths that are not word prefixes | [0212-word-search-ii-hard.java](dfs/0212-word-search-ii-hard.java) |
| 797 | [All Paths From Source to Target](https://leetcode.com/problems/all-paths-from-source-to-target/) | Medium | DFS with backtracking on a DAG, no visited set needed | [0797-all-paths-from-source-to-target-medium.java](dfs/0797-all-paths-from-source-to-target-medium.java) |

## Topological Sort

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 207 | [Course Schedule](https://leetcode.com/problems/course-schedule/) | Medium | Kahn's algorithm, peel zero in-degree courses, all taken means no cycle | [0207-course-schedule-medium.java](topological-sort/0207-course-schedule-medium.java) |
| 210 | [Course Schedule II](https://leetcode.com/problems/course-schedule-ii/) | Medium | Kahn's algorithm, the pop order is a valid topological order | [0210-course-schedule-ii-medium.java](topological-sort/0210-course-schedule-ii-medium.java) |
| 329 | [Longest Increasing Path in a Matrix](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/) | Hard | DFS with memoisation on the implicit DAG, no visited set needed | [0329-longest-increasing-path-in-a-matrix-hard.java](topological-sort/0329-longest-increasing-path-in-a-matrix-hard.java) |
| 997 | [Find the Town Judge](https://leetcode.com/problems/find-the-town-judge/) | Easy | Net trust score per person, the judge is the only one at n - 1 | [0997-find-the-town-judge-easy.java](topological-sort/0997-find-the-town-judge-easy.java) |

## Two Heaps

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 295 | [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | Hard | Two heaps split the stream at the median, lower half max-heap, upper half min-heap | [0295-find-median-from-data-stream-hard.java](two-heaps/0295-find-median-from-data-stream-hard.java) |
| 373 | [Find K Pairs with Smallest Sums](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/) | Medium | Min-heap of row heads, pop the smallest pair, push the next pair from its row | [0373-find-k-pairs-with-smallest-sums-medium.java](two-heaps/0373-find-k-pairs-with-smallest-sums-medium.java) |
| 692 | [Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/) | Medium | Frequency map + min-heap of size k, weakest candidate on top, reverse at the end | [0692-top-k-frequent-words-medium.java](two-heaps/0692-top-k-frequent-words-medium.java) |
| 703 | [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/) | Easy | Min-heap of the k largest seen so far, root is the kth largest | [0703-kth-largest-element-in-a-stream-easy.java](two-heaps/0703-kth-largest-element-in-a-stream-easy.java) |

## Divide and Conquer

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 191 | [Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | Easy | Parallel bit counting, sum adjacent bit fields with masks | [0191-number-of-1-bits-easy.java](divide-and-conquer/0191-number-of-1-bits-easy.java) |
| 241 | [Different Ways to Add Parentheses](https://leetcode.com/problems/different-ways-to-add-parentheses/) | Medium | Split at each operator, combine every left result with every right result, memoised | [0241-different-ways-to-add-parentheses-medium.java](divide-and-conquer/0241-different-ways-to-add-parentheses-medium.java) |
| 315 | [Count of Smaller Numbers After Self](https://leetcode.com/problems/count-of-smaller-numbers-after-self/) | Hard | Merge sort on indices, right-half elements placed first are the smaller ones after | [0315-count-of-smaller-numbers-after-self-hard.java](divide-and-conquer/0315-count-of-smaller-numbers-after-self-hard.java) |
| 395 | [Longest Substring with At Least K Repeating Characters](https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/) | Medium | Split the range at any letter appearing fewer than k times, solve both sides | [0395-longest-substring-with-at-least-k-repeating-characters-medium.java](divide-and-conquer/0395-longest-substring-with-at-least-k-repeating-characters-medium.java) |

## Segment Tree / Fenwick Tree

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 303 | [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/) | Easy | Prefix sums, range sum is one subtraction | [0303-range-sum-query-immutable-easy.java](segment-tree/0303-range-sum-query-immutable-easy.java) |
| 304 | [Range Sum Query 2D - Immutable](https://leetcode.com/problems/range-sum-query-2d-immutable/) | Medium | 2D prefix sums, inclusion-exclusion on the rectangle corners | [0304-range-sum-query-2d-immutable-medium.java](segment-tree/0304-range-sum-query-2d-immutable-medium.java) |
| 307 | [Range Sum Query - Mutable](https://leetcode.com/problems/range-sum-query-mutable/) | Medium | Fenwick tree, point update and prefix sum both walk O(log n) blocks | [0307-range-sum-query-mutable-medium.java](segment-tree/0307-range-sum-query-mutable-medium.java) |
| 327 | [Count of Range Sum](https://leetcode.com/problems/count-of-range-sum/) | Hard | Prefix sums + merge sort, two pointers count valid pairs across the halves | [0327-count-of-range-sum-hard.java](segment-tree/0327-count-of-range-sum-hard.java) |

## Game Theory

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 292 | [Nim Game](https://leetcode.com/problems/nim-game/) | Easy | Multiples of 4 are losing, always hand one back | [0292-nim-game-easy.java](game-theory/0292-nim-game-easy.java) |
| 486 | [Predict the Winner](https://leetcode.com/problems/predict-the-winner/) | Medium | Interval DP on the score difference, take either end | [0486-predict-the-winner-medium.java](game-theory/0486-predict-the-winner-medium.java) |
| 877 | [Stone Game](https://leetcode.com/problems/stone-game/) | Medium | Score-difference interval DP, Alice wins on a positive difference | [0877-stone-game-medium.java](game-theory/0877-stone-game-medium.java) |
| 1406 | [Stone Game III](https://leetcode.com/problems/stone-game-iii/) | Hard | Suffix DP on the score difference, try taking 1-3 stones | [1406-stone-game-iii-hard.java](game-theory/1406-stone-game-iii-hard.java) |

## Shortest Path

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 743 | [Network Delay Time](https://leetcode.com/problems/network-delay-time/) | Medium | Dijkstra from the source, answer is the largest shortest distance | [0743-network-delay-time-medium.java](shortest-path/0743-network-delay-time-medium.java) |
| 787 | [Cheapest Flights Within K Stops](https://leetcode.com/problems/cheapest-flights-within-k-stops/) | Medium | Bellman-Ford for k + 1 rounds, relaxing from a copy each round | [0787-cheapest-flights-within-k-stops-medium.java](shortest-path/0787-cheapest-flights-within-k-stops-medium.java) |
| 1791 | [Find Center of Star Graph](https://leetcode.com/problems/find-center-of-star-graph/) | Easy | The centre is the node shared by the first two edges | [1791-find-center-of-star-graph-easy.java](shortest-path/1791-find-center-of-star-graph-easy.java) |
| 2045 | [Second Minimum Time to Reach Destination](https://leetcode.com/problems/second-minimum-time-to-reach-destination/) | Hard | Dijkstra keeping two distinct arrival times per vertex, wait out red signals | [2045-second-minimum-time-to-reach-destination-hard.java](shortest-path/2045-second-minimum-time-to-reach-destination-hard.java) |

## Knapsack DP

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 416 | [Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/) | Medium | 0/1 knapsack on half the total, sums walked downwards | [0416-partition-equal-subset-sum-medium.java](knapsack/0416-partition-equal-subset-sum-medium.java) |
| 494 | [Target Sum](https://leetcode.com/problems/target-sum/) | Medium | Signs collapse to counting subsets summing to (total + target) / 2 | [0494-target-sum-medium.java](knapsack/0494-target-sum-medium.java) |
| 746 | [Min Cost Climbing Stairs](https://leetcode.com/problems/min-cost-climbing-stairs/) | Easy | Cheapest cost to each step from one or two steps below, two variables | [0746-min-cost-climbing-stairs-easy.java](knapsack/0746-min-cost-climbing-stairs-easy.java) |
| 879 | [Profitable Schemes](https://leetcode.com/problems/profitable-schemes/) | Hard | 0/1 knapsack over members and profit capped at minProfit | [0879-profitable-schemes-hard.java](knapsack/0879-profitable-schemes-hard.java) |

## Bitmask DP

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 338 | [Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | ans[i] = ans[i shifted right by 1] plus the lowest bit | [0338-counting-bits-easy.java](bitmask-dp/0338-counting-bits-easy.java) |
| 464 | [Can I Win](https://leetcode.com/problems/can-i-win/) | Medium | Memoised minimax over the mask of used numbers | [0464-can-i-win-medium.java](bitmask-dp/0464-can-i-win-medium.java) |
| 526 | [Beautiful Arrangement](https://leetcode.com/problems/beautiful-arrangement/) | Medium | Mask of placed numbers, next position is the set-bit count plus 1 | [0526-beautiful-arrangement-medium.java](bitmask-dp/0526-beautiful-arrangement-medium.java) |
| 847 | [Shortest Path Visiting All Nodes](https://leetcode.com/problems/shortest-path-visiting-all-nodes/) | Hard | BFS over (node, visited mask) states from every start | [0847-shortest-path-visiting-all-nodes-hard.java](bitmask-dp/0847-shortest-path-visiting-all-nodes-hard.java) |

## String Matching

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 28 | [Find the Index of the First Occurrence in a String](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/) | Easy | KMP, on a mismatch fall back through the lps table instead of restarting | [0028-find-the-index-of-the-first-occurrence-in-a-string-easy.java](string-matching/0028-find-the-index-of-the-first-occurrence-in-a-string-easy.java) |
| 187 | [Repeated DNA Sequences](https://leetcode.com/problems/repeated-dna-sequences/) | Medium | Two bits per base, a 10-base window is a 20-bit rolling code | [0187-repeated-dna-sequences-medium.java](string-matching/0187-repeated-dna-sequences-medium.java) |
| 214 | [Shortest Palindrome](https://leetcode.com/problems/shortest-palindrome/) | Hard | KMP prefix function of s + '#' + reverse(s) gives the longest palindromic prefix | [0214-shortest-palindrome-hard.java](string-matching/0214-shortest-palindrome-hard.java) |
| 686 | [Repeated String Match](https://leetcode.com/problems/repeated-string-match/) | Medium | Repeat a to cover b, then check that and one extra copy | [0686-repeated-string-match-medium.java](string-matching/0686-repeated-string-match-medium.java) |

## Combinatorics / Counting DP

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 62 | [Unique Paths](https://leetcode.com/problems/unique-paths/) | Medium | Ways to a cell are ways from above plus ways from the left, one rolling row | [0062-unique-paths-medium.java](combinatorics/0062-unique-paths-medium.java) |
| 118 | [Pascal's Triangle](https://leetcode.com/problems/pascals-triangle/) | Easy | Each interior entry is the sum of the two entries above it | [0118-pascals-triangle-easy.java](combinatorics/0118-pascals-triangle-easy.java) |
| 377 | [Combination Sum IV](https://leetcode.com/problems/combination-sum-iv/) | Medium | dp over the total, last element can be any num, so order counts | [0377-combination-sum-iv-medium.java](combinatorics/0377-combination-sum-iv-medium.java) |
| 1220 | [Count Vowels Permutation](https://leetcode.com/problems/count-vowels-permutation/) | Hard | Five counters by last vowel, advanced with the follow rules backwards | [1220-count-vowels-permutation-hard.java](combinatorics/1220-count-vowels-permutation-hard.java) |

## Simulation

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 68 | [Text Justification](https://leetcode.com/problems/text-justification/) | Hard | Greedy line packing, leftover spaces spread over the gaps, left gaps first | [0068-text-justification-hard.java](simulation/0068-text-justification-hard.java) |
| 498 | [Diagonal Traverse](https://leetcode.com/problems/diagonal-traverse/) | Medium | Walk diagonally, bounce off the edges to the next diagonal | [0498-diagonal-traverse-medium.java](simulation/0498-diagonal-traverse-medium.java) |
| 657 | [Robot Return to Origin](https://leetcode.com/problems/robot-return-to-origin/) | Easy | Track the (x, y) position, both coordinates must cancel to zero | [0657-robot-return-to-origin-easy.java](simulation/0657-robot-return-to-origin-easy.java) |
| 885 | [Spiral Matrix III](https://leetcode.com/problems/spiral-matrix-iii/) | Medium | Simulate the spiral, legs grow every two turns, record in-grid cells | [0885-spiral-matrix-iii-medium.java](simulation/0885-spiral-matrix-iii-medium.java) |

## Geometry

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 587 | [Erect the Fence](https://leetcode.com/problems/erect-the-fence/) | Hard | Andrew monotone chain convex hull, collinear boundary points kept | [0587-erect-the-fence-hard.java](geometry/0587-erect-the-fence-hard.java) |
| 939 | [Minimum Area Rectangle](https://leetcode.com/problems/minimum-area-rectangle/) | Medium | Group by column, shared y values give the smallest height per column pair | [0939-minimum-area-rectangle-medium.java](geometry/0939-minimum-area-rectangle-medium.java) |
| 963 | [Minimum Area Rectangle II](https://leetcode.com/problems/minimum-area-rectangle-ii/) | Medium | Right-angle corner plus perpendicular neighbours force the fourth corner | [0963-minimum-area-rectangle-ii-medium.java](geometry/0963-minimum-area-rectangle-ii-medium.java) |
| 1232 | [Check If It Is a Straight Line](https://leetcode.com/problems/check-if-it-is-a-straight-line/) | Easy | Cross product with the direction from the first two points must be zero | [1232-check-if-it-is-a-straight-line-easy.java](geometry/1232-check-if-it-is-a-straight-line-easy.java) |

## Tree DP

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 124 | [Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | Hard | Return best downward sum, clamp negative children, record the bend | [0124-binary-tree-maximum-path-sum-hard.java](tree-dp/0124-binary-tree-maximum-path-sum-hard.java) |
| 337 | [House Robber III](https://leetcode.com/problems/house-robber-iii/) | Medium | Two states per node: rob this, or skip it and free the children | [0337-house-robber-iii-medium.java](tree-dp/0337-house-robber-iii-medium.java) |
| 543 | [Diameter of Binary Tree](https://leetcode.com/problems/diameter-of-binary-tree/) | Easy | Return height, record left height plus right height at each node | [0543-diameter-of-binary-tree-easy.java](tree-dp/0543-diameter-of-binary-tree-easy.java) |
| 979 | [Distribute Coins in Binary Tree](https://leetcode.com/problems/distribute-coins-in-binary-tree/) | Medium | Return excess coins, sum abs(excess) as moves across each edge | [0979-distribute-coins-in-binary-tree-medium.java](tree-dp/0979-distribute-coins-in-binary-tree-medium.java) |

## Queue / Deque

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 239 | [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/) | Hard | Monotonic deque of indices, values decreasing, front is the window max | [0239-sliding-window-maximum-hard.java](queue-deque/0239-sliding-window-maximum-hard.java) |
| 622 | [Design Circular Queue](https://leetcode.com/problems/design-circular-queue/) | Medium | Ring array with head plus size, tail slot derived with modulo | [0622-design-circular-queue-medium.java](queue-deque/0622-design-circular-queue-medium.java) |
| 933 | [Number of Recent Calls](https://leetcode.com/problems/number-of-recent-calls/) | Easy | Queue of ping times, drop those older than t - 3000 from the front | [0933-number-of-recent-calls-easy.java](queue-deque/0933-number-of-recent-calls-easy.java) |
| 1670 | [Design Front Middle Back Queue](https://leetcode.com/problems/design-front-middle-back-queue/) | Medium | Two balanced deques, frontmost middle is the last of the left half | [1670-design-front-middle-back-queue-medium.java](queue-deque/1670-design-front-middle-back-queue-medium.java) |

## Hash Table

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 30 | [Substring with Concatenation of All Words](https://leetcode.com/problems/substring-with-concatenation-of-all-words/) | Hard | Sliding window of equal-length chunks per offset, frequency map of needed words | [0030-substring-with-concatenation-of-all-words-hard.java](hash-table/0030-substring-with-concatenation-of-all-words-hard.java) |
| 128 | [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/) | Medium | HashSet, only count upward from run heads with no predecessor | [0128-longest-consecutive-sequence-medium.java](hash-table/0128-longest-consecutive-sequence-medium.java) |
| 217 | [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | HashSet, a failed add means the value was seen before | [0217-contains-duplicate-easy.java](hash-table/0217-contains-duplicate-easy.java) |
| 380 | [Insert Delete GetRandom O(1)](https://leetcode.com/problems/insert-delete-getrandom-o1/) | Medium | ArrayList plus value-to-index map, swap with last element on remove | [0380-insert-delete-getrandom-o1-medium.java](hash-table/0380-insert-delete-getrandom-o1-medium.java) |

## LCA / Binary Lifting

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 235 | [Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Easy | Walk down the BST, the split point of p and q is the LCA | [0235-lowest-common-ancestor-of-a-binary-search-tree-easy.java](lca-binary-lifting/0235-lowest-common-ancestor-of-a-binary-search-tree-easy.java) |
| 236 | [Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | Medium | Post-order DFS, both sides non-null means this node is the LCA | [0236-lowest-common-ancestor-of-a-binary-tree-medium.java](lca-binary-lifting/0236-lowest-common-ancestor-of-a-binary-tree-medium.java) |
| 1123 | [Lowest Common Ancestor of Deepest Leaves](https://leetcode.com/problems/lowest-common-ancestor-of-deepest-leaves/) | Medium | DFS returns deepest-leaf depth plus its LCA, equal depths join at this node | [1123-lowest-common-ancestor-of-deepest-leaves-medium.java](lca-binary-lifting/1123-lowest-common-ancestor-of-deepest-leaves-medium.java) |
| 1483 | [Kth Ancestor of a Tree Node](https://leetcode.com/problems/kth-ancestor-of-a-tree-node/) | Hard | Binary lifting table of 2^j-th ancestors, one jump per set bit of k | [1483-kth-ancestor-of-a-tree-node-hard.java](lca-binary-lifting/1483-kth-ancestor-of-a-tree-node-hard.java) |

## String DP

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 97 | [Interleaving String](https://leetcode.com/problems/interleaving-string/) | Medium | DP over prefixes, i + j fixes the next s3 character, one rolling row | [0097-interleaving-string-medium.java](string-dp/0097-interleaving-string-medium.java) |
| 115 | [Distinct Subsequences](https://leetcode.com/problems/distinct-subsequences/) | Hard | Counting DP over prefixes, one row updated right to left, empty target is 1 way | [0115-distinct-subsequences-hard.java](string-dp/0115-distinct-subsequences-hard.java) |
| 392 | [Is Subsequence](https://leetcode.com/problems/is-subsequence/) | Easy | Two pointers, advance in s whenever characters match while scanning t | [0392-is-subsequence-easy.java](string-dp/0392-is-subsequence-easy.java) |
| 1143 | [Longest Common Subsequence](https://leetcode.com/problems/longest-common-subsequence/) | Medium | Two-string DP in one rolling row, diagonal kept in a prev variable | [1143-longest-common-subsequence-medium.java](string-dp/1143-longest-common-subsequence-medium.java) |

## Sweep Line / Difference Array

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 729 | [My Calendar I](https://leetcode.com/problems/my-calendar-i/) | Medium | TreeMap by start time, only the floor and ceiling neighbours can conflict | [0729-my-calendar-i-medium.java](sweep-line/0729-my-calendar-i-medium.java) |
| 732 | [My Calendar III](https://leetcode.com/problems/my-calendar-iii/) | Hard | Difference map of endpoints, sweep in time order for the max overlap | [0732-my-calendar-iii-hard.java](sweep-line/0732-my-calendar-iii-hard.java) |
| 1094 | [Car Pooling](https://leetcode.com/problems/car-pooling/) | Medium | Difference array over positions, sweep the load against capacity | [1094-car-pooling-medium.java](sweep-line/1094-car-pooling-medium.java) |
| 1854 | [Maximum Population Year](https://leetcode.com/problems/maximum-population-year/) | Easy | Difference array over years, earliest year at the peak population | [1854-maximum-population-year-easy.java](sweep-line/1854-maximum-population-year-easy.java) |

## Binary Search on Answer

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 374 | [Guess Number Higher or Lower](https://leetcode.com/problems/guess-number-higher-or-lower/) | Easy | Binary search on [1, n], the guess API is the check | [0374-guess-number-higher-or-lower-easy.java](binary-search-on-answer/0374-guess-number-higher-or-lower-easy.java) |
| 410 | [Split Array Largest Sum](https://leetcode.com/problems/split-array-largest-sum/) | Hard | Binary search the cap, greedy check counts parts needed | [0410-split-array-largest-sum-hard.java](binary-search-on-answer/0410-split-array-largest-sum-hard.java) |
| 875 | [Koko Eating Bananas](https://leetcode.com/problems/koko-eating-bananas/) | Medium | Binary search the speed, check sums ceil(pile / speed) hours | [0875-koko-eating-bananas-medium.java](binary-search-on-answer/0875-koko-eating-bananas-medium.java) |
| 1011 | [Capacity To Ship Packages Within D Days](https://leetcode.com/problems/capacity-to-ship-packages-within-d-days/) | Medium | Binary search the capacity, greedy check fills each day in order | [1011-capacity-to-ship-packages-within-d-days-medium.java](binary-search-on-answer/1011-capacity-to-ship-packages-within-d-days-medium.java) |

## Number Theory

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 263 | [Ugly Number](https://leetcode.com/problems/ugly-number/) | Easy | Divide out factors 2, 3 and 5, the remainder must be 1 | [0263-ugly-number-easy.java](number-theory/0263-ugly-number-easy.java) |
| 264 | [Ugly Number II](https://leetcode.com/problems/ugly-number-ii/) | Medium | Three-pointer DP merge over factors 2, 3 and 5, advance all ties | [0264-ugly-number-ii-medium.java](number-theory/0264-ugly-number-ii-medium.java) |
| 313 | [Super Ugly Number](https://leetcode.com/problems/super-ugly-number/) | Medium | One pointer per prime, next value is the smallest candidate | [0313-super-ugly-number-medium.java](number-theory/0313-super-ugly-number-medium.java) |
| 829 | [Consecutive Numbers Sum](https://leetcode.com/problems/consecutive-numbers-sum/) | Hard | Enumerate run length k, check n minus triangular part is a multiple of k | [0829-consecutive-numbers-sum-hard.java](number-theory/0829-consecutive-numbers-sum-hard.java) |

## Palindrome DP

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 131 | [Palindrome Partitioning](https://leetcode.com/problems/palindrome-partitioning/) | Medium | Precomputed palindrome table plus backtracking over palindromic prefixes | [0131-palindrome-partitioning-medium.java](palindrome-dp/0131-palindrome-partitioning-medium.java) |
| 132 | [Palindrome Partitioning II](https://leetcode.com/problems/palindrome-partitioning-ii/) | Hard | Expand around centres, relax min pieces for each prefix | [0132-palindrome-partitioning-ii-hard.java](palindrome-dp/0132-palindrome-partitioning-ii-hard.java) |
| 516 | [Longest Palindromic Subsequence](https://leetcode.com/problems/longest-palindromic-subsequence/) | Medium | Interval DP in one rolling row, equal ends add 2 | [0516-longest-palindromic-subsequence-medium.java](palindrome-dp/0516-longest-palindromic-subsequence-medium.java) |
| 680 | [Valid Palindrome II](https://leetcode.com/problems/valid-palindrome-ii/) | Easy | Two pointers, on mismatch try deleting either side | [0680-valid-palindrome-ii-easy.java](palindrome-dp/0680-valid-palindrome-ii-easy.java) |

## XOR / Binary Trie

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 268 | [Missing Number](https://leetcode.com/problems/missing-number/) | Easy | XOR indices and values, present numbers cancel in pairs | [0268-missing-number-easy.java](xor-trie/0268-missing-number-easy.java) |
| 421 | [Maximum XOR of Two Numbers in an Array](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) | Medium | Binary trie, greedily prefer the opposite bit at each level | [0421-maximum-xor-of-two-numbers-in-an-array-medium.java](xor-trie/0421-maximum-xor-of-two-numbers-in-an-array-medium.java) |
| 1707 | [Maximum XOR With an Element From Array](https://leetcode.com/problems/maximum-xor-with-an-element-from-array/) | Hard | Sort queries by limit, insert allowed numbers into a binary trie offline | [1707-maximum-xor-with-an-element-from-array-hard.java](xor-trie/1707-maximum-xor-with-an-element-from-array-hard.java) |
| 2429 | [Minimize XOR](https://leetcode.com/problems/minimize-xor/) | Medium | Copy set bits of num1 high to low, leftover bits go to lowest zeros | [2429-minimize-xor-medium.java](xor-trie/2429-minimize-xor-medium.java) |

## Counting / Bucket Sort

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 274 | [H-Index](https://leetcode.com/problems/h-index/) | Medium | Bucket papers by citations capped at n, sweep down until papers reach h | [0274-h-index-medium.java](counting-bucket-sort/0274-h-index-medium.java) |
| 451 | [Sort Characters By Frequency](https://leetcode.com/problems/sort-characters-by-frequency/) | Medium | Bucket distinct characters by frequency, read highest bucket first | [0451-sort-characters-by-frequency-medium.java](counting-bucket-sort/0451-sort-characters-by-frequency-medium.java) |
| 1122 | [Relative Sort Array](https://leetcode.com/problems/relative-sort-array/) | Easy | Frequency array over bounded values, emit arr2 order then the rest ascending | [1122-relative-sort-array-easy.java](counting-bucket-sort/1122-relative-sort-array-easy.java) |

## Minimum Spanning Tree

| # | Problem | Difficulty | Approach | Solution |
| --- | --- | --- | --- | --- |
| 1489 | [Find Critical and Pseudo-Critical Edges in Minimum Spanning Tree](https://leetcode.com/problems/find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree/) | Hard | Kruskal per edge: banned edge raising the weight is critical, forced edge keeping it is pseudo-critical | [1489-find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree-hard.java](minimum-spanning-tree/1489-find-critical-and-pseudo-critical-edges-in-minimum-spanning-tree-hard.java) |
| 1584 | [Min Cost to Connect All Points](https://leetcode.com/problems/min-cost-to-connect-all-points/) | Medium | Prim's algorithm, dense O(n^2) form over Manhattan distances | [1584-min-cost-to-connect-all-points-medium.java](minimum-spanning-tree/1584-min-cost-to-connect-all-points-medium.java) |
| 1631 | [Path With Minimum Effort](https://leetcode.com/problems/path-with-minimum-effort/) | Medium | Kruskal over neighbouring cells, stop when start and target connect | [1631-path-with-minimum-effort-medium.java](minimum-spanning-tree/1631-path-with-minimum-effort-medium.java) |

## Note

Reference solutions for learning and revision. These solutions are also
submitted on LeetCode under `engineer_viraj`.
