import java.util.*;

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Dictionary dictionary = new Dictionary(wordList);
        if (!dictionary.contains(endWord)) {
            return new ArrayList<>();
        }

        LadderGraph graph = new LevelBfsExplorer(dictionary).explore(beginWord, endWord);
        return new PathReconstructor(graph).buildPaths(beginWord, endWord);
    }
}

/**
 * Holds the set of valid words and generates one-letter neighbours.
 */
class Dictionary {
    private final Set<String> words;

    Dictionary(List<String> wordList) {
        this.words = new HashSet<>(wordList);
    }

    boolean contains(String word) {
        return words.contains(word);
    }

    void remove(Collection<String> toRemove) {
        words.removeAll(toRemove);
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
 * Stores, for every reached word, the words on the previous BFS level that lead to it.
 */
class LadderGraph {
    private final Map<String, List<String>> parents = new HashMap<>();
    private boolean endReached;

    void addEdge(String parent, String child) {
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

/**
 * Explores the word space level by level, recording only shortest-path edges.
 */
class LevelBfsExplorer {
    private final Dictionary dictionary;

    LevelBfsExplorer(Dictionary dictionary) {
        this.dictionary = dictionary;
    }

    LadderGraph explore(String beginWord, String endWord) {
        LadderGraph graph = new LadderGraph();
        Set<String> currentLevel = new HashSet<>();
        currentLevel.add(beginWord);
        dictionary.remove(currentLevel);

        while (!currentLevel.isEmpty() && !graph.isEndReached()) {
            Set<String> nextLevel = new HashSet<>();
            for (String word : currentLevel) {
                for (String neighbor : dictionary.neighborsOf(word)) {
                    graph.addEdge(word, neighbor);
                    nextLevel.add(neighbor);
                    if (neighbor.equals(endWord)) {
                        graph.markEndReached();
                    }
                }
            }
            // Removing after the whole level keeps every shortest-path parent.
            dictionary.remove(nextLevel);
            currentLevel = nextLevel;
        }
        return graph;
    }
}

/**
 * Walks the parent links backwards from endWord to enumerate all shortest ladders.
 */
class PathReconstructor {
    private final LadderGraph graph;

    PathReconstructor(LadderGraph graph) {
        this.graph = graph;
    }

    List<List<String>> buildPaths(String beginWord, String endWord) {
        List<List<String>> result = new ArrayList<>();
        if (!graph.isEndReached()) {
            return result;
        }
        LinkedList<String> path = new LinkedList<>();
        path.addFirst(endWord);
        backtrack(endWord, beginWord, path, result);
        return result;
    }

    private void backtrack(String word, String beginWord, LinkedList<String> path, List<List<String>> result) {
        if (word.equals(beginWord)) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (String parent : graph.parentsOf(word)) {
            path.addFirst(parent);
            backtrack(parent, beginWord, path, result);
            path.removeFirst();
        }
    }
}
