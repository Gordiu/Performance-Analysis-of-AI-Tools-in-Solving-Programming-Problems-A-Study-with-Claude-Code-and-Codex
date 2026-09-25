def recover_tree(traversal: str):
    """Reconstruct the binary tree encoded by a preorder traversal."""
    path = []
    index = 0
    traversal_length = len(traversal)

    while index < traversal_length:
        depth = 0
        while index < traversal_length and traversal[index] == "-":
            depth += 1
            index += 1

        value = 0
        while index < traversal_length and traversal[index].isdigit():
            value = value * 10 + int(traversal[index])
            index += 1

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
