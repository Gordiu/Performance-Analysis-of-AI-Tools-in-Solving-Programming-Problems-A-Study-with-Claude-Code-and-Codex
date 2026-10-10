from collections import defaultdict
from typing import DefaultDict, List, Set


def build_shortest_path_parents(
    begin_word: str, end_word: str, word_list: List[str]
) -> DefaultDict[str, List[str]]:
    available_words: Set[str] = set(word_list)
    parents: DefaultDict[str, List[str]] = defaultdict(list)

    if end_word not in available_words:
        return parents

    available_words.discard(begin_word)
    current_level = {begin_word}
    alphabet = "abcdefghijklmnopqrstuvwxyz"
    found_end = False

    while current_level and not found_end:
        available_words.difference_update(current_level)
        next_level: Set[str] = set()

        for word in current_level:
            for position in range(len(word)):
                prefix = word[:position]
                suffix = word[position + 1 :]

                for letter in alphabet:
                    if letter == word[position]:
                        continue

                    candidate = prefix + letter + suffix

                    if candidate not in available_words:
                        continue

                    parents[candidate].append(word)
                    next_level.add(candidate)

                    if candidate == end_word:
                        found_end = True

        current_level = next_level

    return parents


def collect_paths(
    word: str,
    begin_word: str,
    parents: DefaultDict[str, List[str]],
    reversed_path: List[str],
    paths: List[List[str]],
) -> None:
    if word == begin_word:
        paths.append(reversed_path[::-1])
        return

    for parent in parents[word]:
        reversed_path.append(parent)
        collect_paths(parent, begin_word, parents, reversed_path, paths)
        reversed_path.pop()


def find_ladders(
    begin_word: str, end_word: str, word_list: List[str]
) -> List[List[str]]:
    parents = build_shortest_path_parents(begin_word, end_word, word_list)

    if end_word not in parents:
        return []

    paths: List[List[str]] = []
    collect_paths(end_word, begin_word, parents, [end_word], paths)
    return paths


class Solution:
    def findLadders(
        self, beginWord: str, endWord: str, wordList: List[str]
    ) -> List[List[str]]:
        return find_ladders(beginWord, endWord, wordList)
