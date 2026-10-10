import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        WordDictionary dictionary = new WordDictionary(wordList);
        if (!dictionary.contains(endWord)) {
            return new ArrayList<>();
        }
        DistanceMap distances = new BreadthFirstExplorer(dictionary).explore(beginWord, endWord);
        return new LadderBuilder(dictionary, distances).build(beginWord, endWord);
    }
}

/** The set of valid words, able to list the words one letter away from a given word. */
class WordDictionary {
    private final Set<String> words;

    WordDictionary(List<String> wordList) {
        this.words = new HashSet<>(wordList);
    }

    boolean contains(String word) {
        return words.contains(word);
    }

    List<String> neighborsOf(String word) {
        List<String> neighbors = new ArrayList<>();
        char[] letters = word.toCharArray();
        for (int i = 0; i < letters.length; i++) {
            char original = letters[i];
            for (char letter = 'a'; letter <= 'z'; letter++) {
                if (letter == original) {
                    continue;
                }
                letters[i] = letter;
                String candidate = new String(letters);
                if (words.contains(candidate)) {
                    neighbors.add(candidate);
                }
            }
            letters[i] = original;
        }
        return neighbors;
    }
}

/** Number of transformations needed to reach each word from the begin word. */
class DistanceMap {
    private final Map<String, Integer> distances = new HashMap<>();

    void record(String word, int distance) {
        distances.put(word, distance);
    }

    boolean isReached(String word) {
        return distances.containsKey(word);
    }

    int distanceTo(String word) {
        return distances.get(word);
    }

    /** True when {@code previous} sits exactly one step before {@code word} on a shortest path. */
    boolean isPredecessor(String previous, String word) {
        return isReached(previous) && distanceTo(previous) + 1 == distanceTo(word);
    }
}

/** Breadth-first search that measures the distance of every word up to the end word's level. */
class BreadthFirstExplorer {
    private final WordDictionary dictionary;

    BreadthFirstExplorer(WordDictionary dictionary) {
        this.dictionary = dictionary;
    }

    DistanceMap explore(String beginWord, String endWord) {
        DistanceMap distances = new DistanceMap();
        Deque<String> queue = new ArrayDeque<>();
        distances.record(beginWord, 0);
        queue.add(beginWord);

        while (!queue.isEmpty() && !distances.isReached(endWord)) {
            for (int remaining = queue.size(); remaining > 0; remaining--) {
                String word = queue.poll();
                int nextDistance = distances.distanceTo(word) + 1;
                for (String neighbor : dictionary.neighborsOf(word)) {
                    if (!distances.isReached(neighbor)) {
                        distances.record(neighbor, nextDistance);
                        queue.add(neighbor);
                    }
                }
            }
        }
        return distances;
    }
}

/**
 * Rebuilds every shortest ladder by walking backwards from the end word, so that only
 * words lying on some shortest path are ever visited.
 */
class LadderBuilder {
    private final WordDictionary dictionary;
    private final DistanceMap distances;
    private final List<List<String>> ladders = new ArrayList<>();
    private final Deque<String> path = new ArrayDeque<>();

    LadderBuilder(WordDictionary dictionary, DistanceMap distances) {
        this.dictionary = dictionary;
        this.distances = distances;
    }

    List<List<String>> build(String beginWord, String endWord) {
        if (distances.isReached(endWord)) {
            path.push(endWord);
            walkBack(endWord, beginWord);
            path.pop();
        }
        return ladders;
    }

    private void walkBack(String word, String beginWord) {
        if (word.equals(beginWord)) {
            ladders.add(new ArrayList<>(path));
            return;
        }
        for (String previous : predecessorsOf(word, beginWord)) {
            path.push(previous);
            walkBack(previous, beginWord);
            path.pop();
        }
    }

    private List<String> predecessorsOf(String word, String beginWord) {
        // beginWord may be absent from the dictionary, so it is checked separately.
        if (distances.distanceTo(word) == 1) {
            return Collections.singletonList(beginWord);
        }
        List<String> predecessors = new ArrayList<>();
        for (String neighbor : dictionary.neighborsOf(word)) {
            if (distances.isPredecessor(neighbor, word)) {
                predecessors.add(neighbor);
            }
        }
        return predecessors;
    }
}
