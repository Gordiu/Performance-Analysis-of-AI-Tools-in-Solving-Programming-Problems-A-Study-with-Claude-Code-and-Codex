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
        WordLadderSolver solver = new WordLadderSolver(new WordDictionary(wordList));
        return solver.solve(beginWord, endWord);
    }
}

class WordDictionary {
    private final Set<String> unvisited;

    WordDictionary(List<String> words) {
        this.unvisited = new HashSet<>(words);
    }

    boolean contains(String word) {
        return unvisited.contains(word);
    }

    void markVisited(Set<String> words) {
        unvisited.removeAll(words);
    }

    void markVisited(String word) {
        unvisited.remove(word);
    }

    List<String> adjacentWords(String word) {
        List<String> result = new ArrayList<>();
        char[] letters = word.toCharArray();
        for (int i = 0; i < letters.length; i++) {
            char saved = letters[i];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == saved) {
                    continue;
                }
                letters[i] = c;
                String candidate = String.valueOf(letters);
                if (unvisited.contains(candidate)) {
                    result.add(candidate);
                }
            }
            letters[i] = saved;
        }
        return result;
    }
}

class PredecessorMap {
    private final Map<String, List<String>> predecessors = new HashMap<>();

    void link(String from, String to) {
        predecessors.computeIfAbsent(to, k -> new ArrayList<>()).add(from);
    }

    List<String> of(String word) {
        return predecessors.getOrDefault(word, Collections.emptyList());
    }
}

class WordLadderSolver {
    private final WordDictionary dictionary;
    private final PredecessorMap predecessors = new PredecessorMap();

    WordLadderSolver(WordDictionary dictionary) {
        this.dictionary = dictionary;
    }

    List<List<String>> solve(String beginWord, String endWord) {
        if (!dictionary.contains(endWord)) {
            return new ArrayList<>();
        }
        if (!exploreLevels(beginWord, endWord)) {
            return new ArrayList<>();
        }
        return new PathBuilder(predecessors, beginWord).buildAllPathsTo(endWord);
    }

    private boolean exploreLevels(String beginWord, String endWord) {
        Set<String> frontier = new HashSet<>();
        frontier.add(beginWord);
        dictionary.markVisited(beginWord);

        while (!frontier.isEmpty()) {
            Set<String> next = new HashSet<>();
            boolean found = false;
            for (String word : frontier) {
                for (String neighbor : dictionary.adjacentWords(word)) {
                    predecessors.link(word, neighbor);
                    next.add(neighbor);
                    if (neighbor.equals(endWord)) {
                        found = true;
                    }
                }
            }
            if (found) {
                return true;
            }
            dictionary.markVisited(next);
            frontier = next;
        }
        return false;
    }
}

class PathBuilder {
    private final PredecessorMap predecessors;
    private final String beginWord;
    private final List<List<String>> paths = new ArrayList<>();
    private final Deque<String> current = new ArrayDeque<>();

    PathBuilder(PredecessorMap predecessors, String beginWord) {
        this.predecessors = predecessors;
        this.beginWord = beginWord;
    }

    List<List<String>> buildAllPathsTo(String endWord) {
        current.push(endWord);
        walkBack(endWord);
        return paths;
    }

    private void walkBack(String word) {
        if (word.equals(beginWord)) {
            paths.add(new ArrayList<>(current));
            return;
        }
        for (String previous : predecessors.of(word)) {
            current.push(previous);
            walkBack(previous);
            current.pop();
        }
    }
}
