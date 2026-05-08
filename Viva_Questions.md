# Viva Questions & Answers

**Q1: What is the algorithmic paradigm used in standard Huffman Coding?**
**A1:** It uses the **Greedy Algorithm** paradigm. At each step, it greedily selects the two nodes with the lowest frequencies to merge. This local optimum guarantees a globally optimal, prefix-free binary tree.

**Q2: Why must Huffman codes be "prefix-free"?**
**A2:** A prefix-free code means no codeword is a prefix of any other codeword. This is crucial for unambiguous decoding. When reading a stream of bits, the decoder immediately knows when a code ends without needing separator characters.

**Q3: What data structure is ideal for building the Huffman Tree and why?**
**A3:** A **Min-Heap** (implemented as a Priority Queue in Java). We constantly need to extract the minimum two frequency nodes. A Min-Heap allows extraction in `O(log K)` time, making the total tree build time `O(K log K)`.

**Q4: How does RLE + Huffman improve over standard Huffman?**
**A4:** Standard Huffman only looks at the frequency of individual characters, ignoring their order. If a file has `1000 A's` in a row, Huffman still assigns a bit code to each `A`. RLE compresses the `1000 A's` into `A1000`, drastically reducing the input size before Huffman even begins its statistical compression.

**Q5: What is the limitation of Grouped Huffman (Pair/Triple)?**
**A5:** The Space Complexity. While grouping characters captures linguistic patterns (improving compression), the number of unique symbols (the vocabulary) grows exponentially. Single characters = 256 max. Pairs = 256^2 (65,536). This creates massive overhead for storing the dictionary tree.

**Q6: What is the Time Complexity of Standard Huffman Encoding?**
**A6:** `O(N + K log K)`. `O(N)` to calculate frequencies and encode the string. `O(K log K)` to build the tree, where K is the number of unique characters.

**Q7: Explain Adaptive Huffman Coding.**
**A7:** Traditional Huffman requires two passes over the data (one for frequencies, one to encode). Adaptive Huffman updates the tree dynamically as data is read in a single pass. This is essential for live streaming data where the entire file isn't available upfront.
