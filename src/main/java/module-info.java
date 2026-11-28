module org.kelompok2.huffman {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.kelompok2.huffman to javafx.fxml;
    exports org.kelompok2.huffman;
}