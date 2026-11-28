package org.kelompok2.huffman;

import org.kelompok2.huffman.modules.FileCompressor;
import org.kelompok2.huffman.modules.Node;
import org.kelompok2.huffman.modules.NodeParser;
import org.kelompok2.huffman.modules.TextParser;

import java.util.BitSet;
import java.util.HashMap;

public class Test {
    public static void main(String[] args) {
        HashMap<Character, Integer> testMap = new HashMap<>();
        testMap.put('a', 5);
        testMap.put('b', 6);
        testMap.put('c', 3);
        testMap.put('d', 1);
        testMap.put('e', 10);
        testMap.put('f', 2);

//        NodeParser.ParseHashMap(testMap);
//        HashMap<Character, BitSet> lookupTable = NodeParser.getLookupTable();
//        for(Character c : lookupTable.keySet()) {
//            int length = 8; // Fixed length to display trailing zeros
//            StringBuilder sb = new StringBuilder(length);
//            for (int i = 0; i < length; i++) {
//                sb.append(lookupTable.get(c).get(i) ? '1' : '0');
//            }
//            System.out.println(c+" -> "+ sb);
//        }

        try {
//            TextParser.parseTxt("C:\\Users\\Gilland\\Downloads\\myass.txt");
//            NodeParser.ParseHashMap(TextParser.lookup);
//            HashMap<Character, BitSet> lookupTable = NodeParser.getLookupTable();
//            for(Character c : lookupTable.keySet()) {
//                int length = 8; // Fixed length to display trailing zeros
//                StringBuilder sb = new StringBuilder(length);
//                for (int i = 0; i < length; i++) {
//                    sb.append(lookupTable.get(c).get(i) ? '1' : '0');
//                }
//                System.out.println(c+" -> "+ sb);
//            }
//
//            FileCompressor.CompressToFile(lookupTable, "C:\\Users\\Gilland\\Documents\\testing.hme", "C:\\Users\\Gilland\\Downloads\\myass.txt");
            String decompText = FileCompressor.DecompressFromFile("C:\\Users\\Gilland\\Documents\\testing.hme");
            System.out.println(decompText);

            //System.out.println("File saved!");
//            System.out.println(lookupTable.size());
//            for(Character c : lookupTable.keySet()) {
//                int length = 8; // Fixed length to display trailing zeros
//                StringBuilder sb = new StringBuilderyou wa(length);
//                for (int i = 0; i < length; i++) {
//                    sb.append(lookupTable.get(c).get(i) ? '1' : '0');
//                }
//                System.out.println(c+" -> "+ sb);
//            }
        }catch(Exception e) {
            e.printStackTrace();
        }
    }
}
