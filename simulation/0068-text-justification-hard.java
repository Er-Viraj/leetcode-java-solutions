// LeetCode 68 — Text Justification (Hard)
// https://leetcode.com/problems/text-justification/
//
// Approach: Greedily pack as many words as fit on each line (words plus
// at least one space between neighbours). For a full line, the leftover
// spaces are spread over the gaps: every gap gets spaces / gaps, and
// the first spaces % gaps gaps get one extra, so the left gaps are
// never narrower than the right ones. The last line (and any line with
// a single word) is left-justified: single spaces between words and
// padding at the end.
// Time: O(total characters) — each word and space is written once.
// Space: O(maxWidth) per line being built, besides the output.

import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> lines = new ArrayList<>();
        int i = 0;
        while (i < words.length) {
            int j = i;
            int length = 0;
            while (j < words.length
                    && length + words[j].length() + (j - i) <= maxWidth) {
                length += words[j].length();
                j++;
            }
            int count = j - i;
            StringBuilder line = new StringBuilder();
            if (j == words.length || count == 1) {
                // Last line, or a single word: left-justify.
                for (int k = i; k < j; k++) {
                    if (k > i) {
                        line.append(' ');
                    }
                    line.append(words[k]);
                }
                while (line.length() < maxWidth) {
                    line.append(' ');
                }
            } else {
                int spaces = maxWidth - length;
                int gaps = count - 1;
                int each = spaces / gaps;
                int extra = spaces % gaps;
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        int gap = each + (k - i < extra ? 1 : 0);
                        for (int s = 0; s < gap; s++) {
                            line.append(' ');
                        }
                    }
                }
            }
            lines.add(line.toString());
            i = j;
        }
        return lines;
    }
}
