package org.kelompok2.huffman.modules;

import java.util.*;

public class NodeParser {
    public static Node rootNode;
    public static ArrayList<Node> charNodes = new ArrayList<>();

    public static void ParseHashMap(HashMap<Character, Integer> lookup) {
        // Convert entire integer hashmap into nodes
        ArrayList<Node> leafNodes = new ArrayList<>();
        for(char c : lookup.keySet())
            leafNodes.add(new Node(c, lookup.get(c)));

        // Creates parent nodes
        while(leafNodes.size() > 1) {
            int firstMinCount = Integer.MAX_VALUE, secondMinCount = Integer.MAX_VALUE;

            Node firstMin = null, secondMin = null;

            for (int i = 0; i < leafNodes.size(); i++) {
                Node n = leafNodes.get(i);

                if (n.count < firstMinCount) {
                    secondMinCount = firstMinCount;
                    firstMinCount = n.count;

                    secondMin = firstMin;
                    firstMin = n;
                }else if (n.count < secondMinCount) {
                    secondMinCount = n.count;
                    secondMin = n;
                }
            }

            // create new branch node
            Node leftNode = secondMin.count < firstMin.count ? secondMin : firstMin;
            Node rightNode = firstMin.count > secondMin.count ? firstMin : secondMin;
            Node newBranchNode = new Node(leftNode, rightNode, firstMin.count+secondMin.count);
            firstMin.parentNode = newBranchNode;
            secondMin.parentNode = newBranchNode;

            // sets charNodes
            if (firstMin.isChar) charNodes.add(firstMin);
            if (secondMin.isChar) charNodes.add(secondMin);

            // delete leaves
            leafNodes.remove(firstMin);
            leafNodes.remove(secondMin);

            leafNodes.add(newBranchNode);
            // re-sort leaves
            leafNodes.sort(Comparator.comparing(Node::getCount));
        }

        rootNode = leafNodes.getFirst();
    }

    public static HashMap<Character, Integer> charLengths = new HashMap<>();
    public static HashMap<Character, BitSet> getLookupTable() {
        HashMap<Character, BitSet> lookupTable = new HashMap<>();
        for (int i = 0; i < charNodes.size(); i++) {
            Node c = charNodes.get(i);

            String cCode = c.getCode();
            charLengths.put(c.character, cCode.length());
            BitSet bitSet = new BitSet(cCode.length());
            for (int j = 0; j < cCode.length(); j++) {
                if (cCode.charAt(j) == '1') bitSet.set(j);
            }

            lookupTable.put(c.character, bitSet);
        }

        return lookupTable;
    }
}
