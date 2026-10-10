from typing import Dict, List, Set

ALPHABET = "abcdefghijklmnopqrstuvwxyz"


def get_neighbors(word: str, available: Set[str]) -> List[str]:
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


def build_parents(begin_word: str, end_word: str, words: Set[str]) -> Dict[str, List[str]]:
    """Level-order BFS from `begin_word`, recording for each word reached all of
    its predecessors on a shortest path. Stops at the level containing `end_word`."""
    parents: Dict[str, List[str]] = {}
    remaining = set(words)
    remaining.discard(begin_word)
    level = [begin_word]

    while level and end_word not in parents:
        reached: Dict[str, List[str]] = {}
        for word in level:
            for neighbor in get_neighbors(word, remaining):
                if neighbor not in reached:
                    reached[neighbor] = []
                reached[neighbor].append(word)
        # Words are removed only after the whole level is processed, so a word
        # can keep several parents from the same level.
        remaining.difference_update(reached)
        parents.update(reached)
        level = list(reached)

    return parents


def collect_paths(begin_word: str, end_word: str, parents: Dict[str, List[str]]) -> List[List[str]]:
    """Walk backwards from `end_word` to `begin_word` through the parent map,
    building every shortest sequence."""
    paths: List[List[str]] = []
    path = [end_word]

    def backtrack(word: str) -> None:
        if word == begin_word:
            paths.append(path[::-1])
            return
        for parent in parents[word]:
            path.append(parent)
            backtrack(parent)
            path.pop()

    backtrack(end_word)
    return paths


def find_ladders(begin_word: str, end_word: str, word_list: List[str]) -> List[List[str]]:
    words = set(word_list)
    if end_word not in words:
        return []

    parents = build_parents(begin_word, end_word, words)
    if end_word not in parents:
        return []

    return collect_paths(begin_word, end_word, parents)


# LeetCode requires this entry point; all logic lives in the functions above.
class Solution:
    def findLadders(self, beginWord: str, endWord: str, wordList: List[str]) -> List[List[str]]:
        return find_ladders(beginWord, endWord, wordList)


if __name__ == "__main__":
    print(find_ladders("hit", "cog", ["hot", "dot", "dog", "lot", "log", "cog"]))
    print(find_ladders("hit", "cog", ["hot", "dot", "dog", "lot", "log"]))
