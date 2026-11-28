package org.kelompok2.huffman.modules;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

public class FileCompressor {

    public static void CompressToFile(HashMap<Character, BitSet> lookup,
                                      String savePath,
                                      String originalFile) throws IOException {

        // Pass 1: count characters so the decoder knows when to stop
        int totalChars = 0;
        try (Reader counter = new BufferedReader(new InputStreamReader(
                new FileInputStream(originalFile), StandardCharsets.UTF_8))) {
            while (counter.read() != -1) totalChars++;
        }

        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(savePath)));
             Reader reader = new BufferedReader(new InputStreamReader(
                     new FileInputStream(originalFile), StandardCharsets.UTF_8))) {

            BitWriter writer = new BitWriter(dos);

            // Header: code table
            dos.writeInt(lookup.size());
            for (Map.Entry<Character, BitSet> entry : lookup.entrySet()) {
                char character = entry.getKey();
                BitSet code = entry.getValue();
                int length = NodeParser.charLengths.get(character);

                dos.writeChar(character);
                dos.writeInt(length);

                for (int i = 0; i < length; i++) {
                    writer.writeBit(code.get(i));
                }
                writer.flush(); // pad to byte boundary so the next entry starts clean
            }

            // Number of characters in the original text
            dos.writeInt(totalChars);

            // Body: encoded text
            int value;
            while ((value = reader.read()) != -1) {
                char c = (char) value;
                BitSet code = lookup.get(c);
                int length = NodeParser.charLengths.get(c);
                for (int i = 0; i < length; i++) {
                    writer.writeBit(code.get(i));
                }
            }
            writer.flush(); // pad last byte
            dos.flush();
        }
    }

    public static String DecompressFromFile(String filePath) throws IOException {
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(new FileInputStream(filePath)))) {

            // Header: rebuild the code table as a binary trie
            TrieNode root = new TrieNode();
            int entries = dis.readInt();

            for (int i = 0; i < entries; i++) {
                char c = dis.readChar();
                int length = dis.readInt();
                int bytesNeeded = (length + 7) / 8;

                TrieNode node = root;
                for (int j = 0; j < bytesNeeded; j++) {
                    int value = dis.readUnsignedByte();
                    for (int k = 0; k < 8; k++) {
                        if (j * 8 + k >= length) break;
                        int bit = (value >> (7 - k)) & 1;
                        if (node.child[bit] == null) node.child[bit] = new TrieNode();
                        node = node.child[bit];
                    }
                }
                node.ch = c;
            }

            // Body: walk the trie bit by bit
            int totalChars = dis.readInt();
            BitReader bits = new BitReader(dis);
            StringBuilder result = new StringBuilder(totalChars);

            for (int n = 0; n < totalChars; n++) {
                TrieNode node = root;
                while (node.ch == null) {
                    int bit = bits.readBit();
                    if (bit == -1) throw new EOFException("Unexpected end of compressed data");
                    node = node.child[bit];
                    if (node == null) throw new IOException("Corrupt data: invalid code");
                }
                result.append(node.ch);
            }

            return result.toString();
        }
    }

    private static class TrieNode {
        TrieNode[] child = new TrieNode[2];
        Character ch = null;
    }
}