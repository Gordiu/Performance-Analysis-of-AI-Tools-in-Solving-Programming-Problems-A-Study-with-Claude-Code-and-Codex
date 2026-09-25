from typing import List, Optional, Tuple


# Definition for a binary tree node (provided by LeetCode).
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


def read_depth_and_value(traversal: str, index: int) -> Tuple[int, int, int]:
    depth = 0
    while index < len(traversal) and traversal[index] == "-":
        depth += 1
        index += 1

    value = 0
    while index < len(traversal) and traversal[index].isdigit():
        value = value * 10 + int(traversal[index])
        index += 1

    return depth, value, index


def recover_tree_from_preorder(traversal: str) -> Optional["TreeNode"]:
    stack: List["TreeNode"] = []
    index = 0

    while index < len(traversal):
        depth, value, index = read_depth_and_value(traversal, index)
        node = TreeNode(value)

        while len(stack) > depth:
            stack.pop()

        if stack:
            parent = stack[-1]
            if parent.left is None:
                parent.left = node
            else:
                parent.right = node

        stack.append(node)

    return stack[0] if stack else None


# Wrapper required by LeetCode; all logic lives in the procedural functions above.
class Solution:
    def recoverFromPreorder(self, traversal: str) -> Optional["TreeNode"]:
        return recover_tree_from_preorder(traversal)
