import java.util.*;

/**
 * 126. Word Ladder II - Object-Oriented solution.
 *
 * Strategy: a BFS builds a "parents" graph restricted to shortest paths,
 * then a DFS walks back from endWord to beginWord to collect every path.
 */
public class Solution {

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        WordGraph graph = new WordGraph(beginWord, endWord, wordList);
        return new LadderFinder(graph).findAll();
    }

    /** Holds the dictionary and knows how to generate neighbours of a word. */
    static class WordGraph {
        private final String beginWord;
        private final String endWord;
        private final Set<String> dictionary;

        WordGraph(String beginWord, String endWord, List<String> wordList) {
            this.beginWord = beginWord;
            this.endWord = endWord;
            this.dictionary = new HashSet<>(wordList);
        }

        String getBeginWord() { return beginWord; }

        String getEndWord() { return endWord; }

        boolean isReachable() { return dictionary.contains(endWord); }

        boolean contains(String word) { return dictionary.contains(word); }

        /** All dictionary words that differ from {@code word} by exactly one letter. */
        List<String> neighbours(String word) {
            List<String> result = new ArrayList<>();
            char[] chars = word.toCharArray();
            for (int i = 0; i < chars.length; i++) {
                char original = chars[i];
                for (char c = 'a'; c <= 'z'; c++) {
                    if (c == original) continue;
                    chars[i] = c;
                    String candidate = new String(chars);
                    if (dictionary.contains(candidate)) {
                        result.add(candidate);
                    }
                }
                chars[i] = original;
            }
            return result;
        }
    }

    /** Runs the BFS + backtracking that produces all shortest ladders. */
    static class LadderFinder {
        private final WordGraph graph;
        private final Map<String, List<String>> parents = new HashMap<>();
        private final List<List<String>> ladders = new ArrayList<>();

        LadderFinder(WordGraph graph) {
            this.graph = graph;
        }

        List<List<String>> findAll() {
            if (!graph.isReachable()) return ladders;
            if (buildParents()) {
                LinkedList<String> path = new LinkedList<>();
                path.add(graph.getEndWord());
                collect(graph.getEndWord(), path);
            }
            return ladders;
        }

        /** Level-by-level BFS; records every parent that reaches a word at its shortest depth. */
        private boolean buildParents() {
            String begin = graph.getBeginWord();
            String end = graph.getEndWord();
            Set<String> currentLevel = new HashSet<>();
            currentLevel.add(begin);
            Set<String> visited = new HashSet<>();
            visited.add(begin);

            while (!currentLevel.isEmpty()) {
                Set<String> nextLevel = new HashSet<>();
                for (String word : currentLevel) {
                    for (String next : graph.neighbours(word)) {
                        if (visited.contains(next)) continue;
                        parents.computeIfAbsent(next, k -> new ArrayList<>()).add(word);
                        nextLevel.add(next);
                    }
                }
                visited.addAll(nextLevel);
                if (nextLevel.contains(end)) return true;
                currentLevel = nextLevel;
            }
            return false;
        }

        /** DFS from endWord back to beginWord following the parents graph. */
        private void collect(String word, LinkedList<String> path) {
            if (word.equals(graph.getBeginWord())) {
                ladders.add(new ArrayList<>(path));
                return;
            }
            for (String parent : parents.getOrDefault(word, Collections.emptyList())) {
                path.addFirst(parent);
                collect(parent, path);
                path.removeFirst();
            }
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.findLadders("hit", "cog",
                Arrays.asList("hot", "dot", "dog", "lot", "log", "cog")));
        System.out.println(solution.findLadders("hit", "cog",
                Arrays.asList("hot", "dot", "dog", "lot", "log")));
    }
}
