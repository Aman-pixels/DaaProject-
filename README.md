# Enhanced Adaptive Huffman Compression System with Hybrid Encoding Optimization

## Mini-Project for Design and Analysis of Algorithms (DAA)

### Overview
This project implements an advanced version of Huffman Coding with modern optimization techniques. It serves as a comprehensive study of greedy algorithms, tree data structures, and compression methodologies.

### Features Implemented
1. **Traditional Huffman Coding:** Standard greedy algorithm based compression using Min Heaps.
2. **Adaptive Frequency Updating:** Block-based frequency updates mimicking dynamic environments.
3. **Hybrid Run-Length Encoding (RLE):** Pre-processing data with RLE to maximize Huffman efficiency on redundant data streams.
4. **Optimized Huffman Grouping:** Processes character pairs or triples to exploit patterns in larger blocks (Pair and Triple grouping).
5. **Modern Dark Theme UI:** Java Swing based user interface displaying real-time metrics, execution times, and compression ratios.

### Complexity Analysis

#### 1. Traditional Huffman
* **Time Complexity:** 
  * Character Frequency Analysis: `O(N)` where N is length of string.
  * Tree Construction: `O(K log K)` where K is the number of unique characters.
  * Encoding/Decoding: `O(N)`
* **Space Complexity:** `O(K)` for the priority queue and frequency map.

#### 2. Adaptive/Block Huffman
* **Time Complexity:** `O(N + (N/B) * K log K)` where B is the block size. Rebuilds tree periodically.
* **Space Complexity:** `O(K)` per block memory overhead.

#### 3. RLE + Huffman
* **Time Complexity:** RLE takes `O(N)`. Subsequent Huffman takes `O(M + K log K)` where M is the length of RLE string.
* **Space Complexity:** `O(M + K)` where M is the space to store the compressed string.

#### 4. Grouped Huffman (Pair/Triple)
* **Time Complexity:** `O(N + U log U)` where U is the number of unique grouped symbols (pairs or triples).
* **Space Complexity:** `O(U)` for mapping combinations. Grouped Huffman increases spatial complexity significantly depending on vocabulary diversity.

### How to Run
1. Ensure you have Java 8+ installed.
2. Compile the files:
   ```bash
   javac src/Main.java -d out/
   ```
3. Run the application:
   ```bash
   java -cp out Main
   ```

### UI Capabilities
- **Upload File:** Select any text file for compression.
- **Algorithm Selector:** Compare all 5 implemented variations.
- **Compression Stats:** View Bit compression percentage, original size, and execution speed in milliseconds.
- **Log Panel:** Inspect the generated Huffman dictionaries and symbol mapping.
