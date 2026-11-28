package org.kelompok2.huffman.modules;

import java.io.IOException;
import java.io.InputStream;

public class BitReader {
    private final InputStream in;
    private int current = 0;
    private int remaining = 0;

    public BitReader(InputStream in) { this.in = in; }

    // Returns 0 or 1, or -1 at end of stream.
    public int readBit() throws IOException {
        if (remaining == 0) {
            current = in.read();
            if (current == -1) return -1;
            remaining = 8;
        }
        remaining--;
        return (current >> remaining) & 1;
    }
}