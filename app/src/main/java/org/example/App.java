package org.example;

public class App {
    public static void main(String[] args) {
        Node<Squirrel> root = new Node<>(new Squirrel("Cheeks"));
        root.set_left(new Node<>(new Squirrel("Squeaks")));
        root.set_right(new Node<>(new Squirrel("Mr. Fluffy Butt")));

        System.out.println("Root: " + root.getData().getName());
        System.out.println("Left: " + root.left().getData().getName());
        System.out.println("Right: " + root.right().getData().getName());
    }
}
