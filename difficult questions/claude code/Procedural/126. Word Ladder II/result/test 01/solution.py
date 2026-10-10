from typing import Dict, List, Set

ALPHABET = "abcdefghijklmnopqrstuvwxyz"


def get_neighbors(word: str, available: Set[str]) -> List[str]:
    """Return every word in `available` that differs from `word` by one letter."""
    neighbors = []
    for i in range(len(word)):
        prefix, suffix = word[:i], word[i + 1:]
        for letter in ALPHABET:
            if letter == word[i]:
                continue
            candidate = prefix + letter + suffix
            if candidate in available:
                neighbors.append(candidate)
    return neighbors


def build_parents(begin_word: str, end_word: str, words: Set[str]) -> Dict[str, List[str]]:
    """Level-order BFS from `begin_word`, recording for each word all of its
    predecessors on shortest paths. Stops at the level where `end_word` appears."""
    parents: Dict[str, List[str]] = {}
    remaining = set(words)
    remaining.discard(begin_word)
    level = [begin_word]
    found = False

    while level and not found:
        next_level: Set[str] = set()
        for word in level:
            for neighbor in get_neighbors(word, remaining):
                if neighbor not in next_level:
                    next_level.add(neighbor)
                    parents[neighbor] = []
                parents[neighbor].append(word)
                if neighbor == end_word:
                    found = True
        # Words are removed only after the whole level is processed, so a word
        # can keep several parents from the same level.
        remaining -= next_level
        level = list(next_level)

    return parents if found else {}


def collect_paths(begin_word: str, end_word: str, parents: Dict[str, List[str]]) -> List[List[str]]:
    """Walk backwards from `end_word` to `begin_word` through the parents map,
    so only branches that actually reach the target are explored."""
    paths: List[List[str]] = []
    stack = [(end_word, [end_word])]

    while stack:
        word, path = stack.pop()
        if word == begin_word:
            paths.append(path[::-1])
            continue
        for parent in parents.get(word, []):
            stack.append((parent, path + [parent]))

    return paths


def find_ladders(begin_word: str, end_word: str, word_list: List[str]) -> List[List[str]]:
    words = set(word_list)
    if end_word not in words:
        return []

    parents = build_parents(begin_word, end_word, words)
    if not parents:
        return []

    return collect_paths(begin_word, end_word, parents)


# LeetCode requires this entry point; all the logic lives in the functions above.
class Solution:
    def findLadders(self, beginWord: str, endWord: str, wordList: List[str]) -> List[List[str]]:
        return find_ladders(beginWord, endWord, wordList)


if __name__ == "__main__":
    print(find_ladders("hit", "cog", ["hot", "dot", "dog", "lot", "log", "cog"]))
    print(find_ladders("hit", "cog", ["hot", "dot", "dog", "lot", "log"]))
