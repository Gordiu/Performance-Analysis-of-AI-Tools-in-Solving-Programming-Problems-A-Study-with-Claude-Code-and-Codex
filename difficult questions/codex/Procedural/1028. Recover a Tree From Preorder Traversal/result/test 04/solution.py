from typing import Optional


# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


class Solution:
    def recoverFromPreorder(self, traversal: str) -> Optional[TreeNode]:
        stack = []
        index = 0
        length = len(traversal)

        while index < length:
            depth = 0
            while index < length and traversal[index] == "-":
                depth += 1
                index += 1

            value = 0
            while index < length and traversal[index].isdigit():
                value = value * 10 + int(traversal[index])
                index += 1

            node = TreeNode(value)

            # Mantem na pilha somente o caminho ate o pai do novo no.
            while len(stack) > depth:
                stack.pop()

            if stack:
                parent = stack[-1]
                if parent.left is None:
                    parent.left = node
                else:
                    parent.right = node

            stack.append(node)

        return stack[0]
