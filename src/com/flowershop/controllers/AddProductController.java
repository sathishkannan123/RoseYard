package com.flowershop.controllers;


import com.flowershop.db.DBUtil;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.stage.FileChooser;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class AddProductController {

    @FXML private TextField nameField;
    @FXML private TextField priceField;
    @FXML private Label imagePathLabel;
    @FXML private ImageView previewImage;

    private String selectedImagePath;



    @FXML
    private void uploadImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Flower Image");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        File selectedFile = fileChooser.showOpenDialog(null);
        if (selectedFile != null) {
            selectedImagePath = selectedFile.getAbsolutePath();
            imagePathLabel.setText(selectedFile.getName());
            previewImage.setImage(new Image(selectedFile.toURI().toString()));
        }
    }

    @FXML
    private void addProduct() {
        String name = nameField.getText().trim();
        String priceText = priceField.getText().trim();

        if (name.isEmpty() || priceText.isEmpty() || selectedImagePath == null) {
            showAlert("Error", "Please fill all fields and select an image.", Alert.AlertType.ERROR);
            return;
        }

        try {
            double price = Double.parseDouble(priceText);

            try (Connection conn = DBUtil.getConnection();
                 PreparedStatement ps = conn.prepareStatement("INSERT INTO products (name, price, image_path) VALUES (?, ?, ?)")) {

                ps.setString(1, name);
                ps.setDouble(2, price);
                ps.setString(3, selectedImagePath);
                ps.executeUpdate();

                showAlert("Success", "Product added successfully!", Alert.AlertType.INFORMATION);
                nameField.clear();
                priceField.clear();
                imagePathLabel.setText("No file selected");
                previewImage.setImage(null);
                selectedImagePath = null;
            }

        } catch (NumberFormatException e) {
            showAlert("Error", "Price must be a valid number.", Alert.AlertType.ERROR);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showAlert(String title, String msg, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    private void goBack(javafx.event.ActionEvent event) throws Exception {
        
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Product.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            
        
    }
}
