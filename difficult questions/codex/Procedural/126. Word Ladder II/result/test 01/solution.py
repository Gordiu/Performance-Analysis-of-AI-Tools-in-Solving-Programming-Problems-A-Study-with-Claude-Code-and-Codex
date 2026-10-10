from collections import defaultdict
from typing import DefaultDict, Dict, List, Set


ALPHABET = "abcdefghijklmnopqrstuvwxyz"


def build_shortest_predecessors(
    begin_word: str, end_word: str, word_list: List[str]
) -> Dict[str, List[str]]:
    """Use level-order BFS to record every predecessor on a shortest path."""
    remaining = set(word_list)

    if end_word not in remaining:
        return {}

    remaining.discard(begin_word)
    current_level: Set[str] = {begin_word}
    predecessors: DefaultDict[str, List[str]] = defaultdict(list)
    found_end = False

    while current_level and not found_end:
        next_level: Set[str] = set()

        for word in current_level:
            letters = list(word)

            for index, original_letter in enumerate(letters):
                for replacement in ALPHABET:
                    if replacement == original_letter:
                        continue

                    letters[index] = replacement
                    candidate = "".join(letters)

                    if candidate in remaining:
                        predecessors[candidate].append(word)
                        next_level.add(candidate)

                        if candidate == end_word:
                            found_end = True

                letters[index] = original_letter

        # Delay removal until the entire level has been processed. This lets a
        # word retain all predecessors that reach it at the same minimum depth.
        remaining.difference_update(next_level)
        current_level = next_level

    if not found_end:
        return {}

    return dict(predecessors)


def reconstruct_paths(
    begin_word: str,
    end_word: str,
    predecessors: Dict[str, List[str]],
) -> List[List[str]]:
    """Reconstruct all shortest paths by walking backwards from the target."""
    paths: List[List[str]] = []
    stack = [(end_word, [end_word])]

    while stack:
        word, reversed_path = stack.pop()

        if word == begin_word:
            paths.append(reversed_path[::-1])
            continue

        for previous_word in predecessors.get(word, []):
            stack.append((previous_word, reversed_path + [previous_word]))

    return paths


def find_ladders(
    begin_word: str, end_word: str, word_list: List[str]
) -> List[List[str]]:
    predecessors = build_shortest_predecessors(
        begin_word, end_word, word_list
    )

    if not predecessors:
        return []

    return reconstruct_paths(begin_word, end_word, predecessors)


# LeetCode requires this class and method signature. The algorithm itself is
# implemented by the procedural functions above.
class Solution:
    def findLadders(
        self, beginWord: str, endWord: str, wordList: List[str]
    ) -> List[List[str]]:
        return find_ladders(beginWord, endWord, wordList)
