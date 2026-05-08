# DAA Project Report
## Enhanced Adaptive Huffman Compression System

### 1. Introduction
Data compression is a fundamental concept in computer science aimed at reducing the size of data to save storage space and transmission time. This project explores the **Huffman Coding Algorithm** (a Greedy approach) and augments it with multiple enhancements such as Adaptive Tracking, Run-Length Encoding (RLE), and Block Grouping.

### 2. Algorithms Explored

#### 2.1 Standard Huffman Algorithm
**Theory:** Huffman coding uses variable-length codes. Characters that appear more frequently are assigned shorter codes. It relies on a Min-Heap (Priority Queue) to build a binary tree from the bottom up.
**DAA Concept:** Greedy Algorithm. Locally optimal choices (combining the two lowest frequency nodes) lead to a globally optimal prefix-free tree.

#### 2.2 Run-Length Encoding (RLE) + Huffman
**Theory:** RLE compresses consecutive identical characters (e.g., `AAAAB` -> `A4B1`). By applying RLE *before* Huffman, we drastically alter the frequency distribution, usually increasing compression on highly redundant files (like images or specific datasets).
**Why it's better:** Fuses a linear `O(N)` sequence compression with a statistical `O(N log N)` entropy compression.

#### 2.3 Grouped Huffman (N-gram compression)
**Theory:** Instead of building a tree for individual characters (`A`, `B`, `C`), Grouped Huffman builds a tree for sequences (`AB`, `BC`).
**DAA Concept:** This exploits conditional probabilities in natural languages (e.g., in English, 'T' is often followed by 'H'). It achieves theoretical entropy limits much closer to Shannon's bound.

#### 2.4 Block-Based Adaptive Huffman
**Theory:** Traditional Huffman requires reading the file twice (once for frequencies, once to encode). Adaptive Huffman updates the tree on the fly. This project implements a block-based approach where the tree is regenerated every `B` bytes.
**Benefit:** Excellent for streaming data where the frequency distribution shifts over time.

### 3. Compression Comparison
| Algorithm | Best Use Case | Time Complexity | Overhead |
|-----------|---------------|-----------------|----------|
| UTF-8 (Base) | Normal Text | `O(1)` | None |
| Standard Huffman | Standard Files | `O(N + K log K)` | Dictionary required |
| RLE + Huffman | Highly Redundant Data | `O(N)` | Very Low |
| Adaptive Huffman | Streaming Data | `O(N + Blocks*KlogK)` | Frequent Tree Rebuilds |
| Grouped Huffman | Natural Language Text | `O(N/G + U log U)` | Huge Dictionary Overhead |

### 4. Software Architecture
The system is built in **Java** utilizing **Swing** for a responsive, multithreaded graphical user interface. The backend uses the Strategy Pattern via the `CompressionAlgorithm` interface, ensuring modularity and High Cohesion.

### 5. Conclusion
This project successfully demonstrates the trade-offs in algorithm design. While standard Huffman is optimal for standalone characters, combining algorithms (RLE + Huffman) or modifying the atomic unit (Grouped Huffman) yields dramatically different time-space complexities and compression ratios depending on the nature of the input dataset.
