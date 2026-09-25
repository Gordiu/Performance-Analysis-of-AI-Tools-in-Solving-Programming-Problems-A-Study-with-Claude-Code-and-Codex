from typing import List, Optional, Tuple


# Definition for a binary tree node (provided by LeetCode).
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


def count_dashes(traversal: str, index: int) -> Tuple[int, int]:
    depth = 0
    while index < len(traversal) and traversal[index] == "-":
        depth += 1
        index += 1
    return depth, index


def parse_number(traversal: str, index: int) -> Tuple[int, int]:
    value = 0
    while index < len(traversal) and traversal[index].isdigit():
        value = value * 10 + (ord(traversal[index]) - ord("0"))
        index += 1
    return value, index


def link_to_parent(parent: "TreeNode", child: "TreeNode") -> None:
    if parent.left is None:
        parent.left = child
    else:
        parent.right = child


def build_tree(traversal: str) -> Optional["TreeNode"]:
    stack: List["TreeNode"] = []
    index = 0

    while index < len(traversal):
        depth, index = count_dashes(traversal, index)
        value, index = parse_number(traversal, index)
        node = TreeNode(value)

        while len(stack) > depth:
            stack.pop()
        if stack:
            link_to_parent(stack[-1], node)
        stack.append(node)

    return stack[0] if stack else None


# Wrapper required by LeetCode; all logic lives in the procedural functions above.
class Solution:
    def recoverFromPreorder(self, traversal: str) -> Optional["TreeNode"]:
        return build_tree(traversal)
