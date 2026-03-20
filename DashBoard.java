package WireMS;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashBoard extends Application{

	public static void main(String[] args) {
		launch(args);
		
		
	}
private String loggedUser;

public DashBoard(String user) {
	this.loggedUser=user;
}

	@Override
	public void start(Stage stage) throws Exception {
		Label lblTitle, lblTitle1, lblMenu;
		Button btnLogout, btnDashboard, btnWiremanagement, btnInventory, btnTransaction;
		
		lblTitle=new Label("Wire Management System");
		lblTitle.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: Black; ");
		lblTitle.relocate(10,30);
		
		lblTitle1=new Label("Dashboard");
		lblTitle1.setStyle("-fx-font-size:18px; -fx-font-weight: bold; -fx-text-fill: Black;");
		lblTitle1.relocate(200, 100);
		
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
		
		//Box1
		VBox card1 = new VBox(10);
		card1.setStyle("-fx-background-color:Skyblue; -fx-padding: 10;");
		card1.setPrefSize(130, 100);
		
		Label lblbox1=new Label("Total wires in stock");
		lblbox1.setStyle("-fx-background-color:Transparent; -fx-font-weight: bold;-fx-text-fill:white;");
		Label num1 = new Label("505");
		num1.setStyle("=fx-font-size: 12px; -fx-text-fill:black;");
		
		card1.getChildren().addAll(lblbox1, num1);
		
		//box2
		VBox card2 = new VBox(10); 
		card2.setStyle("-fx-background-color:Skyblue; -fx-padding: 10;");
		card2.setPrefSize(130, 100);
		
		Label lblbox2=new Label("Low Stock alert");
		lblbox2.setStyle("-fx-background-color:Transparent; -fx-font-weight: bold;-fx-text-fill:white;");
		Label num2 = new Label("3");
		num2.setStyle("=fx-font-size: 12px; -fx-text-fill:black;");
		
		card2.getChildren().addAll(lblbox2, num2);
		
		//box3
		VBox card3 = new VBox(10); 
		card3.setStyle("-fx-background-color:Skyblue; -fx-padding: 10;");
		card3.setPrefSize(130, 100);
		
		Label lblbox3=new Label("Total Transaction");
		lblbox3.setStyle("-fx-background-color:Transparent; -fx-font-weight: bold;-fx-text-fill:white;");
		Label num3 = new Label("5");
		num3.setStyle("=fx-font-size: 12px; -fx-text-fill:black;");
		
		card3.getChildren().addAll(lblbox3, num3);
		
		HBox statsRow = new HBox(20, card1, card2, card3);
		statsRow.relocate(200, 150);
		
		 
		
		Pane pane=new Pane();
		Scene scene=new Scene(pane, 700, 500);
		stage.setScene(scene);
		stage.setTitle("DashBoard");
		
		pane.getChildren().addAll(lblTitle,lblUser, lblTitle1);
		pane.getChildren().add(sideBox);
		pane.getChildren().add(statsRow);
		pane.getChildren().addAll(btnLogout);
		stage.show();
	}
}	
