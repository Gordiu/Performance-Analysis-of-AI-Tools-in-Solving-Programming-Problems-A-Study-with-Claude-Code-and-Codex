from collections import defaultdict, deque
from typing import DefaultDict, Dict, List


def build_shortest_path_parents(
    begin_word: str, end_word: str, word_list: List[str]
) -> Dict[str, List[str]]:
    """Use BFS to record every parent that belongs to a shortest path."""
    unvisited = set(word_list)
    if end_word not in unvisited:
        return {}

    unvisited.discard(begin_word)
    parents: DefaultDict[str, List[str]] = defaultdict(list)
    queue = deque([begin_word])
    alphabet = "abcdefghijklmnopqrstuvwxyz"
    found_end = False

    while queue and not found_end:
        level_size = len(queue)
        discovered_this_level = set()

        for _ in range(level_size):
            word = queue.popleft()

            for index, original_character in enumerate(word):
                prefix = word[:index]
                suffix = word[index + 1 :]

                for character in alphabet:
                    if character == original_character:
                        continue

                    candidate = prefix + character + suffix
                    if candidate not in unvisited:
                        continue

                    parents[candidate].append(word)

                    if candidate not in discovered_this_level:
                        discovered_this_level.add(candidate)
                        queue.append(candidate)

                    if candidate == end_word:
                        found_end = True

        unvisited.difference_update(discovered_this_level)

    return parents if found_end else {}


def collect_paths(
    word: str,
    begin_word: str,
    parents: Dict[str, List[str]],
    reversed_path: List[str],
    result: List[List[str]],
) -> None:
    """Backtrack through the shortest-path DAG created by the BFS."""
    if word == begin_word:
        result.append(reversed_path[::-1])
        return

    for previous_word in parents[word]:
        reversed_path.append(previous_word)
        collect_paths(
            previous_word,
            begin_word,
            parents,
            reversed_path,
            result,
        )
        reversed_path.pop()


def find_ladders(
    begin_word: str, end_word: str, word_list: List[str]
) -> List[List[str]]:
    parents = build_shortest_path_parents(begin_word, end_word, word_list)
    if end_word not in parents:
        return []

    result: List[List[str]] = []
    collect_paths(end_word, begin_word, parents, [end_word], result)
    return result


class Solution:
    def findLadders(
        self, beginWord: str, endWord: str, wordList: List[str]
    ) -> List[List[str]]:
        return find_ladders(beginWord, endWord, wordList)
