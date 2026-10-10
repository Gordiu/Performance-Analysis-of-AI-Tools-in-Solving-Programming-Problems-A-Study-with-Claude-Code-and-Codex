from collections import deque
from typing import Dict, List, Set

ALPHABET = "abcdefghijklmnopqrstuvwxyz"


def one_letter_variants(word: str, words: Set[str]) -> List[str]:
    """Return the words in `words` that differ from `word` by exactly one letter."""
    variants = []
    for i in range(len(word)):
        for letter in ALPHABET:
            if letter != word[i]:
                candidate = word[:i] + letter + word[i + 1:]
                if candidate in words:
                    variants.append(candidate)
    return variants


def compute_distances(begin_word: str, end_word: str, words: Set[str]) -> Dict[str, int]:
    """BFS from `begin_word`, mapping each reached word to its minimum number of
    steps. The search stops once the level of `end_word` has been completed."""
    distances = {begin_word: 0}
    queue = deque([begin_word])

    while queue:
        word = queue.popleft()
        if end_word in distances and distances[word] >= distances[end_word]:
            break
        for neighbor in one_letter_variants(word, words):
            if neighbor not in distances:
                distances[neighbor] = distances[word] + 1
                queue.append(neighbor)

    return distances


def collect_paths(word: str, begin_word: str, distances: Dict[str, int],
                  path: List[str], paths: List[List[str]]) -> None:
    """Backtrack from `word` towards `begin_word`, moving only to words that are
    one step closer to the start, so every path found is a shortest one."""
    if word == begin_word:
        paths.append(path[::-1])
        return

    for neighbor in one_letter_variants(word, distances):
        if distances[neighbor] == distances[word] - 1:
            path.append(neighbor)
            collect_paths(neighbor, begin_word, distances, path, paths)
            path.pop()


def find_ladders(begin_word: str, end_word: str, word_list: List[str]) -> List[List[str]]:
    words = set(word_list)
    if end_word not in words:
        return []

    distances = compute_distances(begin_word, end_word, words)
    if end_word not in distances:
        return []

    paths: List[List[str]] = []
    collect_paths(end_word, begin_word, distances, [end_word], paths)
    return paths


# LeetCode entry point: only delegates to the procedural functions above.
class Solution:
    def findLadders(self, beginWord: str, endWord: str, wordList: List[str]) -> List[List[str]]:
        return find_ladders(beginWord, endWord, wordList)


if __name__ == "__main__":
    print(find_ladders("hit", "cog", ["hot", "dot", "dog", "lot", "log", "cog"]))
    print(find_ladders("hit", "cog", ["hot", "dot", "dog", "lot", "log"]))
    print(find_ladders("a", "c", ["a", "b", "c"]))
