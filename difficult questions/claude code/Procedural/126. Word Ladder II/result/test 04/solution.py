from typing import Dict, List

ALPHABET = "abcdefghijklmnopqrstuvwxyz"


def get_neighbors(word: str, available: set) -> List[str]:
    """Return every word in `available` that differs from `word` by one letter."""
    neighbors = []
    for i in range(len(word)):
        prefix, original, suffix = word[:i], word[i], word[i + 1:]
        for letter in ALPHABET:
            if letter == original:
                continue
            candidate = prefix + letter + suffix
            if candidate in available:
                neighbors.append(candidate)
    return neighbors


def build_parents(begin_word: str, end_word: str, words: set) -> Dict[str, List[str]]:
    """Level-by-level BFS from begin_word recording, for each reached word,
    all of its predecessors on shortest paths. Stops at the level that
    reaches end_word."""
    parents: Dict[str, List[str]] = {}
    remaining = set(words)
    remaining.discard(begin_word)
    level = [begin_word]

    while level and end_word not in parents:
        next_level: Dict[str, List[str]] = {}
        for word in level:
            for neighbor in get_neighbors(word, remaining):
                if neighbor not in next_level:
                    next_level[neighbor] = []
                next_level[neighbor].append(word)
        # Words are only removed after the whole level is processed, so that
        # a word can keep several parents from the same level.
        for word in next_level:
            remaining.discard(word)
        parents.update(next_level)
        level = list(next_level)

    return parents


def collect_paths(begin_word: str, end_word: str, parents: Dict[str, List[str]]) -> List[List[str]]:
    """Walk the parent map backwards from end_word to begin_word, producing
    every shortest sequence."""
    paths: List[List[str]] = []
    if end_word not in parents:
        return paths

    path = [end_word]
    # Each stack entry is (word, index of the next parent to try).
    stack = [(end_word, 0)]
    while stack:
        word, index = stack.pop()
        if word == begin_word:
            paths.append(path[::-1])
            path.pop()
            continue
        word_parents = parents[word]
        if index < len(word_parents):
            stack.append((word, index + 1))
            parent = word_parents[index]
            path.append(parent)
            stack.append((parent, 0))
        else:
            path.pop()

    return paths


def find_ladders(begin_word: str, end_word: str, word_list: List[str]) -> List[List[str]]:
    words = set(word_list)
    if end_word not in words:
        return []
    parents = build_parents(begin_word, end_word, words)
    return collect_paths(begin_word, end_word, parents)


# LeetCode entry point: only delegates to the procedural functions above.
class Solution:
    def findLadders(self, beginWord: str, endWord: str, wordList: List[str]) -> List[List[str]]:
        return find_ladders(beginWord, endWord, wordList)
