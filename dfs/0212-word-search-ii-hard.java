// LeetCode 212 — Word Search II (Hard)
// https://leetcode.com/problems/word-search-ii/
//
// Approach: build a trie from all the words, then run a single DFS from
// every cell of the board, following the trie. At each cell we only step
// to a neighbour if its letter is a child of the current trie node — the
// trie prunes every path that cannot be a word prefix, so the search
// explores shared prefixes (like "oa...") once instead of once per word.
// When we reach a trie node that ends a word, record it and clear the
// marker so the same word is not reported twice. Cells on the current
// path are marked '#' and restored afterwards (backtracking), so no cell
// is used twice in one word.
// Time: O(W * L + m * n * 4^L) — W * L to build the trie (W words, length
// at most L), and the board DFS visits at most 4^L paths from each of the
// m * n cells.
// Space: O(W * L) — the trie, plus the recursion stack of depth at most L.

import java.util.ArrayList;
import java.util.List;

class Solution {

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word; // non-null when a word ends at this node
    }

    private char[][] board;
    private List<String> result = new ArrayList<>();

    public List<String> findWords(char[][] board, String[] words) {
        this.board = board;
        TrieNode root = new TrieNode();
        for (String word : words) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int i = c - 'a';
                if (node.children[i] == null) {
                    node.children[i] = new TrieNode();
                }
                node = node.children[i];
            }
            node.word = word;
        }
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                dfs(r, c, root);
            }
        }
        return result;
    }

    private void dfs(int r, int c, TrieNode parent) {
        char ch = board[r][c];
        if (ch == '#') {
            return; // cell already used on this path
        }
        TrieNode node = parent.children[ch - 'a'];
        if (node == null) {
            return; // no word has this prefix: prune
        }
        if (node.word != null) {
            result.add(node.word);
            node.word = null; // never report the same word twice
        }
        board[r][c] = '#'; // mark as used
        if (r > 0) {
            dfs(r - 1, c, node);
        }
        if (r < board.length - 1) {
            dfs(r + 1, c, node);
        }
        if (c > 0) {
            dfs(r, c - 1, node);
        }
        if (c < board[r].length - 1) {
            dfs(r, c + 1, node);
        }
        board[r][c] = ch; // backtrack
    }
}
