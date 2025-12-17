import java.util.*;
import java.io.*;
// HuffmanCode class to handle Huffman encoding and decoding..
// plz decode and find out what the message says <3

public class HuffmanCode {
    private HuffmanNode root;

    // Constructor to build Huffman tree from frequency array
    // reps: array of frequencies where reps[i] is the frequency of character with ASCII value i
    public HuffmanCode(int[] reps) {
        PriorityQueue<HuffmanNode> PrioQ = new PriorityQueue<>();
        for (int a = 0; a < reps.length; a++) {
            if (reps[a] > 0) {
                PrioQ.add(new HuffmanNode((char) a, reps[a]));
            }
        }
        // Combine nodes to build the Huffman tree
        while (PrioQ.size() > 1) {
            HuffmanNode left = PrioQ.poll();
            HuffmanNode right = PrioQ.poll();
            HuffmanNode merged = new HuffmanNode(left, right);
            PrioQ.add(merged);
        }
        // The last remaining node is the root of the Huffman tree
        root = PrioQ.poll();
    }

    // Constructor to build Huffman tree from saved codes
    // input: Scanner to read the character and code pairs from file
    public HuffmanCode(Scanner input) {
        root = new HuffmanNode();
        while (input.hasNextLine()) {
            int character = Integer.parseInt(input.nextLine());
            String code = input.nextLine();
            insertCode(root, character, code);
        }
    }

    // Inserts the Huffman code into the tree
    // node: current node in the Huffman tree
    // value: ASCII value of the character
    // code: Huffman code for the character
    private void insertCode(HuffmanNode node, int value, String code) {
        // Traverse the tree according to the code
        for (char bit : code.toCharArray()) {
            if (bit == '0') {
                if (node.left == null)
                    node.left = new HuffmanNode();
                node = node.left;
            } else {
                if (node.right == null)
                    node.right = new HuffmanNode();
                node = node.right;
            }
        }
        // Assign the character value to the leaf node
        node.value = (char) value;
    }

    // Saves the Huffman tree to the output stream
    // output: PrintStream to write the tree structure and codes to a file
    public void save(PrintStream output) {
        saveHelper(root, output, "");
    }

    // Helper method to write Huffman tree to file
    // node: current node in the Huffman tree
    // output: PrintStream to write the tree structure and codes to a file
    // code: current Huffman code as a string
    private void saveHelper(HuffmanNode node, PrintStream output, String code) {
        if (node.isLeaf()) {
            // Write character and its code to the output
            output.println((int) node.value);
            output.println(code);
        } else {
            // Recursively save left and right subtrees
            saveHelper(node.left, output, code + "0");
            saveHelper(node.right, output, code + "1");
        }
    }

    // Translates encoded bits to the original message
    // input: BitInputStream to read the encoded bits
    // output: PrintStream to write the decoded characters
    public void translate(BitInPutStream input, PrintStream output) {
        HuffmanNode node = root;
        while (input.hasNextBit()) {
            node = input.nextBit() == 0 ? node.left : node.right;
            if (node.isLeaf()) {
                output.write(node.value);
                node = root;
            }
        }
    }

    // Inner class to represent a node in the Huffman tree
    private static class HuffmanNode implements Comparable<HuffmanNode> {
        private char value; 
        private int reps; 
        private HuffmanNode left, right; 

        HuffmanNode() {
        }

        // Constructor for leaf nodes
        // value: character value
        // reps: frequency of the character
        HuffmanNode(char value, int reps) {
            this.value = value;
            this.reps = reps;
        }

        // Constructor for internal nodes
        // left: left child node
        // right: right child node
        HuffmanNode(HuffmanNode left, HuffmanNode right) {
            this.left = left;
            this.right = right;
            this.reps = left.reps + right.reps;
        }

        // Check if the node is a leaf node
        // Returns true if the node has no children
        boolean isLeaf() {
            return left == null && right == null;
        }

        // Compare nodes based on frequency
        // other: the other HuffmanNode to compare to
        // Returns negative, zero, or positive based on frequency comparison
        @Override
        public int compareTo(HuffmanNode other) {
            return this.reps - other.reps;
        }
    }
}
