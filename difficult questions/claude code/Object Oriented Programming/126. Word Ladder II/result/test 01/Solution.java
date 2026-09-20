import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Solution {

    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        WordGraph graph = new WordGraph(beginWord, endWord, wordList);
        if (!graph.isEndReachable()) {
            return new ArrayList<>();
        }
        return new PathBuilder(graph, beginWord, endWord).buildAll();
    }

    /** Builds the shortest-path DAG via BFS, storing each word's BFS level and its predecessors. */
    static class WordGraph {
        private final Set<String> dictionary;
        private final Map<String, Integer> distance = new HashMap<>();
        private final Map<String, List<String>> parents = new HashMap<>();
        private final String endWord;

        WordGraph(String beginWord, String endWord, List<String> wordList) {
            this.endWord = endWord;
            this.dictionary = new HashSet<>(wordList);
            if (dictionary.contains(endWord)) {
                bfs(beginWord);
            }
        }

        boolean isEndReachable() {
            return distance.containsKey(endWord);
        }

        List<String> parentsOf(String word) {
            return parents.getOrDefault(word, Collections.emptyList());
        }

        private void bfs(String beginWord) {
            Queue<String> queue = new LinkedList<>();
            queue.add(beginWord);
            distance.put(beginWord, 0);

            while (!queue.isEmpty() && !distance.containsKey(endWord)) {
                int size = queue.size();
                for (int i = 0; i < size; i++) {
                    String word = queue.poll();
                    int nextLevel = distance.get(word) + 1;
                    for (String next : neighbors(word)) {
                        Integer known = distance.get(next);
                        if (known == null) {
                            distance.put(next, nextLevel);
                            parents.computeIfAbsent(next, k -> new ArrayList<>()).add(word);
                            queue.add(next);
                        } else if (known == nextLevel) {
                            parents.get(next).add(word);
                        }
                    }
                }
            }
        }

        private List<String> neighbors(String word) {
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

    /** Backtracks from endWord to beginWord over the predecessor graph to enumerate all shortest paths. */
    static class PathBuilder {
        private final WordGraph graph;
        private final String beginWord;
        private final String endWord;
        private final List<List<String>> paths = new ArrayList<>();
        private final LinkedList<String> current = new LinkedList<>();

        PathBuilder(WordGraph graph, String beginWord, String endWord) {
            this.graph = graph;
            this.beginWord = beginWord;
            this.endWord = endWord;
        }

        List<List<String>> buildAll() {
            backtrack(endWord);
            return paths;
        }

        private void backtrack(String word) {
            current.addFirst(word);
            if (word.equals(beginWord)) {
                paths.add(new ArrayList<>(current));
            } else {
                for (String parent : graph.parentsOf(word)) {
                    backtrack(parent);
                }
            }
            current.removeFirst();
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.findLadders("hit", "cog", Arrays.asList("hot", "dot", "dog", "lot", "log", "cog")));
        System.out.println(s.findLadders("hit", "cog", Arrays.asList("hot", "dot", "dog", "lot", "log")));
    }
}
