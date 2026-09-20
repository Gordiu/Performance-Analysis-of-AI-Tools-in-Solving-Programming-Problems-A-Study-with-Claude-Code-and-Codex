import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Solution {
    public List<List<String>> findLadders(
            String beginWord, String endWord, List<String> wordList) {
        return new WordLadderFinder(beginWord, endWord, wordList).findShortestLadders();
    }

    private static final class WordLadderFinder {
        private final String beginWord;
        private final String endWord;
        private final Set<String> unvisitedWords;
        private final Map<String, List<String>> parents = new HashMap<>();

        private WordLadderFinder(
                String beginWord, String endWord, List<String> wordList) {
            this.beginWord = beginWord;
            this.endWord = endWord;
            this.unvisitedWords = new HashSet<>(wordList);
        }

        private List<List<String>> findShortestLadders() {
            if (!unvisitedWords.contains(endWord)) {
                return new ArrayList<>();
            }

            buildShortestPathGraph();
            if (!parents.containsKey(endWord)) {
                return new ArrayList<>();
            }

            List<List<String>> ladders = new ArrayList<>();
            Deque<String> path = new ArrayDeque<>();
            path.addFirst(endWord);
            buildLadders(endWord, path, ladders);
            return ladders;
        }

        private void buildShortestPathGraph() {
            Queue<String> queue = new ArrayDeque<>();
            queue.offer(beginWord);
            unvisitedWords.remove(beginWord);

            boolean endReached = false;
            while (!queue.isEmpty() && !endReached) {
                int wordsInLevel = queue.size();
                Set<String> discoveredInLevel = new HashSet<>();

                for (int i = 0; i < wordsInLevel; i++) {
                    String current = queue.poll();

                    for (String neighbor : findNeighbors(current)) {
                        parents.computeIfAbsent(neighbor, key -> new ArrayList<>())
                                .add(current);

                        if (discoveredInLevel.add(neighbor)) {
                            queue.offer(neighbor);
                        }
                        if (neighbor.equals(endWord)) {
                            endReached = true;
                        }
                    }
                }

                // Words are removed only after the whole level is processed,
                // preserving every parent that belongs to a shortest path.
                unvisitedWords.removeAll(discoveredInLevel);
            }
        }

        private List<String> findNeighbors(String word) {
            List<String> neighbors = new ArrayList<>();
            char[] characters = word.toCharArray();

            for (int index = 0; index < characters.length; index++) {
                char original = characters[index];

                for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                    if (replacement == original) {
                        continue;
                    }

                    characters[index] = replacement;
                    String candidate = new String(characters);
                    if (unvisitedWords.contains(candidate)) {
                        neighbors.add(candidate);
                    }
                }

                characters[index] = original;
            }

            return neighbors;
        }

        private void buildLadders(
                String word,
                Deque<String> path,
                List<List<String>> ladders) {
            if (word.equals(beginWord)) {
                ladders.add(new ArrayList<>(path));
                return;
            }

            for (String parent : parents.getOrDefault(word, Collections.emptyList())) {
                path.addFirst(parent);
                buildLadders(parent, path, ladders);
                path.removeFirst();
            }
        }
    }
}
