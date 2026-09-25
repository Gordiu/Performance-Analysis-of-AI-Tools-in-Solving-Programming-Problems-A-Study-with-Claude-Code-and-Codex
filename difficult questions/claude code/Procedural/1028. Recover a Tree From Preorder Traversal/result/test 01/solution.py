from typing import List, Optional


# Definition for a binary tree node (provided by LeetCode).
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


def read_depth(traversal: str, index: int) -> int:
    depth = 0
    while index + depth < len(traversal) and traversal[index + depth] == "-":
        depth += 1
    return depth


def read_value(traversal: str, index: int) -> (int, int):
    value = 0
    while index < len(traversal) and traversal[index].isdigit():
        value = value * 10 + int(traversal[index])
        index += 1
    return value, index


def attach_child(parent: "TreeNode", child: "TreeNode") -> None:
    if parent.left is None:
        parent.left = child
    else:
        parent.right = child


def recover_from_preorder(traversal: str) -> Optional["TreeNode"]:
    path: List["TreeNode"] = []
    index = 0

    while index < len(traversal):
        depth = read_depth(traversal, index)
        index += depth
        value, index = read_value(traversal, index)

        node = TreeNode(value)
        while len(path) > depth:
            path.pop()
        if path:
            attach_child(path[-1], node)
        path.append(node)

    return path[0] if path else None


# Wrapper required by LeetCode; all logic lives in the procedural functions above.
class Solution:
    def recoverFromPreorder(self, traversal: str) -> Optional["TreeNode"]:
        return recover_from_preorder(traversal)
