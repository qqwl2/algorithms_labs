// скорость всегда O(log n). 
// худший случай - дерево Фибоначчи. также O(log n)
// высота идеального случая - (log n), худшего - (1,44 * log n)
// худший случай берется из числа Фибоначчи
// N(h) = N(h - 1) + N(h - 2) + 1 | M = N(h) + 1
// M(h) = M(h - 1) + M(h - 2)
// по формуле Бине при индексе -> +inf, (phi ^ -1) стремится к 0
// F(h) = (phi^k)/sqrt(5)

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

    private Node rotateRight(Node node) {    //было:        стало:
        Node temp = node.left;               //     y             x
        node.left = temp.right;              //    / \           / \
        temp.right = node;                   //   x   C         A   y
        fix(node);                           //  / \               / \
        fix(temp);                           // A   B             B   C
        return temp;
    }

    private Node rotateLeft(Node node) {
        Node y = node.right;
        node.right = y.left;
        y.left = node;
        fix(node);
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