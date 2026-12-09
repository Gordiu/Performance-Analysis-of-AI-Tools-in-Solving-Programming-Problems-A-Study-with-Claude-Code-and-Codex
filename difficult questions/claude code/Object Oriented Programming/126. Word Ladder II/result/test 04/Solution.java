import java.util.ArrayList;
import java.util.Collections;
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
        LevelGraph graph = new BreadthFirstExplorer(dictionary).explore(beginWord, endWord);
        if (!graph.reached(endWord)) {
            return new ArrayList<>();
        }
        return new SequenceBuilder(graph).build(beginWord, endWord);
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
        List<String> adjacent = new ArrayList<>();
        char[] letters = word.toCharArray();
        for (int i = 0; i < letters.length; i++) {
            char saved = letters[i];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == saved) {
                    continue;
                }
                letters[i] = c;
                String candidate = new String(letters);
                if (unvisited.contains(candidate)) {
                    adjacent.add(candidate);
                }
            }
            letters[i] = saved;
        }
        return adjacent;
    }
}

class LevelGraph {
    private final Map<String, List<String>> predecessors = new HashMap<>();

    void link(String from, String to) {
        predecessors.computeIfAbsent(to, key -> new ArrayList<>()).add(from);
    }

    List<String> predecessorsOf(String word) {
        return predecessors.getOrDefault(word, Collections.emptyList());
    }

    boolean reached(String word) {
        return predecessors.containsKey(word);
    }
}

class BreadthFirstExplorer {
    private final WordDictionary dictionary;

    BreadthFirstExplorer(WordDictionary dictionary) {
        this.dictionary = dictionary;
    }

    LevelGraph explore(String beginWord, String endWord) {
        LevelGraph graph = new LevelGraph();
        Set<String> frontier = new HashSet<>();
        frontier.add(beginWord);
        dictionary.markVisited(beginWord);
        boolean found = false;

        while (!frontier.isEmpty() && !found) {
            Set<String> next = new HashSet<>();
            for (String word : frontier) {
                for (String adjacent : dictionary.adjacentWords(word)) {
                    graph.link(word, adjacent);
                    next.add(adjacent);
                    if (adjacent.equals(endWord)) {
                        found = true;
                    }
                }
            }
            dictionary.markVisited(next);
            frontier = next;
        }
        return graph;
    }
}

class SequenceBuilder {
    private final LevelGraph graph;
    private final List<List<String>> sequences = new ArrayList<>();
    private final List<String> current = new ArrayList<>();

    SequenceBuilder(LevelGraph graph) {
        this.graph = graph;
    }

    List<List<String>> build(String beginWord, String endWord) {
        current.add(endWord);
        walkBack(endWord, beginWord);
        return sequences;
    }

    private void walkBack(String word, String beginWord) {
        if (word.equals(beginWord)) {
            List<String> sequence = new ArrayList<>(current);
            Collections.reverse(sequence);
            sequences.add(sequence);
            return;
        }
        for (String predecessor : graph.predecessorsOf(word)) {
            current.add(predecessor);
            walkBack(predecessor, beginWord);
            current.remove(current.size() - 1);
        }
    }
}
