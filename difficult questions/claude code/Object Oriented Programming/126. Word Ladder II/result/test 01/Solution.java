import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Dictionary dictionary = new Dictionary(wordList);
        if (!dictionary.contains(endWord)) {
            return new ArrayList<>();
        }
        LadderGraph graph = new LadderGraphBuilder(dictionary).build(beginWord, endWord);
        return new PathCollector(graph).collect(beginWord, endWord);
    }
}

class Dictionary {
    private final Set<String> words;

    Dictionary(List<String> wordList) {
        this.words = new HashSet<>(wordList);
    }

    boolean contains(String word) {
        return words.contains(word);
    }

    void remove(String word) {
        words.remove(word);
    }

    List<String> neighborsOf(String word) {
        List<String> neighbors = new ArrayList<>();
        char[] chars = word.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char original = chars[i];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == original) {
                    continue;
                }
                chars[i] = c;
                String candidate = new String(chars);
                if (words.contains(candidate)) {
                    neighbors.add(candidate);
                }
            }
            chars[i] = original;
        }
        return neighbors;
    }
}

class LadderGraph {
    private final Map<String, List<String>> parents = new HashMap<>();
    private boolean endReached;

    void addParent(String child, String parent) {
        parents.computeIfAbsent(child, k -> new ArrayList<>()).add(parent);
    }

    List<String> parentsOf(String word) {
        return parents.getOrDefault(word, Collections.emptyList());
    }

    void markEndReached() {
        endReached = true;
    }

    boolean isEndReached() {
        return endReached;
    }
}

class LadderGraphBuilder {
    private final Dictionary dictionary;

    LadderGraphBuilder(Dictionary dictionary) {
        this.dictionary = dictionary;
    }

    LadderGraph build(String beginWord, String endWord) {
        LadderGraph graph = new LadderGraph();
        Set<String> currentLevel = new HashSet<>();
        currentLevel.add(beginWord);
        dictionary.remove(beginWord);

        while (!currentLevel.isEmpty() && !graph.isEndReached()) {
            Set<String> nextLevel = new HashSet<>();
            for (String word : currentLevel) {
                for (String neighbor : dictionary.neighborsOf(word)) {
                    nextLevel.add(neighbor);
                    graph.addParent(neighbor, word);
                    if (neighbor.equals(endWord)) {
                        graph.markEndReached();
                    }
                }
            }
            for (String word : nextLevel) {
                dictionary.remove(word);
            }
            currentLevel = nextLevel;
        }
        return graph;
    }
}

class PathCollector {
    private final LadderGraph graph;
    private final List<List<String>> results = new ArrayList<>();

    PathCollector(LadderGraph graph) {
        this.graph = graph;
    }

    List<List<String>> collect(String beginWord, String endWord) {
        if (!graph.isEndReached()) {
            return results;
        }
        LinkedList<String> path = new LinkedList<>();
        path.addFirst(endWord);
        backtrack(endWord, beginWord, path);
        return results;
    }

    private void backtrack(String word, String beginWord, LinkedList<String> path) {
        if (word.equals(beginWord)) {
            results.add(new ArrayList<>(path));
            return;
        }
        for (String parent : graph.parentsOf(word)) {
            path.addFirst(parent);
            backtrack(parent, beginWord, path);
            path.removeFirst();
        }
    }
}
