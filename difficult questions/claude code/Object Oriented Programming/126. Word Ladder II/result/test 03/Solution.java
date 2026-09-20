import java.util.*;

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        WordGraph graph = new WordGraph(beginWord, wordList);
        if (!graph.contains(endWord)) {
            return new ArrayList<>();
        }
        LadderFinder finder = new LadderFinder(graph, beginWord, endWord);
        return finder.findAll();
    }
}

/** Dictionary of words with neighbour lookup (words differing by one letter). */
class WordGraph {
    private final Set<String> words;

    WordGraph(String beginWord, List<String> wordList) {
        this.words = new HashSet<>(wordList);
        this.words.remove(beginWord);
    }

    boolean contains(String word) {
        return words.contains(word);
    }

    List<String> neighbors(String word) {
        List<String> result = new ArrayList<>();
        char[] chars = word.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char original = chars[i];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == original) continue;
                chars[i] = c;
                String candidate = new String(chars);
                if (words.contains(candidate)) {
                    result.add(candidate);
                }
            }
            chars[i] = original;
        }
        return result;
    }
}

/** Finds all shortest ladders: layered BFS records parents, then DFS rebuilds paths. */
class LadderFinder {
    private final WordGraph graph;
    private final String beginWord;
    private final String endWord;
    private final Map<String, List<String>> parents = new HashMap<>();

    LadderFinder(WordGraph graph, String beginWord, String endWord) {
        this.graph = graph;
        this.beginWord = beginWord;
        this.endWord = endWord;
    }

    List<List<String>> findAll() {
        List<List<String>> ladders = new ArrayList<>();
        if (!buildParents()) {
            return ladders;
        }
        LinkedList<String> path = new LinkedList<>();
        path.add(endWord);
        collect(endWord, path, ladders);
        return ladders;
    }

    private boolean buildParents() {
        Set<String> visited = new HashSet<>();
        visited.add(beginWord);
        Set<String> level = new HashSet<>();
        level.add(beginWord);

        while (!level.isEmpty()) {
            Map<String, List<String>> nextParents = new HashMap<>();
            for (String word : level) {
                for (String next : graph.neighbors(word)) {
                    if (visited.contains(next)) continue;
                    nextParents.computeIfAbsent(next, k -> new ArrayList<>()).add(word);
                }
            }
            visited.addAll(nextParents.keySet());
            parents.putAll(nextParents);
            if (nextParents.containsKey(endWord)) {
                return true;
            }
            level = nextParents.keySet();
        }
        return false;
    }

    private void collect(String word, LinkedList<String> path, List<List<String>> ladders) {
        if (word.equals(beginWord)) {
            ladders.add(new ArrayList<>(path));
            return;
        }
        for (String parent : parents.getOrDefault(word, Collections.emptyList())) {
            path.addFirst(parent);
            collect(parent, path, ladders);
            path.removeFirst();
        }
    }
}
