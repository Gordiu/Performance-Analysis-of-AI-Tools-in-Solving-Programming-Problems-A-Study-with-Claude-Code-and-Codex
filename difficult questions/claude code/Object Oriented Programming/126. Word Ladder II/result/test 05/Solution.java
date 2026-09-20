import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Word Ladder II solved with an object-oriented design:
 *  - WordGraph: builds the BFS layered graph (parents map + distances).
 *  - PathBuilder: rebuilds all shortest paths by backtracking from endWord.
 *  - Solution: public entry point.
 */
class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Set<String> dictionary = new HashSet<>(wordList);
        if (!dictionary.contains(endWord)) {
            return new ArrayList<>();
        }

        WordGraph graph = new WordGraph(dictionary);
        if (!graph.search(beginWord, endWord)) {
            return new ArrayList<>();
        }

        return new PathBuilder(graph.getParents(), beginWord).buildPaths(endWord);
    }
}

/** Runs a level-by-level BFS and records, for each word, its predecessors on shortest paths. */
class WordGraph {
    private final Set<String> dictionary;
    private final Map<String, List<String>> parents = new HashMap<>();

    WordGraph(Set<String> dictionary) {
        this.dictionary = dictionary;
    }

    Map<String, List<String>> getParents() {
        return parents;
    }

    /** @return true if endWord is reachable from beginWord. */
    boolean search(String beginWord, String endWord) {
        Set<String> visited = new HashSet<>();
        visited.add(beginWord);

        Queue<String> queue = new LinkedList<>();
        queue.add(beginWord);

        boolean found = false;
        while (!queue.isEmpty() && !found) {
            int size = queue.size();
            Set<String> levelVisited = new HashSet<>();

            for (int i = 0; i < size; i++) {
                String word = queue.poll();
                for (String next : neighbors(word)) {
                    if (visited.contains(next)) {
                        continue;
                    }
                    parents.computeIfAbsent(next, k -> new ArrayList<>()).add(word);
                    if (next.equals(endWord)) {
                        found = true;
                    }
                    if (levelVisited.add(next)) {
                        queue.add(next);
                    }
                }
            }
            visited.addAll(levelVisited);
        }
        return found;
    }

    private List<String> neighbors(String word) {
        List<String> result = new ArrayList<>();
        char[] chars = word.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char original = chars[i];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == original) {
                    continue;
                }
                chars[i] = c;
                String candidate = new String(chars);
                if (dictionary.contains(candidate)) {
                    result.add(candidate);
                }
            }
            chars[i] = original;
        }
        return result;
    }
}

/** Reconstructs every shortest path by walking the parents map from endWord back to beginWord. */
class PathBuilder {
    private final Map<String, List<String>> parents;
    private final String beginWord;
    private final List<List<String>> paths = new ArrayList<>();

    PathBuilder(Map<String, List<String>> parents, String beginWord) {
        this.parents = parents;
        this.beginWord = beginWord;
    }

    List<List<String>> buildPaths(String endWord) {
        LinkedList<String> current = new LinkedList<>();
        current.addFirst(endWord);
        backtrack(endWord, current);
        return paths;
    }

    private void backtrack(String word, LinkedList<String> current) {
        if (word.equals(beginWord)) {
            paths.add(new ArrayList<>(current));
            return;
        }
        List<String> preds = parents.getOrDefault(word, Collections.emptyList());
        for (String parent : preds) {
            current.addFirst(parent);
            backtrack(parent, current);
            current.removeFirst();
        }
    }
}
