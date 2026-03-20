package WireMS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Wiremanagement extends Application {
	public static void main(String[] args) {
		launch(args);
	}
		private String loggedUser;

		public void WireManagement(String user) {
			this.loggedUser=user;
		}

	
	@Override
	public void start(Stage stage) throws Exception {
		Label lblTitle,lblTitle1, lblMenu, lblTitle2, lblGauge, lblType, lbllength,lblQuantity;
		Button btnLogout, btnDashboard, btnWiremanagement, btnInventory, btnTransaction, btnAdd;
		TextField txtGauge, txtlength, txtQuantity;

		lblTitle1=new Label("Wire Management");
		lblTitle1.setStyle("-fx-font-size:18px; -fx-font-weight: bold; -fx-text-fill: Black;");
		lblTitle1.relocate(200, 100);
		
		lblTitle=new Label("Wire Management System");
		lblTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: Black; ");
		lblTitle.relocate(10,30);
		
		VBox sideBox = new VBox(10); 
		sideBox.setStyle("-fx-background-color:DarkBlue; -fx-padding: 10;");
		sideBox.setPrefWidth(150);
		sideBox.setPrefHeight(420);
		
		lblMenu=new Label("Menu");
		lblMenu.setStyle("-fx-background-color:Transparent; -fx-font-weight: bold;-fx-text-fill:white;");
		
		btnDashboard=new Button("Dashboard");
		btnDashboard.setStyle("-fx-background-color:Transparent; -fx-text-fill:white;");
		btnDashboard.setOnAction(event->{
		DashBoard dashboard = new DashBoard("DashBoard");
		Stage dashStage=new Stage();
		try {
			dashboard.start(dashStage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		stage.close();
	});
		btnWiremanagement=new Button("Wire Management");
		btnWiremanagement.setStyle("-fx-background-color:Transparent;-fx-text-fill:white;");
		btnWiremanagement.setOnAction(event -> {
		    Wiremanagement wirePage = new Wiremanagement(); 
		    Stage wireStage = new Stage();
		    try {
		        wirePage.start(wireStage);
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    stage.close();
		});
		
		btnInventory=new Button("Inventory");
		btnInventory.setStyle("-fx-background-color:Transparent;-fx-text-fill:white;");
		btnInventory.setOnAction(event -> {
		 Inventory inventoryPage = new Inventory(); 
		    Stage invStage = new Stage();
		    try {
		        inventoryPage.start(invStage);
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    stage.close();
		});
		
		btnTransaction=new Button("Transaction");
		btnTransaction.setStyle("-fx-background-color:Transparent;-fx-text-fill:white;");
		btnTransaction.setOnAction(event -> {
		    Transaction transactionPage = new Transaction(); 
		    Stage transStage = new Stage();
		    try {
		        transactionPage.start(transStage);
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    stage.close();
		});
		sideBox.getChildren().addAll(lblMenu, btnDashboard, btnWiremanagement, btnInventory, btnTransaction);
		sideBox.relocate(0,80);
		
		btnLogout=new Button("Logout");
		btnLogout.setStyle( "-fx-background-color:Red; -fx-text-fill: white; ");
		btnLogout.relocate(600,30);
		btnLogout.setPrefWidth(80);
		btnLogout.setOnAction(event->{
			 Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Are you sure you want to logout?", ButtonType.YES, ButtonType.NO);
	            alert.setTitle("Logout");
	            alert.setHeaderText(null);
	            alert.showAndWait().ifPresent(btn -> {
	                if (btn == ButtonType.YES) System.exit(0);
	            });
		});
		Label lblUser = new Label("User:" + loggedUser);
		lblUser.setStyle("-fx-font-size:12px; -fx-text-fill:black;");
		lblUser.relocate(500, 30);
		
		lblTitle2=new Label("Add New Wire");
		lblTitle2.setStyle("-fx-font-size: 12px; -fx-text-fill: Black; ");
		
		lblGauge=new Label("Gauge");
		txtGauge = new TextField();
       
        
		lblType=new Label("Type");
		ComboBox<String>typeCombo = new ComboBox<>();
        typeCombo.getItems().addAll("Copper", "Aluminium", "Coaxial", "Fiber Optic", "Twisted Pair");
        typeCombo.setPromptText("Select Type");
        
		lbllength=new Label("Length");
		txtlength = new TextField();
		
		lblQuantity=new Label("Quantity");
		txtQuantity = new TextField();
		
		btnAdd=new Button("Add Wire");
		btnAdd.setStyle( "-fx-background-color:Blue; -fx-text-fill: white; ");
		btnAdd.setOnAction(event -> {
		    try (Connection conn = DBConnection.getConnection()) {
		        String sql = "INSERT INTO Wire_Item (Gauge, Type, Length, Quantity) VALUES (?, ?, ?, ?)";
		        PreparedStatement stmt = conn.prepareStatement(sql);
		        stmt.setString(1, txtGauge.getText());
		        stmt.setString(2, typeCombo.getValue());
		        stmt.setInt(3, Integer.parseInt(txtlength.getText()));
		        stmt.setInt(4, Integer.parseInt(txtQuantity.getText()));
		        stmt.executeUpdate();

		        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Wire added successfully!");
		        alert.showAndWait();
		    } catch (SQLException e) {
		        e.printStackTrace();
		        Alert alert = new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage());
		        alert.showAndWait();
		    }
		});

		
		VBox formBox = new VBox(10,
				lblTitle2,
				lblGauge, txtGauge,
				lblType, typeCombo,
				lbllength,txtlength,
				lblQuantity, txtQuantity,
				btnAdd
				);
		formBox.setStyle("-fx-background-color: beige; -fx-padding: 20;");
		formBox.setPrefWidth(160);
		formBox.setPrefHeight(50);
		formBox.relocate(160, 140);
		
		TableView<ObservableList<String>> tableView = new TableView<>();

		// Define columns dynamically
		String[] colNames = {"Wire_ID", "Gauge", "Type", "Length", "Quantity"};
		for (int i = 0; i < colNames.length; i++) {
		    final int colIndex = i;
		    TableColumn<ObservableList<String>, String> col = new TableColumn<>(colNames[i]);
		    col.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get(colIndex)));
		    tableView.getColumns().add(col);
		}

		// Load data from DB
		ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();
		try (Connection conn = DBConnection.getConnection();
		     Statement stmt = conn.createStatement();
		     ResultSet rs = stmt.executeQuery("SELECT * FROM Wire_Item")) {

		    while (rs.next()) {
		        ObservableList<String> row = FXCollections.observableArrayList();
		        row.add(String.valueOf(rs.getInt("Wire_ID")));
		        row.add(rs.getString("Gauge"));
		        row.add(rs.getString("Type"));
		        row.add(String.valueOf(rs.getDouble("Length")));
		        row.add(String.valueOf(rs.getInt("Quantity")));
		        data.add(row);
		    }
		}
		tableView.setItems(data);

	
		Pane pane=new Pane();
		Scene scene=new Scene(pane, 700, 500);
		stage.setScene(scene);
		stage.setTitle("Wire Management");
		
		pane.getChildren().add(tableView);
		tableView.relocate(340, 155);
		tableView.setPrefSize(350, 300);
		
		pane.getChildren().addAll(lblTitle,lblTitle1,lblUser);
		pane.getChildren().add(sideBox);
		pane.getChildren().addAll(btnLogout);
		pane.getChildren().add(formBox);
		stage.show();
	}
}
