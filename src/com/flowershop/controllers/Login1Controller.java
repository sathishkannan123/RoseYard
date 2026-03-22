package com.flowershop.controllers;

import com.flowershop.db.DBUtil;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import java.sql.*;

public class Login1Controller {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    @FXML
    public void login() throws Exception {
        String user = usernameField.getText().trim();
        String pass = passwordField.getText().trim();

        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
        ps.setString(1, user);
        ps.setString(2, pass);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            messageLabel.setText("Login successful!");
            Stage stage = (Stage) usernameField.getScene().getWindow();
            Scene scene = new Scene(FXMLLoader.load(getClass().getResource("Product.fxml")));
            stage.setScene(scene);
        } else messageLabel.setText("Invalid credentials!");
        conn.close();
    }

    @FXML
    public void goToSignup() throws Exception {
        Stage stage = (Stage) usernameField.getScene().getWindow();
        Scene scene = new Scene(FXMLLoader.load(getClass().getResource("signup1.fxml")));
        stage.setScene(scene);
    }
}
