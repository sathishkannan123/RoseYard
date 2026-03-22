package com.flowershop.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.collections.*;

public class BillingController {

    @FXML private TableView<CartItem> billingTable;
    @FXML private TableColumn<CartItem, String> colProduct;
    @FXML private TableColumn<CartItem, Integer> colQty;
    @FXML private TableColumn<CartItem, Double> colPrice;
    @FXML private TableColumn<CartItem, Double> colTotal;
    @FXML private Label totalLabel;

    private ObservableList<CartItem> billingItems;

    // 💐 Receive cart data from ProductController
    public void setBillingItems(ObservableList<CartItem> items) {
        this.billingItems = FXCollections.observableArrayList(items);
        billingTable.setItems(this.billingItems);
        updateTotal();
    }

    @FXML
    public void initialize() {
        colProduct.setCellValueFactory(c -> c.getValue().productNameProperty());
        colQty.setCellValueFactory(c -> c.getValue().quantityProperty().asObject());
        colPrice.setCellValueFactory(c -> c.getValue().priceProperty().asObject());
        colTotal.setCellValueFactory(c -> c.getValue().totalProperty().asObject());
    }

    private void updateTotal() {
        double total = billingItems.stream().mapToDouble(CartItem::getTotal).sum();
        totalLabel.setText("₹" + String.format("%.2f", total));
    }

    @FXML
    private void goBackToCart(javafx.event.ActionEvent event) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Product.fxml"));
        Scene scene = new Scene(loader.load());
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
    }

    @FXML
    private void confirmPayment() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Payment Successful");
        alert.setHeaderText(" Thank you ");
        alert.setContentText("💐");
        alert.showAndWait();

        billingTable.getItems().clear();
        totalLabel.setText("₹0.00");
    }
}
