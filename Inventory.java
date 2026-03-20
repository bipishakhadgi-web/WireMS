package WireMS;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Inventory extends Application {
	public static void main(String[] args) {
		launch(args);
	}
		private String loggedUser;

		public void Inventory(String user) {
			this.loggedUser=user;
		}

	
	@Override
	public void start(Stage stage) throws Exception {
		Label lblTitle,lblTitle1, lblMenu;
		Button btnLogout, btnDashboard, btnWiremanagement, btnInventory, btnTransaction;
		

		lblTitle1=new Label("Inventory");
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
		
		Label lblSearch = new Label("Search by Wire ID:");
		TextField txtSearch = new TextField();
		Button btnSearch = new Button("Search");
		btnSearch.setOnAction(event -> {
		    ObservableList<ObservableList<String>> searchResult = FXCollections.observableArrayList();

		    try (Connection conn = DBConnection.getConnection();
		         PreparedStatement stmt = conn.prepareStatement("SELECT * FROM Wire_Item WHERE Wire_ID = ?")) {

		        stmt.setInt(1, Integer.parseInt(txtSearch.getText()));
		        ResultSet rs = stmt.executeQuery();

		        while (rs.next()) {
		            ObservableList<String> row = FXCollections.observableArrayList();
		            row.add(String.valueOf(rs.getInt("Wire_ID")));
		            row.add(rs.getString("Gauge"));
		            row.add(rs.getString("Type"));
		            row.add(String.valueOf(rs.getDouble("Length")));
		            row.add(String.valueOf(rs.getInt("Quantity")));
		            searchResult.add(row);
		        }

		     
		    } catch (Exception e) {
		        e.printStackTrace();
		        Alert alert = new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage());
		        alert.showAndWait();
		    }
		});


		HBox searchBox = new HBox(10, lblSearch, txtSearch, btnSearch);
		searchBox.relocate(200, 140);

		
		
		TableView<ObservableList<String>> tableView = new TableView<>();
		String[] colNames = {"Wire_ID", "Gauge", "Type", "Length", "Quantity"};
		for (int i = 0; i < colNames.length; i++) {
		    final int colIndex = i;
		    TableColumn<ObservableList<String>, String> col = new TableColumn<>(colNames[i]);
		    col.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().get(colIndex)));
		    tableView.getColumns().add(col);
		}

		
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
		stage.setTitle("Inventory");
		
		pane.getChildren().add(tableView);
		tableView.relocate(200, 170);
		tableView.setPrefSize(400, 300);
		
		pane.getChildren().addAll(lblTitle,lblTitle1,lblUser);
		pane.getChildren().add(sideBox);
		pane.getChildren().add(searchBox);
		pane.getChildren().addAll(btnLogout);
		stage.show();
	}
}
