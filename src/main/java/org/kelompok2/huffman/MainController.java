package org.kelompok2.huffman;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.kelompok2.huffman.modules.FileCompressor;
import org.kelompok2.huffman.modules.NodeParser;
import org.kelompok2.huffman.modules.TextParser;

import java.io.File;
import java.io.IOException;

public class MainController {
    @FXML
    private Button btn_compressFile;

    @FXML
    private Button btn_compressFileUpload;

    @FXML
    private Button btn_previewFile;

    @FXML
    private Button btn_previewFileDirectory;

    @FXML
    private Button btn_previewFileUpload;

    @FXML
    private Label display_compressFileError;

    @FXML
    private TextField display_compressFileUpload;

    @FXML
    private TextArea display_previewFileContent;

    @FXML
    private Label display_previewFileError;

    @FXML
    private TextField display_previewFileSave;

    @FXML
    private TextField display_previewFileUpload;

    @FXML
    void initialize() {
        display_compressFileError.setVisible(false);
        display_compressFileError.setManaged(false);
        display_previewFileError.setVisible(false);
        display_previewFileError.setManaged(false);

        btn_compressFile.setDisable(true);
        btn_previewFile.setDisable(true);
    }

    String pickedFilePath = null;
    String pickedPreviewFilePath = null;
    String pickedSaveFilePath = null;
    @FXML
    void pickCompressFileUpload(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Pick file to compress");

        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Text Files", "*.txt"));

        File file = fileChooser.showOpenDialog(((Node) event.getSource()).getScene().getWindow());
        if (file != null) {
            pickedFilePath = file.getAbsolutePath();
            display_compressFileUpload.setText(file.getAbsolutePath());

            if (pickedSaveFilePath != null) btn_compressFile.setDisable(false);
        }
    }

    @FXML
    void pickPreviewFileUpload(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Pick file to preview");

        fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Huffman Compressed Files", "*.hme"));

        File file = fileChooser.showOpenDialog(((Node) event.getSource()).getScene().getWindow());
        if (file != null) {
            pickedPreviewFilePath = file.getAbsolutePath();
            display_previewFileUpload.setText(file.getAbsolutePath());

            btn_previewFile.setDisable(false);
        }
    }

    @FXML
    void pickSaveFileDirectory(ActionEvent event) {
        DirectoryChooser fileChooser = new DirectoryChooser();
        fileChooser.setTitle("Pick file to compress");

        File file = fileChooser.showDialog(((Node) event.getSource()).getScene().getWindow());
        if (file != null) {
            pickedSaveFilePath = file.getAbsolutePath();
            display_previewFileSave.setText(file.getAbsolutePath());

            if (pickedFilePath != null) btn_compressFile.setDisable(false);
        }
    }

    @FXML
    void compressFile() {
        display_compressFileError.setVisible(false);
        display_compressFileError.setManaged(false);

        try {
            TextParser.parseTxt(pickedFilePath);
            NodeParser.ParseHashMap(TextParser.lookup);

            String fullEncryptPath = pickedSaveFilePath+"\\"+(new File(pickedFilePath).getName()).split("\\.")[0]+".hme";
            FileCompressor.CompressToFile(NodeParser.getLookupTable(), fullEncryptPath, pickedFilePath);
            setCompressMessage("File saved at: "+fullEncryptPath, false);
        }catch(Exception e) {
            setCompressMessage("An error has occurred", true);
        }
    }

    @FXML
    void previewFile() {
        display_previewFileError.setVisible(false);
        display_previewFileError.setManaged(false);

        try {
            String decompText = FileCompressor.DecompressFromFile(pickedPreviewFilePath);
            display_previewFileContent.setText(decompText);

        }catch(Exception e) {
            setPreviewMessage("An error has occurred", true);
        }
    }

    void setCompressMessage(String message, boolean error) {
        display_compressFileError.setVisible(true);
        display_compressFileError.setManaged(true);
        display_compressFileError.setTextFill(error?Color.RED:Color.GREEN);
        display_compressFileError.setText(message);
    }

    void setPreviewMessage(String message, boolean error) {
        display_previewFileError.setVisible(true);
        display_previewFileError.setManaged(true);
        display_previewFileError.setTextFill(error?Color.RED:Color.GREEN);
        display_previewFileError.setText(message);
    }
}
