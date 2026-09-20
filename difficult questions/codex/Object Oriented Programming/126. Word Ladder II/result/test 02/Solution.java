import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Solution {
    public List<List<String>> findLadders(
            String beginWord, String endWord, List<String> wordList) {
        WordLadderSearch search = new WordLadderSearch(beginWord, endWord, wordList);
        return search.findAllShortestLadders();
    }

    private static final class WordLadderSearch {
        private final String start;
        private final String target;
        private final Set<String> words;
        private final Map<String, List<String>> parents;

        private WordLadderSearch(
                String start, String target, List<String> wordList) {
            this.start = start;
            this.target = target;
            this.words = new HashSet<>(wordList);
            this.parents = new HashMap<>();
        }

        private List<List<String>> findAllShortestLadders() {
            if (!words.contains(target) || !buildShortestPathTree()) {
                return new ArrayList<>();
            }

            List<List<String>> ladders = new ArrayList<>();
            LinkedList<String> path = new LinkedList<>();
            path.add(target);
            reconstructPaths(target, path, ladders);
            return ladders;
        }

        private boolean buildShortestPathTree() {
            Queue<String> queue = new ArrayDeque<>();
            queue.offer(start);

            Set<String> unvisited = new HashSet<>(words);
            unvisited.remove(start);
            boolean targetReached = false;

            while (!queue.isEmpty() && !targetReached) {
                int wordsAtCurrentDistance = queue.size();
                Set<String> reachedAtNextDistance = new HashSet<>();

                for (int i = 0; i < wordsAtCurrentDistance; i++) {
                    String current = queue.poll();

                    for (String neighbor : unvisitedNeighbors(current, unvisited)) {
                        parents.computeIfAbsent(neighbor, key -> new ArrayList<>())
                                .add(current);

                        if (reachedAtNextDistance.add(neighbor)) {
                            queue.offer(neighbor);
                        }

                        if (neighbor.equals(target)) {
                            targetReached = true;
                        }
                    }
                }

                // Words are removed only after the whole level is processed.
                // Thus, one word may retain every parent at the same distance.
                unvisited.removeAll(reachedAtNextDistance);
            }

            return targetReached;
        }

        private List<String> unvisitedNeighbors(String word, Set<String> unvisited) {
            List<String> neighbors = new ArrayList<>();
            char[] candidate = word.toCharArray();

            for (int index = 0; index < candidate.length; index++) {
                char original = candidate[index];

                for (char letter = 'a'; letter <= 'z'; letter++) {
                    if (letter == original) {
                        continue;
                    }

                    candidate[index] = letter;
                    String next = new String(candidate);
                    if (unvisited.contains(next)) {
                        neighbors.add(next);
                    }
                }

                candidate[index] = original;
            }

            return neighbors;
        }

        private void reconstructPaths(
                String current,
                LinkedList<String> path,
                List<List<String>> ladders) {
            if (current.equals(start)) {
                List<String> ladder = new ArrayList<>(path);
                Collections.reverse(ladder);
                ladders.add(ladder);
                return;
            }

            for (String parent : parents.getOrDefault(current, Collections.emptyList())) {
                path.addLast(parent);
                reconstructPaths(parent, path, ladders);
                path.removeLast();
            }
        }
    }
}
