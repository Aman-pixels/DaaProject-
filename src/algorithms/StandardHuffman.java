package algorithms;

import models.Node;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class StandardHuffman implements CompressionAlgorithm {
    private Map<String, String> huffmanCodes = new HashMap<>();
    private Node root;

    @Override
    public String compress(String data) {
        if (data == null || data.isEmpty()) return "";
        
        Map<String, Integer> freqMap = new HashMap<>();
        for (char c : data.toCharArray()) {
            freqMap.put(String.valueOf(c), freqMap.getOrDefault(String.valueOf(c), 0) + 1);
        }

        buildTree(freqMap);

        StringBuilder sb = new StringBuilder();
        for (char c : data.toCharArray()) {
            sb.append(huffmanCodes.get(String.valueOf(c)));
        }
        return sb.toString();
    }

    protected void buildTree(Map<String, Integer> freqMap) {
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (Map.Entry<String, Integer> entry : freqMap.entrySet()) {
            pq.add(new Node(entry.getKey(), entry.getValue()));
        }

        while (pq.size() > 1) {
            Node left = pq.poll();
            Node right = pq.poll();
            pq.add(new Node(left.frequency + right.frequency, left, right));
        }

        root = pq.poll();
        huffmanCodes.clear();
        if (root != null) {
            if (root.isLeaf()) {
                huffmanCodes.put(root.symbol, "0");
            } else {
                generateCodes(root, "");
            }
        }
    }

    private void generateCodes(Node node, String code) {
        if (node == null) return;
        if (node.isLeaf()) {
            huffmanCodes.put(node.symbol, code);
        }
        generateCodes(node.left, code + "0");
        generateCodes(node.right, code + "1");
    }

    @Override
    public String decompress(String compressedData) {
        if (root == null || compressedData.isEmpty()) return "";
        StringBuilder decoded = new StringBuilder();
        Node current = root;

        if (root.isLeaf()) {
            for (int i = 0; i < compressedData.length(); i++) {
                decoded.append(root.symbol);
            }
            return decoded.toString();
        }

        for (char bit : compressedData.toCharArray()) {
            if (bit == '0') {
                current = current.left;
            } else {
                current = current.right;
            }
            if (current.isLeaf()) {
                decoded.append(current.symbol);
                current = root;
            }
        }
        return decoded.toString();
    }

    @Override
    public String getName() {
        return "Standard Huffman";
    }

    @Override
    public Map<String, String> getCodes() {
        return huffmanCodes;
    }
}
