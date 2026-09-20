import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Solution {
    public List<List<String>> findLadders(
            String beginWord, String endWord, List<String> wordList) {
        Set<String> dictionary = new HashSet<>(wordList);
        if (!dictionary.contains(endWord)) {
            return new ArrayList<>();
        }

        TransformationGraph graph =
                new TransformationGraphBuilder(dictionary).build(beginWord, endWord);
        return new ShortestPathCollector(graph, beginWord, endWord).collect();
    }

    /** Directed graph containing only edges that belong to shortest BFS levels. */
    private static final class TransformationGraph {
        private final Map<String, List<String>> nextWords = new HashMap<>();

        private void connect(String from, String to) {
            nextWords.computeIfAbsent(from, ignored -> new ArrayList<>()).add(to);
        }

        private List<String> neighborsOf(String word) {
            return nextWords.getOrDefault(word, Collections.emptyList());
        }
    }

    /** Builds the shortest-path graph one breadth-first level at a time. */
    private static final class TransformationGraphBuilder {
        private final Set<String> unvisitedWords;

        private TransformationGraphBuilder(Set<String> dictionary) {
            this.unvisitedWords = new HashSet<>(dictionary);
        }

        private TransformationGraph build(String beginWord, String endWord) {
            TransformationGraph graph = new TransformationGraph();
            Queue<String> currentLevel = new ArrayDeque<>();
            currentLevel.offer(beginWord);
            unvisitedWords.remove(beginWord);

            boolean endReached = false;
            while (!currentLevel.isEmpty() && !endReached) {
                int levelSize = currentLevel.size();
                Set<String> discoveredAtThisLevel = new HashSet<>();

                for (int i = 0; i < levelSize; i++) {
                    String current = currentLevel.poll();
                    for (String candidate : generateUnvisitedNeighbors(current)) {
                        graph.connect(current, candidate);

                        if (discoveredAtThisLevel.add(candidate)) {
                            currentLevel.offer(candidate);
                        }
                        if (candidate.equals(endWord)) {
                            endReached = true;
                        }
                    }
                }

                // Keeping words available until the level ends preserves every
                // possible parent of a word in a shortest transformation.
                unvisitedWords.removeAll(discoveredAtThisLevel);
            }

            return graph;
        }

        private List<String> generateUnvisitedNeighbors(String word) {
            List<String> neighbors = new ArrayList<>();
            char[] characters = word.toCharArray();

            for (int position = 0; position < characters.length; position++) {
                char original = characters[position];
                for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                    if (replacement == original) {
                        continue;
                    }

                    characters[position] = replacement;
                    String candidate = new String(characters);
                    if (unvisitedWords.contains(candidate)) {
                        neighbors.add(candidate);
                    }
                }
                characters[position] = original;
            }

            return neighbors;
        }
    }

    /** Enumerates all paths from beginWord to endWord in the shortest-path graph. */
    private static final class ShortestPathCollector {
        private final TransformationGraph graph;
        private final String beginWord;
        private final String endWord;
        private final List<List<String>> paths = new ArrayList<>();

        private ShortestPathCollector(
                TransformationGraph graph, String beginWord, String endWord) {
            this.graph = graph;
            this.beginWord = beginWord;
            this.endWord = endWord;
        }

        private List<List<String>> collect() {
            List<String> currentPath = new ArrayList<>();
            currentPath.add(beginWord);
            search(beginWord, currentPath);
            return paths;
        }

        private void search(String currentWord, List<String> currentPath) {
            if (currentWord.equals(endWord)) {
                paths.add(new ArrayList<>(currentPath));
                return;
            }

            for (String nextWord : graph.neighborsOf(currentWord)) {
                currentPath.add(nextWord);
                search(nextWord, currentPath);
                currentPath.remove(currentPath.size() - 1);
            }
        }
    }
}
