from typing import List, Optional, Tuple


# Definition for a binary tree node (provided by LeetCode).
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


def parse_node(traversal: str, index: int) -> Tuple[int, int, int]:
    depth = 0
    length = len(traversal)

    while index < length and traversal[index] == "-":
        depth += 1
        index += 1

    value = 0
    while index < length and traversal[index].isdigit():
        value = value * 10 + int(traversal[index])
        index += 1

    return depth, value, index


def recover_tree(traversal: str) -> Optional["TreeNode"]:
    path: List["TreeNode"] = []
    root = None
    index = 0

    while index < len(traversal):
        depth, value, index = parse_node(traversal, index)
        node = TreeNode(value)

        while len(path) > depth:
            path.pop()

        if path:
            parent = path[-1]
            if parent.left is None:
                parent.left = node
            else:
                parent.right = node
        else:
            root = node

        path.append(node)

    return root


class Solution:
    def recoverFromPreorder(self, traversal: str) -> Optional["TreeNode"]:
        return recover_tree(traversal)
