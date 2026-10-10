from collections import defaultdict, deque
from typing import DefaultDict, Deque, Dict, List, Set


def build_predecessors(
    begin_word: str, end_word: str, words: Set[str]
) -> Dict[str, List[str]]:
    """Build the predecessor graph containing only shortest transformations."""
    queue: Deque[str] = deque([begin_word])
    unvisited = words - {begin_word}
    predecessors: DefaultDict[str, List[str]] = defaultdict(list)
    found_end = False

    while queue and not found_end:
        level_size = len(queue)
        discovered_this_level: Set[str] = set()

        for _ in range(level_size):
            current = queue.popleft()
            letters = list(current)

            for index, original_letter in enumerate(letters):
                for code in range(ord("a"), ord("z") + 1):
                    replacement = chr(code)
                    if replacement == original_letter:
                        continue

                    letters[index] = replacement
                    candidate = "".join(letters)

                    if candidate not in unvisited:
                        continue

                    predecessors[candidate].append(current)

                    if candidate not in discovered_this_level:
                        discovered_this_level.add(candidate)
                        queue.append(candidate)

                    if candidate == end_word:
                        found_end = True

                letters[index] = original_letter

        # Words discovered in the same level stay available until the level ends.
        # This preserves every possible parent of a shortest path.
        unvisited.difference_update(discovered_this_level)

    return dict(predecessors) if found_end else {}


def collect_paths(
    current: str,
    begin_word: str,
    predecessors: Dict[str, List[str]],
    reverse_path: List[str],
    result: List[List[str]],
) -> None:
    """Backtrack through the predecessor graph to emit all shortest paths."""
    if current == begin_word:
        result.append(reverse_path[::-1])
        return

    for previous in predecessors[current]:
        reverse_path.append(previous)
        collect_paths(previous, begin_word, predecessors, reverse_path, result)
        reverse_path.pop()


def find_ladders(
    begin_word: str, end_word: str, word_list: List[str]
) -> List[List[str]]:
    words = set(word_list)
    if end_word not in words:
        return []

    predecessors = build_predecessors(begin_word, end_word, words)
    if not predecessors:
        return []

    result: List[List[str]] = []
    collect_paths(
        end_word,
        begin_word,
        predecessors,
        [end_word],
        result,
    )
    return result


class Solution:
    def findLadders(
        self, beginWord: str, endWord: str, wordList: List[str]
    ) -> List[List[str]]:
        return find_ladders(beginWord, endWord, wordList)
