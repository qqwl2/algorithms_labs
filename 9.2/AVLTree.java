public class AVLTree {
    private static class Node {
        int key, height = 1;
        Node left, right;

        Node(int key) {
            this.key = key;
        }
    }

    private Node root;

    public void insert(int x) {
        root = insert(root, x);
    }

    public void delete(int x) {
        root = delete(root, x);
    }

    public boolean has(int x) {
        Node node = root;
        while (node != null && node.key != x)
            node = x < node.key ? node.left : node.right;
        return node != null;
    }

    public Integer next(int x) {
        Node node = root;
        Integer best = null;
        while (node != null) {
            if (node.key > x) {
                best = node.key;
                node = node.left;
            } else
                node = node.right;
        }
        return best;
    }

    public Integer prev(int x) {
        Node node = root;
        Integer best = null;
        while (node != null) {
            if (node.key < x) {
                best = node.key;
                node = node.right;
            } else
                node = node.left;
        }
        return best;
    }

    private int h(Node node) {
        return node == null ? 0 : node.height;
    }

    private void fix(Node node) {
        int left = h(node.left), right = h(node.right);
        node.height = (left > right ? left : right) + 1;
    }

    private Node rotateRight(Node y) { //было:        стало:
        Node x = y.left;               //     y             x
        y.left = x.right;              //    / \           / \
        x.right = y;                   //   x   C         A   y
        fix(y);                        //  / \               / \
        fix(x);                        // A   B             B   C
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        fix(x);
        fix(y);
        return y;
    }

    private Node balance(Node node) {
        fix(node);
        int b = h(node.left) - h(node.right);
        if (b > 1) {
            if (h(node.left.left) < h(node.left.right))
                node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (b < -1) {
            if (h(node.right.right) < h(node.right.left))
                node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }
    // пример балансировки при b > 1, L < R
    //       y            y            z
    //      / \          / \          / \
    //     x   C        z   C        x   y
    //    / \          / \          / \ / \
    //   A   z        x   D        A  B D  C
    //      / \      / \
    //     B   D    A   B
 
    private Node insert(Node node, int x) {
        if (node == null)
            return new Node(x);
        if (x < node.key)
            node.left = insert(node.left, x);
        else if (x > node.key)
            node.right = insert(node.right, x);
        else
            return node;
        return balance(node);
    }

    private Node delete(Node node, int x) {
        if (node == null)
            return null;
        if (x < node.key)
            node.left = delete(node.left, x);
        else if (x > node.key)
            node.right = delete(node.right, x);
        else {
            if (node.left == null)
                return node.right;
            if (node.right == null)
                return node.left;
            Node m = node.right;
            while (m.left != null)
                m = m.left;
            node.key = m.key;
            node.right = delete(node.right, node.key);
        }
        return balance(node);
    }
}