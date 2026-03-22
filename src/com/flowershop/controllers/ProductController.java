package com.flowershop.controllers;
import com.flowershop.db.DBUtil;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.geometry.*;
import javafx.scene.text.*;
import javafx.collections.*;
import java.io.File;
import java.io.IOException;
import java.sql.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ProductController {
    
    @FXML private FlowPane productFlowPane;
    @FXML private TableView<CartItem> cartTable;
    @FXML private TableColumn<CartItem, String> colProduct;
    @FXML private TableColumn<CartItem, Integer> colQty;
    @FXML private TableColumn<CartItem, Double> colPrice;
    @FXML private TableColumn<CartItem, Double> colTotal;
    @FXML private Label totalLabel;
    
    private ObservableList<CartItem> cartItems = FXCollections.observableArrayList();



    @FXML
    public void initialize() {
        colProduct.setCellValueFactory(c -> c.getValue().productNameProperty());
        colQty.setCellValueFactory(c -> c.getValue().quantityProperty().asObject());
        colPrice.setCellValueFactory(c -> c.getValue().priceProperty().asObject());
        colTotal.setCellValueFactory(c -> c.getValue().totalProperty().asObject());
        cartTable.setItems(cartItems);
        loadProducts();
    }

    // 🌸 Load Products from Database
    private void loadProducts() {
        productFlowPane.getChildren().clear();
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM products ORDER BY id DESC")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                String img = rs.getString("image_path");

                VBox card = createProductCard(name, price, img);
                productFlowPane.getChildren().add(card);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🌺 Create Product Card
    private VBox createProductCard(String name, double price, String imagePath) {
        ImageView image = new ImageView();
        File file = new File(imagePath);
        if (file.exists()) {
            image.setImage(new Image(file.toURI().toString()));
        }
        image.setFitHeight(150);
        image.setFitWidth(150);
        image.setPreserveRatio(true);

        Label nameLabel = new Label(name);
        nameLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        nameLabel.setStyle("-fx-text-fill: #4a148c;");

        Label priceLabel = new Label("₹" + String.format("%.2f", price));
        priceLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        priceLabel.setStyle("-fx-text-fill: #880e4f;");

        Button addBtn = new Button("Add to Cart 🛒");
        addBtn.setStyle("-fx-background-color: #ec407a; -fx-text-fill: white; -fx-background-radius: 20;");
        addBtn.setOnAction(e -> addToCart(name, price));

        VBox box = new VBox(10, image, nameLabel, priceLabel, addBtn);
        box.setAlignment(Pos.CENTER);
        box.setPrefWidth(180);
        box.setStyle("-fx-background-color: white; -fx-border-color: #f8bbd0; -fx-border-radius: 15; -fx-background-radius: 15; -fx-padding: 10;");
        return box;
    }

    // 🌼 Add to Cart
    private void addToCart(String name, double price) {
        for (CartItem item : cartItems) {
            if (item.getProductName().equals(name)) {
                item.setQuantity(item.getQuantity() + 1);
                updateTotal();
                cartTable.refresh();
                return;
            }
        }
        cartItems.add(new CartItem(name, 1, price));
        updateTotal();
    }

    // 💰 Total Calculation
    private void updateTotal() {
        double total = cartItems.stream().mapToDouble(CartItem::getTotal).sum();
        totalLabel.setText("₹" + String.format("%.2f", total));
    }

    // ➕ Add New Flower Page
    @FXML
    private void openAddProductPage() throws Exception {
       
            FXMLLoader loader = new FXMLLoader(getClass().getResource("add_product.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();
            stage.setTitle("Add New Flower");
            stage.setScene(scene);
            stage.showAndWait(); // wait until add page closed
            loadProducts(); // refresh list automatically
        
    }

    
    @FXML
private void goBackHome() throws Exception {
    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
    alert.setTitle("Confirm");
    alert.setHeaderText("Clear Cart?");
    alert.setContentText("Do you want to remove all items from your cart?");
    
    if (alert.showAndWait().get() == ButtonType.OK) {
        cartItems.clear();
        cartTable.refresh();
        updateTotal();
        System.out.println("Cart cleared successfully!");
    }
}

   @FXML
    private void goToBilling(javafx.event.ActionEvent event) throws Exception {
    FXMLLoader loader = new FXMLLoader(getClass().getResource("Billing.fxml"));
    Scene scene = new Scene(loader.load());

    BillingController controller = loader.getController();
    controller.setBillingItems(cartItems);

    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    stage.setScene(scene);
    stage.setTitle("Billing Page");
}

    @FXML private void gotologin(javafx.event.ActionEvent event) throws Exception{
        
        
    FXMLLoader loader = new FXMLLoader(getClass().getResource("login.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
    }
}