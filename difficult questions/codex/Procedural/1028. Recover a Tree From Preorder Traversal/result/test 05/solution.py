# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right


def recover_tree(traversal):
    path = []
    position = 0
    size = len(traversal)

    while position < size:
        depth = 0
        while position < size and traversal[position] == "-":
            depth += 1
            position += 1

        value = 0
        while position < size and traversal[position].isdigit():
            value = value * 10 + ord(traversal[position]) - ord("0")
            position += 1

        node = TreeNode(value)

        while len(path) > depth:
            path.pop()

        if path:
            parent = path[-1]
            if parent.left is None:
                parent.left = node
            else:
                parent.right = node

        path.append(node)

    return path[0]


class Solution:
    def recoverFromPreorder(self, traversal: str):
        return recover_tree(traversal)
