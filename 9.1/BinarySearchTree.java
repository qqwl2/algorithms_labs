// дерево, которое боится стать бамбуком
// скорость в лучшем случае - O(log n), если курит бамбук - O(n)
public class BinarySearchTree {
    private static class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
        }
    }

    private Node root;

    public void insert(int value) {
        root = insert(root, value);
    }

    public void delete(int value) {
        root = delete(root, value);
    }

    public boolean has(int value) {
        Node node = root;
        while (node != null) {
            if (value == node.key)
                return true;
            node = value < node.key ? node.left : node.right;
        }
        return false;
    }

    public Integer next(int value) {
        Node node = root;
        Integer best = null;
        while (node != null) {
            if (node.key > value) {
                best = node.key;
                node = node.left;
            } else {
                node = node.right;
            }
        }
        return best;
    }

    public Integer prev(int value) {
        Node node = root;
        Integer best = null;
        while (node != null) {
            if (node.key < value) {
                best = node.key;
                node = node.right;
            } else {
                node = node.left;
            }
        }
        return best;
    }

    private Node insert(Node node, int value) {
        if (node == null)
            return new Node(value);
        if (value < node.key)
            node.left = insert(node.left, value);
        else if (value > node.key)
            node.right = insert(node.right, value);
        return node;
    }

    private Node delete(Node node, int value) {
        if (node == null)
            return null;
        if (value < node.key) {
            node.left = delete(node.left, value);
        } else if (value > node.key) {
            node.right = delete(node.right, value);
        } else {
            if (node.left == null)
                return node.right;
            if (node.right == null)
                return node.left;
            Node min = node.right;
            while (min.left != null)
                min = min.left;
            node.key = min.key;
            node.right = delete(node.right, node.key);
        }
        return node;
    }
}
// пример дерева:
//    5            1
//   / \            \
//  3   7     или    2 
//   \   \            \
//    4   8            3
