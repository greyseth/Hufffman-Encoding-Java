package org.kelompok2.huffman.modules;

public class Node {
    public Node leftNode;
    public Node rightNode;
    public Node parentNode;
    public boolean isChar = false;

    public char character;
    public int count;

    public Node(char character, int count) {
        this.isChar = true;
        this.character = character;
        this.count = count;
    }

    public Node(Node leftNode, Node rightNode, int count) {
        this.leftNode = leftNode;
        this.rightNode = rightNode;
        this.count = count;
    }

    public Node traverse(int direction) {
        return direction > 0 ? rightNode : leftNode;
    }

    public String getCode() {
        StringBuilder route = new StringBuilder();
        Node curNode = this;
        while(curNode.parentNode != null) {
            // check if on left or right
            route.append(curNode.parentNode.leftNode == curNode ? "0" : "1");
            curNode = curNode.parentNode;
        }

        return route.reverse().toString();
    }

    public Node getLeftNode() {
        return leftNode;
    }

    public void setLeftNode(Node leftNode) {
        this.leftNode = leftNode;
    }

    public Node getRightNode() {
        return rightNode;
    }

    public void setRightNode(Node rightNode) {
        this.rightNode = rightNode;
    }

    public boolean isChar() {
        return isChar;
    }

    public void setChar(boolean aChar) {
        isChar = aChar;
    }

    public char getCharacter() {
        return character;
    }

    public void setCharacter(char character) {
        this.character = character;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
