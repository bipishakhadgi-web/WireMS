
package WireMS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import WireMS.DashBoard;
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

public class Transaction extends Application {
	public static void main(String[] args) {
		launch(args);
	}
		private String loggedUser;

		public void Transaction(String user) {
			this.loggedUser=user;
		}

	
	@Override
	public void start(Stage stage) throws Exception {
		Label lblTitle,lblTitle1, lblMenu, lblWire, lblQuantity, lblTransaction, lblStaffID, lblTitle2 ;
		Button btnLogout, btnDashboard, btnWiremanagement, btnInventory, btnTransaction, btnRecord;
		TextField txtWire, txtQuantity, txtStaffID;

		lblTitle1=new Label("Transaction");
		lblTitle1.setStyle("-fx-font-size:18px; -fx-font-weight: bold; -fx-text-fill: Black;");
		lblTitle1.relocate(200, 100);
		
		lblTitle=new Label("Wire Management System");
		lblTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: Black; ");
		lblTitle.relocate(10,30);
		
		VBox sideBox = new VBox(10); 
		sideBox.setStyle("-fx-background-color:DarkBlue; -fx-padding: 10;");
		sideBox.setPrefWidth(150);
		sideBox.setPrefHeight(600);
		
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
		
		
		
		lblTitle2=new Label("Record New Transaction");
		lblTitle2.setStyle("-fx-font-size: 12px; -fx-text-fill: Black; ");
		
		lblWire=new Label("Wire_ID");
		txtWire = new TextField();
       
        
		lblQuantity=new Label("Quantity");
		txtQuantity = new TextField();
		
		
		lblTransaction=new Label("Transaction Type");
		RadioButton rbIn = new RadioButton("Stock IN");
		RadioButton rbOut = new RadioButton("Stock Out");
		ToggleGroup tgTransaction = new ToggleGroup();
		rbIn.setToggleGroup(tgTransaction);
		rbOut.setToggleGroup(tgTransaction);
		HBox transactionBox = new HBox(10, rbIn, rbOut);
		
		
		lblStaffID=new Label("Staff ID");
		txtStaffID = new TextField();
		
		btnRecord=new Button("Record Transaction");
		btnRecord.setStyle( "-fx-background-color:Blue; -fx-text-fill: white; ");
		btnRecord.setOnAction(event -> {
		    try (Connection conn = DBConnection.getConnection()) {
		        String sql = "INSERT INTO Transaction (Wire_ID, Quantity, Transaction_Type, StaffID) VALUES (?, ?, ?, ?)";
		        PreparedStatement stmt = conn.prepareStatement(sql);
		        stmt.setInt(1,Integer.parseInt(txtWire.getText()));
		        stmt.setInt(2,  Integer.parseInt(txtQuantity.getText()));
		        String transactionType = rbIn.isSelected() ? "Stock IN" : "Stock OUT";
		        stmt.setString(3, transactionType);
		        stmt.setInt(4, Integer.parseInt(txtStaffID.getText()));
		        stmt.executeUpdate();

		        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Transaction Recorded");
		        alert.showAndWait();
		    } catch (SQLException e) {
		        e.printStackTrace();
		        Alert alert = new Alert(Alert.AlertType.ERROR, "Database error: " + e.getMessage());
		        alert.showAndWait();
		    }
		});
		
		VBox formBox = new VBox(10,
				lblTitle2,
				lblWire, txtWire,
				lblQuantity, txtQuantity,
				lblTransaction, transactionBox,
				lblStaffID, txtStaffID,
				btnRecord
				);
		formBox.setStyle("-fx-background-color: beige; -fx-padding: 20;");
		formBox.setPrefWidth(170);
		formBox.setPrefHeight(100);
		formBox.relocate(160, 150);
		TableView<ObservableList<String>> tableView = new TableView<>();

		// Define columns dynamically
		String[] colNames = {"Wire_ID", "Quantity", "Transaction_Type", "StaffID"};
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
		     ResultSet rs = stmt.executeQuery("SELECT * FROM Transaction_History")) {

		    while (rs.next()) {
		        ObservableList<String> row = FXCollections.observableArrayList();
		        row.add(String.valueOf(rs.getInt("Wire_ID")));
		        row.add(rs.getString("Quantity"));
		        row.add(rs.getString("Transaction_Type"));
		        row.add(String.valueOf(rs.getInt("StaffID")));
		        data.add(row);
		    }
		}
		tableView.setItems(data);

		
		Pane pane=new Pane();
		Scene scene = new Scene(pane, 700, 500);
		stage.setScene(scene);
		stage.setTitle("Transaction");
		
		pane.getChildren().add(tableView);
		tableView.relocate(350, 155);
		tableView.setPrefSize(330, 300);
		
		pane.getChildren().addAll(lblTitle,lblTitle1, lblUser);
		pane.getChildren().add(sideBox);
		pane.getChildren().addAll(btnLogout);
		pane.getChildren().add(formBox);
		stage.show();
	}
}
