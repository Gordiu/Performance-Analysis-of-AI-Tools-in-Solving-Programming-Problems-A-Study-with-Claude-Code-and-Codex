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
        WordGraph graph = new WordGraph(wordList);
        return new ShortestLadderFinder(graph).find(beginWord, endWord);
    }

    /** Represents the dictionary and is responsible for word transformations. */
    private static final class WordGraph {
        private final Set<String> words;

        WordGraph(List<String> wordList) {
            words = new HashSet<>(wordList);
        }

        boolean contains(String word) {
            return words.contains(word);
        }

        List<String> neighborsOf(String word) {
            List<String> neighbors = new ArrayList<>();
            char[] letters = word.toCharArray();

            for (int index = 0; index < letters.length; index++) {
                char original = letters[index];

                for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                    if (replacement == original) {
                        continue;
                    }

                    letters[index] = replacement;
                    String candidate = new String(letters);
                    if (words.contains(candidate)) {
                        neighbors.add(candidate);
                    }
                }

                letters[index] = original;
            }

            return neighbors;
        }
    }

    /** Builds the shortest-path DAG with BFS and enumerates its paths with DFS. */
    private static final class ShortestLadderFinder {
        private final WordGraph graph;
        private final Map<String, List<String>> nextWords = new HashMap<>();
        private final Map<String, Integer> distance = new HashMap<>();

        ShortestLadderFinder(WordGraph graph) {
            this.graph = graph;
        }

        List<List<String>> find(String beginWord, String endWord) {
            if (!graph.contains(endWord)) {
                return new ArrayList<>();
            }

            buildShortestPathGraph(beginWord, endWord);
            if (!distance.containsKey(endWord)) {
                return new ArrayList<>();
            }

            List<List<String>> answers = new ArrayList<>();
            List<String> path = new ArrayList<>();
            path.add(beginWord);
            collectPaths(beginWord, endWord, path, answers);
            return answers;
        }

        private void buildShortestPathGraph(String beginWord, String endWord) {
            Queue<String> queue = new ArrayDeque<>();
            queue.offer(beginWord);
            distance.put(beginWord, 0);

            int shortestDistance = Integer.MAX_VALUE;

            while (!queue.isEmpty()) {
                String current = queue.poll();
                int currentDistance = distance.get(current);

                if (currentDistance >= shortestDistance) {
                    continue;
                }

                for (String neighbor : graph.neighborsOf(current)) {
                    int candidateDistance = currentDistance + 1;

                    if (!distance.containsKey(neighbor)) {
                        distance.put(neighbor, candidateDistance);
                        queue.offer(neighbor);
                    }

                    // Only edges that advance exactly one BFS level can belong
                    // to a shortest transformation sequence.
                    if (distance.get(neighbor) == candidateDistance) {
                        nextWords
                                .computeIfAbsent(current, ignored -> new ArrayList<>())
                                .add(neighbor);
                    }

                    if (neighbor.equals(endWord)) {
                        shortestDistance = candidateDistance;
                    }
                }
            }
        }

        private void collectPaths(
                String current,
                String endWord,
                List<String> path,
                List<List<String>> answers) {
            if (current.equals(endWord)) {
                answers.add(new ArrayList<>(path));
                return;
            }

            for (String next : nextWords.getOrDefault(current, Collections.emptyList())) {
                path.add(next);
                collectPaths(next, endWord, path, answers);
                path.remove(path.size() - 1);
            }
        }
    }
}
