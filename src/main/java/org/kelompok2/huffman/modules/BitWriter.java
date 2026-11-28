package org.kelompok2.huffman.modules;

import java.io.IOException;
import java.io.OutputStream;

public class BitWriter {
    private final OutputStream out;
    private int current = 0;   // bits collected so far
    private int count = 0;     // how many bits are in `current`

    public BitWriter(OutputStream out) { this.out = out; }

    public void writeBit(boolean bit) throws IOException {
        current = (current << 1) | (bit ? 1 : 0);
        if (++count == 8) {
            out.write(current);
            current = 0;
            count = 0;
        }
    }

    public void flush() throws IOException {
        if (count > 0) {
            out.write(current << (8 - count));
            current = 0;
            count = 0;
        }
    }
}