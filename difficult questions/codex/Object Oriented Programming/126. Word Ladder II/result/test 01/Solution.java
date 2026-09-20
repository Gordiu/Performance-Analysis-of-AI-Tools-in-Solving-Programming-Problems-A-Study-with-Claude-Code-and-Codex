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
        return new WordLadderSolver(beginWord, endWord, wordList).solve();
    }

    private static final class WordLadderSolver {
        private final String beginWord;
        private final String endWord;
        private final Set<String> dictionary;
        private final Map<String, List<String>> predecessors = new HashMap<>();

        private WordLadderSolver(
                String beginWord, String endWord, List<String> wordList) {
            this.beginWord = beginWord;
            this.endWord = endWord;
            this.dictionary = new HashSet<>(wordList);
        }

        private List<List<String>> solve() {
            List<List<String>> shortestLadders = new ArrayList<>();
            if (!dictionary.contains(endWord)) {
                return shortestLadders;
            }

            buildShortestPathGraph();
            if (!predecessors.containsKey(endWord)) {
                return shortestLadders;
            }

            Deque<String> currentPath = new ArrayDeque<>();
            currentPath.addFirst(endWord);
            collectPaths(endWord, currentPath, shortestLadders);
            return shortestLadders;
        }

        private void buildShortestPathGraph() {
            Queue<String> frontier = new ArrayDeque<>();
            frontier.offer(beginWord);
            dictionary.remove(beginWord);

            boolean reachedEnd = false;
            while (!frontier.isEmpty() && !reachedEnd) {
                int levelSize = frontier.size();
                Set<String> discoveredThisLevel = new HashSet<>();

                for (int i = 0; i < levelSize; i++) {
                    String currentWord = frontier.poll();

                    for (String nextWord : findUnvisitedNeighbors(currentWord)) {
                        predecessors
                                .computeIfAbsent(nextWord, ignored -> new ArrayList<>())
                                .add(currentWord);

                        if (discoveredThisLevel.add(nextWord)) {
                            frontier.offer(nextWord);
                        }
                        if (nextWord.equals(endWord)) {
                            reachedEnd = true;
                        }
                    }
                }

                // A word remains available throughout the level so that every
                // shortest predecessor leading to it can be recorded.
                dictionary.removeAll(discoveredThisLevel);
            }
        }

        private List<String> findUnvisitedNeighbors(String word) {
            List<String> neighbors = new ArrayList<>();
            char[] letters = word.toCharArray();

            for (int position = 0; position < letters.length; position++) {
                char originalLetter = letters[position];
                for (char candidate = 'a'; candidate <= 'z'; candidate++) {
                    if (candidate == originalLetter) {
                        continue;
                    }

                    letters[position] = candidate;
                    String transformedWord = new String(letters);
                    if (dictionary.contains(transformedWord)) {
                        neighbors.add(transformedWord);
                    }
                }
                letters[position] = originalLetter;
            }
            return neighbors;
        }

        private void collectPaths(
                String word,
                Deque<String> currentPath,
                List<List<String>> shortestLadders) {
            if (word.equals(beginWord)) {
                shortestLadders.add(new ArrayList<>(currentPath));
                return;
            }

            for (String previousWord
                    : predecessors.getOrDefault(word, Collections.emptyList())) {
                currentPath.addFirst(previousWord);
                collectPaths(previousWord, currentPath, shortestLadders);
                currentPath.removeFirst();
            }
        }
    }
}
