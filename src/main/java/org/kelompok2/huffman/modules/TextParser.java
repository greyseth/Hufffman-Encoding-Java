package org.kelompok2.huffman.modules;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.stream.Stream;

public class TextParser {
    public static HashMap<Character, Integer> lookup = new HashMap<>();

    public static void parseTxt(String filePath) throws IOException {
        Path path = Path.of(filePath);

        try(BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            int charCode;

            while((charCode = reader.read()) != -1) {
                char c = (char) charCode;
                lookup.put(c, lookup.containsKey(c)?lookup.get(c)+1:1); // increments one to the lookup table
            }
        }catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }
}
