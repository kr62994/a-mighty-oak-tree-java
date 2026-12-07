package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NodeTest {
    private Squirrel squirrel;
    private Node<Squirrel> root;

    @BeforeEach
    void setUp() {
        squirrel = new Squirrel("Cheeks");
        root = new Node<>(squirrel);
    }

    @Test
    void storesTheGivenSquirrel() {
        assertSame(squirrel, root.getData());
    }

    @Test
    void startsWithoutChildren() {
        assertNull(root.left());
        assertNull(root.right());
    }

    @Test
    void followsBothBranchesFromRootToLeaves() {
        Node<Squirrel> left = new Node<>(new Squirrel("Squeaks"));
        Node<Squirrel> right = new Node<>(new Squirrel("Mr. Fluffy Butt"));
        Node<Squirrel> leaf = new Node<>(new Squirrel("Acorn"));
        root.set_left(left);
        root.set_right(right);
        left.set_right(leaf);

        assertSame(left, root.left());
        assertSame(right, root.right());
        assertSame(leaf, root.left().right());
        assertNull(root.left().right().left());
        assertNull(root.left().right().right());
    }

    @Test
    void replacesAndClearsChildren() {
        Node<Integer> parent = new Node<>(1);
        Node<Integer> original = new Node<>(2);
        Node<Integer> replacement = new Node<>(3);
        parent.set_left(original);
        parent.set_left(replacement);
        parent.set_right(original);
        parent.set_left(null);

        assertNull(parent.left());
        assertEquals(2, parent.right().getData());
        parent.set_right(replacement);
        assertSame(replacement, parent.right());
    }

    @Test
    void allowsSettingTheSameChildInItsCurrentPosition() {
        Node<Squirrel> child = new Node<>(new Squirrel("Squeaks"));
        root.set_left(child);
        root.set_left(child);

        assertSame(child, root.left());
    }

    @Test
    void rejectsSharingAChildAcrossPositions() {
        Node<Squirrel> child = new Node<>(new Squirrel("Squeaks"));
        Node<Squirrel> otherParent = new Node<>(new Squirrel("Acorn"));
        root.set_left(child);

        assertThrows(IllegalArgumentException.class, () -> root.set_right(child));
        assertThrows(IllegalArgumentException.class, () -> otherParent.set_left(child));
        assertSame(child, root.left());
        assertNull(root.right());
        assertNull(otherParent.left());
    }
}

