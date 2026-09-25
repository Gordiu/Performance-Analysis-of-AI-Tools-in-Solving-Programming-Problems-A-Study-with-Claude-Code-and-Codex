from typing import List, Optional, Tuple


# Definition for a binary tree node (provided by LeetCode).
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


def parse_tokens(traversal: str) -> List[Tuple[int, int]]:
    tokens: List[Tuple[int, int]] = []
    index = 0
    length = len(traversal)

    while index < length:
        depth = 0
        while index < length and traversal[index] == "-":
            depth += 1
            index += 1

        start = index
        while index < length and traversal[index] != "-":
            index += 1

        tokens.append((depth, int(traversal[start:index])))

    return tokens


def build_tree(tokens: List[Tuple[int, int]]) -> Optional["TreeNode"]:
    stack: List["TreeNode"] = []

    for depth, value in tokens:
        node = TreeNode(value)
        del stack[depth:]

        if stack:
            parent = stack[-1]
            if parent.left is None:
                parent.left = node
            else:
                parent.right = node

        stack.append(node)

    return stack[0] if stack else None


def recover_from_preorder(traversal: str) -> Optional["TreeNode"]:
    return build_tree(parse_tokens(traversal))


# LeetCode entry point: delegates to the procedural functions above.
class Solution:
    def recoverFromPreorder(self, traversal: str) -> Optional["TreeNode"]:
        return recover_from_preorder(traversal)
