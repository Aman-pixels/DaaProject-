package algorithms;

import models.Node;
import java.util.*;

public class GroupedHuffman implements CompressionAlgorithm {
    private int groupSize;
    private Map<String, String> huffmanCodes = new HashMap<>();
    private Node root;

    public GroupedHuffman(int groupSize) {
        this.groupSize = groupSize;
    }

    @Override
    public String compress(String data) {
        if (data == null || data.isEmpty()) return "";
        
        List<String> groups = new ArrayList<>();
        for (int i = 0; i < data.length(); i += groupSize) {
            int end = Math.min(i + groupSize, data.length());
            groups.add(data.substring(i, end));
        }

        Map<String, Integer> freqMap = new HashMap<>();
        for (String g : groups) {
            freqMap.put(g, freqMap.getOrDefault(g, 0) + 1);
        }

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

        StringBuilder sb = new StringBuilder();
        for (String g : groups) {
            sb.append(huffmanCodes.get(g));
        }
        return sb.toString();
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
            // Group size needs to be handled if it's a leaf
            return root.symbol; 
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
        return "Grouped Huffman (Size " + groupSize + ")";
    }

    @Override
    public Map<String, String> getCodes() {
        return huffmanCodes;
    }
}
