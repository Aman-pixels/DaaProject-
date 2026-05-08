package algorithms;

import java.util.Map;

public class RLEHuffman implements CompressionAlgorithm {
    private StandardHuffman huffman = new StandardHuffman();
    private String lastRLEOutput;

    @Override
    public String compress(String data) {
        if (data == null || data.isEmpty()) return "";
        
        // Step 1: Apply RLE
        StringBuilder rle = new StringBuilder();
        int count = 1;
        for (int i = 1; i <= data.length(); i++) {
            if (i < data.length() && data.charAt(i) == data.charAt(i - 1)) {
                count++;
            } else {
                rle.append(data.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        
        lastRLEOutput = rle.toString();
        
        // Step 2: Apply Huffman to RLE Output
        return huffman.compress(lastRLEOutput);
    }

    @Override
    public String decompress(String compressedData) {
        // Step 1: Decompress Huffman
        String rle = huffman.decompress(compressedData);
        if (rle.isEmpty() && lastRLEOutput != null) {
             rle = lastRLEOutput; // Fallback if internal tree was lost
        }
        
        // Step 2: Decompress RLE
        StringBuilder decoded = new StringBuilder();
        for (int i = 0; i < rle.length(); i++) {
            char c = rle.charAt(i);
            i++;
            int count = 0;
            while (i < rle.length() && Character.isDigit(rle.charAt(i))) {
                count = count * 10 + (rle.charAt(i) - '0');
                i++;
            }
            i--; // adjust index
            
            for (int j = 0; j < count; j++) {
                decoded.append(c);
            }
        }
        return decoded.toString();
    }

    @Override
    public String getName() {
        return "RLE + Huffman Hybrid";
    }

    @Override
    public Map<String, String> getCodes() {
        return huffman.getCodes();
    }
}
