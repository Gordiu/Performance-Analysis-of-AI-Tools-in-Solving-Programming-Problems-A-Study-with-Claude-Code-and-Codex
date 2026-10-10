from collections import defaultdict
from typing import DefaultDict, Dict, List, Set


def find_predecessors(
    begin_word: str, end_word: str, word_list: List[str]
) -> Dict[str, List[str]]:
    """Use level-order BFS to record every edge in a shortest path."""
    unused_words: Set[str] = set(word_list)
    if end_word not in unused_words:
        return {}

    unused_words.discard(begin_word)
    current_level = {begin_word}
    predecessors: DefaultDict[str, List[str]] = defaultdict(list)
    reached_end = False

    while current_level and not reached_end:
        next_level: Set[str] = set()

        for word in current_level:
            letters = list(word)

            for position, original_letter in enumerate(letters):
                for replacement_code in range(ord("a"), ord("z") + 1):
                    replacement = chr(replacement_code)
                    if replacement == original_letter:
                        continue

                    letters[position] = replacement
                    candidate = "".join(letters)

                    if candidate in unused_words:
                        predecessors[candidate].append(word)
                        next_level.add(candidate)

                        if candidate == end_word:
                            reached_end = True

                letters[position] = original_letter

        # Words are removed only after the entire level is processed. This
        # preserves different parents that reach the same word at equal depth.
        unused_words.difference_update(next_level)
        current_level = next_level

    return dict(predecessors) if reached_end else {}


def build_paths(
    word: str,
    begin_word: str,
    predecessors: Dict[str, List[str]],
    reversed_path: List[str],
    paths: List[List[str]],
) -> None:
    """Backtrack through the shortest-path predecessor graph."""
    if word == begin_word:
        paths.append(reversed_path[::-1])
        return

    for previous_word in predecessors[word]:
        reversed_path.append(previous_word)
        build_paths(
            previous_word,
            begin_word,
            predecessors,
            reversed_path,
            paths,
        )
        reversed_path.pop()


def find_ladders(
    begin_word: str, end_word: str, word_list: List[str]
) -> List[List[str]]:
    predecessors = find_predecessors(begin_word, end_word, word_list)
    if end_word not in predecessors:
        return []

    paths: List[List[str]] = []
    build_paths(end_word, begin_word, predecessors, [end_word], paths)
    return paths


class Solution:
    def findLadders(
        self, beginWord: str, endWord: str, wordList: List[str]
    ) -> List[List[str]]:
        return find_ladders(beginWord, endWord, wordList)
