from typing import Dict, List, Set

ALPHABET = "abcdefghijklmnopqrstuvwxyz"


def get_neighbors(word: str, available: Set[str]) -> List[str]:
    """Return every word in `available` that differs from `word` by one letter."""
    neighbors = []
    for i in range(len(word)):
        prefix = word[:i]
        suffix = word[i + 1:]
        for letter in ALPHABET:
            if letter == word[i]:
                continue
            candidate = prefix + letter + suffix
            if candidate in available:
                neighbors.append(candidate)
    return neighbors


def build_parents(begin_word: str, end_word: str, words: Set[str]) -> Dict[str, List[str]]:
    """Level-order BFS from `begin_word`, recording for each word reached all of
    its predecessors on a shortest path. Stops at the level containing `end_word`."""
    parents: Dict[str, List[str]] = {}
    remaining = set(words)
    remaining.discard(begin_word)
    current_level = [begin_word]
    found = False

    while current_level and not found:
        next_level_parents: Dict[str, List[str]] = {}
        for word in current_level:
            for neighbor in get_neighbors(word, remaining):
                if neighbor not in next_level_parents:
                    next_level_parents[neighbor] = []
                next_level_parents[neighbor].append(word)
                if neighbor == end_word:
                    found = True

        # Words are removed only after the whole level is processed, so a word
        # can keep several parents from the same level.
        for word in next_level_parents:
            remaining.discard(word)
        parents.update(next_level_parents)
        current_level = list(next_level_parents)

    return parents if found else {}


def build_paths(begin_word: str, end_word: str, parents: Dict[str, List[str]]) -> List[List[str]]:
    """Walk the parent links backwards from `end_word` to `begin_word`,
    collecting every shortest sequence."""
    paths: List[List[str]] = []
    path = [end_word]
    # Each stack entry is (word, index of the next parent of that word to visit).
    stack = [[end_word, 0]]

    while stack:
        word, index = stack[-1]
        if word == begin_word:
            paths.append(path[::-1])
            stack.pop()
            path.pop()
            continue

        word_parents = parents.get(word, [])
        if index == len(word_parents):
            stack.pop()
            path.pop()
            continue

        stack[-1][1] += 1
        parent = word_parents[index]
        stack.append([parent, 0])
        path.append(parent)

    return paths


def find_ladders(begin_word: str, end_word: str, word_list: List[str]) -> List[List[str]]:
    words = set(word_list)
    if end_word not in words:
        return []

    parents = build_parents(begin_word, end_word, words)
    if not parents:
        return []

    return build_paths(begin_word, end_word, parents)


# LeetCode entry point: only delegates to the procedural functions above.
class Solution:
    def findLadders(self, beginWord: str, endWord: str, wordList: List[str]) -> List[List[str]]:
        return find_ladders(beginWord, endWord, wordList)


if __name__ == "__main__":
    print(find_ladders("hit", "cog", ["hot", "dot", "dog", "lot", "log", "cog"]))
    print(find_ladders("hit", "cog", ["hot", "dot", "dog", "lot", "log"]))
