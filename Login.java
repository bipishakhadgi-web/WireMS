package WireMS;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class Login extends Application{

	public static void main(String[] args) {
		launch(args);

	}

	@Override
	public void start(Stage stage) throws Exception {
		Label lblTitle, lblUser, lblPass;
		TextField txtUser, txtPassword;
		Button btnLogin, btnCancel;
		
		lblTitle=new Label("Wire Management System");
		lblTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: Green; ");
		lblTitle.relocate(140,100);
		
		lblUser=new Label("Username : ");
		lblUser.relocate(100,180);
		
		lblPass=new Label("Password : ");
		lblPass.relocate(100,230);
		
		txtUser=new TextField();
		txtUser.setPrefWidth(290);
		txtUser.relocate(100,200);
		
		txtPassword=new PasswordField();
		txtPassword.setPrefWidth(290);
		txtPassword.relocate(100, 250);
		
		btnLogin=new Button("Login");
		btnLogin.setStyle( "-fx-background-color:Blue; -fx-text-fill: white; ");
		btnLogin.relocate(100, 350);
		btnLogin.setPrefWidth(100);
		btnLogin.setOnAction(event->{
			String userName=txtUser.getText();
			String userPass=txtPassword.getText();
			String enteredPassword= txtPassword.getText();
			String correctPassword="123";
					
					
		 if (!enteredPassword.equals(correctPassword)) {
			 Alert alert = new Alert(Alert.AlertType.INFORMATION);
			 alert.setTitle("Login Failed");
			 alert.setContentText(" Please try again.");
			 alert.showAndWait();
		 }
		 else {
			DashBoard dashboard = new DashBoard(userName);
			Stage dashStage=new Stage();
			try {
				dashboard.start(dashStage);
			} catch (Exception e) {
				e.printStackTrace();
			}
			stage.close();
		 }
			 
			
		});
		
		btnCancel=new Button("Cancel");
		btnCancel.relocate(290, 350);
		btnCancel.setPrefWidth(100);
		
		Pane pane=new Pane(); //Null Layout
		Scene scene=new Scene(pane, 500, 500);
		stage.setScene(scene);
		stage.setTitle("Login Window");
		
		pane.getChildren().addAll(lblUser, txtUser);
		pane.getChildren().addAll(lblPass, txtPassword);
		pane.getChildren().addAll(btnLogin, btnCancel);
		pane.getChildren().addAll(lblTitle);

		stage.show();
	}

}

