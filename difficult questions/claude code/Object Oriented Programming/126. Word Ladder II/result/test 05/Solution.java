import java.util.*;

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        WordDictionary dictionary = new WordDictionary(wordList);
        if (!dictionary.contains(endWord)) {
            return new ArrayList<>();
        }

        LadderGraph graph = new LadderGraph();
        LayeredSearch search = new LayeredSearch(dictionary, graph);
        if (!search.run(beginWord, endWord)) {
            return new ArrayList<>();
        }

        PathCollector collector = new PathCollector(graph);
        return collector.collect(beginWord, endWord);
    }
}

/**
 * Holds the set of words still available for the transformation
 * and generates the one-letter neighbors of a given word.
 */
class WordDictionary {
    private final Set<String> words;

    WordDictionary(List<String> wordList) {
        this.words = new HashSet<>(wordList);
    }

    boolean contains(String word) {
        return words.contains(word);
    }

    void removeAll(Collection<String> used) {
        words.removeAll(used);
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

/**
 * Stores, for every reached word, the words of the previous level
 * that lead to it along a shortest path.
 */
class LadderGraph {
    private final Map<String, List<String>> parents = new HashMap<>();

    void addEdge(String parent, String child) {
        parents.computeIfAbsent(child, k -> new ArrayList<>()).add(parent);
    }

    List<String> parentsOf(String word) {
        return parents.getOrDefault(word, Collections.emptyList());
    }
}

/**
 * Breadth-first search processed level by level, so that only
 * shortest-path edges are recorded in the graph.
 */
class LayeredSearch {
    private final WordDictionary dictionary;
    private final LadderGraph graph;

    LayeredSearch(WordDictionary dictionary, LadderGraph graph) {
        this.dictionary = dictionary;
        this.graph = graph;
    }

    boolean run(String beginWord, String endWord) {
        Set<String> currentLevel = new HashSet<>();
        currentLevel.add(beginWord);
        dictionary.removeAll(currentLevel);

        boolean found = false;
        while (!currentLevel.isEmpty() && !found) {
            Set<String> nextLevel = new HashSet<>();
            for (String word : currentLevel) {
                for (String neighbor : dictionary.neighborsOf(word)) {
                    graph.addEdge(word, neighbor);
                    nextLevel.add(neighbor);
                    if (neighbor.equals(endWord)) {
                        found = true;
                    }
                }
            }
            dictionary.removeAll(nextLevel);
            currentLevel = nextLevel;
        }
        return found;
    }
}

/**
 * Walks the parent graph backwards from the end word to rebuild
 * every shortest transformation sequence.
 */
class PathCollector {
    private final LadderGraph graph;
    private final List<List<String>> results = new ArrayList<>();
    private final LinkedList<String> path = new LinkedList<>();

    PathCollector(LadderGraph graph) {
        this.graph = graph;
    }

    List<List<String>> collect(String beginWord, String endWord) {
        path.addFirst(endWord);
        backtrack(beginWord, endWord);
        return results;
    }

    private void backtrack(String beginWord, String current) {
        if (current.equals(beginWord)) {
            results.add(new ArrayList<>(path));
            return;
        }
        for (String parent : graph.parentsOf(current)) {
            path.addFirst(parent);
            backtrack(beginWord, parent);
            path.removeFirst();
        }
    }
}
