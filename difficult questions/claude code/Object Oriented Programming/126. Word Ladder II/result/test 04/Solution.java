import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Solution {

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Dictionary dictionary = new Dictionary(wordList);
        if (!dictionary.contains(endWord)) {
            return new ArrayList<>();
        }
        LadderGraph graph = new LadderGraph(dictionary, beginWord, endWord);
        return graph.allShortestPaths();
    }

    /** Word set with single-letter-neighbour lookup. */
    static class Dictionary {
        private final Set<String> words;

        Dictionary(List<String> wordList) {
            this.words = new HashSet<>(wordList);
        }

        boolean contains(String word) {
            return words.contains(word);
        }

        List<String> neighborsOf(String word) {
            List<String> result = new ArrayList<>();
            char[] chars = word.toCharArray();
            for (int i = 0; i < chars.length; i++) {
                char original = chars[i];
                for (char c = 'a'; c <= 'z'; c++) {
                    if (c == original) continue;
                    chars[i] = c;
                    String candidate = new String(chars);
                    if (words.contains(candidate)) {
                        result.add(candidate);
                    }
                }
                chars[i] = original;
            }
            return result;
        }
    }

    /**
     * Layered BFS from beginWord that records, for every word reached on a shortest route,
     * the words from which it was reached (its parents). Paths are then rebuilt from endWord.
     */
    static class LadderGraph {
        private final String beginWord;
        private final String endWord;
        private final Map<String, List<String>> parents = new HashMap<>();
        private boolean reached;

        LadderGraph(Dictionary dictionary, String beginWord, String endWord) {
            this.beginWord = beginWord;
            this.endWord = endWord;
            explore(dictionary);
        }

        private void explore(Dictionary dictionary) {
            Set<String> visited = new HashSet<>();
            Set<String> level = new HashSet<>();
            level.add(beginWord);
            visited.add(beginWord);

            while (!level.isEmpty() && !reached) {
                Set<String> nextLevel = new HashSet<>();
                for (String word : level) {
                    for (String next : dictionary.neighborsOf(word)) {
                        if (visited.contains(next)) continue; // seen in an earlier level
                        parents.computeIfAbsent(next, k -> new ArrayList<>()).add(word);
                        nextLevel.add(next);
                        if (next.equals(endWord)) {
                            reached = true;
                        }
                    }
                }
                visited.addAll(nextLevel);
                level = nextLevel;
            }
        }

        List<List<String>> allShortestPaths() {
            List<List<String>> result = new ArrayList<>();
            if (!reached) {
                return result;
            }
            List<String> path = new ArrayList<>();
            path.add(endWord);
            collect(endWord, path, result);
            return result;
        }

        // path holds the words from the current word up to endWord, in reverse order
        private void collect(String word, List<String> path, List<List<String>> result) {
            if (word.equals(beginWord)) {
                List<String> ladder = new ArrayList<>(path);
                java.util.Collections.reverse(ladder);
                result.add(ladder);
                return;
            }
            for (String parent : parents.getOrDefault(word, java.util.Collections.emptyList())) {
                path.add(parent);
                collect(parent, path, result);
                path.remove(path.size() - 1);
            }
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.findLadders("hit", "cog", Arrays.asList("hot", "dot", "dog", "lot", "log", "cog")));
        System.out.println(s.findLadders("hit", "cog", Arrays.asList("hot", "dot", "dog", "lot", "log")));
    }
}
