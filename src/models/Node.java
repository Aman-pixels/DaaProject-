package models;

public class Node implements Comparable<Node> {
    public int frequency;
    public String symbol;
    public Node left, right;

    public Node(String symbol, int frequency) {
        this.symbol = symbol;
        this.frequency = frequency;
    }

    public Node(int frequency, Node left, Node right) {
        this.symbol = "";
        this.frequency = frequency;
        this.left = left;
        this.right = right;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }

    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.frequency, other.frequency);
    }
}
