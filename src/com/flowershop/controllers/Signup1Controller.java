package com.flowershop.controllers;

import com.flowershop.db.DBUtil;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Signup1Controller {
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    @FXML
    public void register() throws Exception {
        Connection conn = DBUtil.getConnection();
        PreparedStatement ps = conn.prepareStatement("INSERT INTO users(name, email_id, username, password) VALUES(?, ?, ?, ?)");
        ps.setString(1, nameField.getText().trim());
        ps.setString(2, emailField.getText().trim());
        ps.setString(3, usernameField.getText().trim());
        ps.setString(4, passwordField.getText().trim());
        
        ps.executeUpdate();
        clearitems();
        conn.close();
        
    }

    @FXML
    public void goToLogin() throws Exception {
        javafx.stage.Stage stage = (javafx.stage.Stage) usernameField.getScene().getWindow();
        javafx.scene.Scene scene = new javafx.scene.Scene(
                javafx.fxml.FXMLLoader.load(getClass().getResource("login.fxml")));
        stage.setScene(scene);
        
    }
    
     private void clearitems(){
       nameField.clear();
       emailField.clear();
       usernameField.clear();
       passwordField.clear();
    }

}
