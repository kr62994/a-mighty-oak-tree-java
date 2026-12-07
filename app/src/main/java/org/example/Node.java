package org.example;

public final class Node<T> {
    private final T data;
    private Node<T> parent;
    private Node<T> left;
    private Node<T> right;

    public Node(T data) {
        this.data = data;
    }

    public T getData() {
        return data;
    }

    public Node<T> left() {
        return left;
    }

    public Node<T> right() {
        return right;
    }

    public void set_left(Node<T> child) {
        left = replaceChild(left, child);
    }

    public void set_right(Node<T> child) {
        right = replaceChild(right, child);
    }

    private Node<T> replaceChild(Node<T> currentChild, Node<T> newChild) {
        if (currentChild == newChild) {
            return currentChild;
        }

        if (newChild != null) {
            if (newChild.parent != null) {
                throw new IllegalArgumentException("Child already has a parent");
            }
            for (Node<T> ancestor = this; ancestor != null; ancestor = ancestor.parent) {
                if (ancestor == newChild) {
                    throw new IllegalArgumentException("Child would create a cycle");
                }
            }
        }

        if (currentChild != null) {
            currentChild.parent = null;
        }
        if (newChild != null) {
            newChild.parent = this;
        }
        return newChild;
    }
}
