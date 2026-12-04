package main;


import java.sql.*;

import adminBar.AdminNavigationBar;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import model.User;
import userBar.UserNavigationBar;
import util.ConnectSQL;

public class LoginPage implements EventHandler<ActionEvent>{
	
	private Scene scene;
	Label loginLbl, emailLbl, passwordLbl;
	TextField emailField;
	PasswordField pf;
	Button loginBtn;
	Hyperlink link;
	GridPane gp;
	VBox vBox;
	HBox hBox;
	private Stage primaryStage;
	
	public LoginPage(Stage primaryStage) {
		this.primaryStage=primaryStage;
		Initialize();
		Design();
		
	}
	private void Initialize() {
		
		emailLbl = new Label("Email");
		passwordLbl = new Label("Password");
		loginLbl = new Label("Login");
		loginLbl.setFont(Font.font("Arial", FontWeight.BOLD, 24));
		

        emailField = new TextField();
        emailField.setPrefWidth(300);
        emailField.setPromptText("Input your email here");

        pf = new PasswordField();
        pf.setPrefWidth(300);
        pf.setPromptText("Input your password here");

        loginBtn = new Button("Login");
        loginBtn.setPrefWidth(100);
        loginBtn.setPrefHeight(40);
        loginBtn.setOnAction(this);

        link = new Hyperlink("Don't have an account yet? Register Here!");
        link.setOnMouseClicked(event -> {
        	new RegisterPage(primaryStage);
        });
        
        gp = new GridPane();
        
        vBox = new VBox(loginLbl, gp, link);
        hBox = new HBox(loginBtn);
        scene = new Scene(vBox);
        primaryStage.setScene(scene);
        primaryStage.show();
        
	}
	
	private void Design() {
	        
	        gp.setAlignment(Pos.CENTER);
	        gp.setHgap(10);
	        gp.setVgap(5); 
	        gp.setPadding(new Insets(20)); 
	        gp.add(emailLbl, 0, 0);
	        gp.add(emailField, 0, 1);
	        gp.add(passwordLbl, 0, 2);
	        gp.add(pf, 0, 3);

	        HBox.setMargin(hBox, new Insets(10, 0, 0, 0)); 
	        gp.add(hBox, 0, 4);

	        hBox.setAlignment(Pos.CENTER);
	        vBox.setAlignment(Pos.CENTER);
	        vBox.setPadding(new Insets(10)); 
	        
	}
	
	private void showAlert(String message, AlertType alertType) {
		Alert alert = new Alert(alertType);
		alert.setHeaderText("Login Error");
		alert.setContentText(message);
		alert.showAndWait();
		
	}

	@Override
	public void handle(ActionEvent event) {
		// TODO Auto-generated method stub
		if (event.getSource() == loginBtn) {
			String email = emailField.getText();
		    String passwords = pf.getText();
		    
		    if (email.isEmpty()) {
		    	showAlert("Email cannot be empty", AlertType.ERROR);
		        return;
		    }
		    
		    if (passwords.isEmpty()) {
	            showAlert("Password cannot be empty", AlertType.ERROR);
	            return;
	        }

	        // Periksa kredensial ke database
	        boolean isAuthenticated = false;
	        String username = null;
	        Connection conn = ConnectSQL.getInstance().getConnection();
	        String query = "SELECT Username FROM msuser WHERE UserEmail = ? AND UserPassword = ?";

	        try (PreparedStatement ps = conn.prepareStatement(query)) {
	            ps.setString(1, email);
	            ps.setString(2, passwords);

	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                isAuthenticated = true;
	                username = rs.getString("Username");
	            }
	            rs.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return;
	        }

	        // Validasi login
	        if (isAuthenticated) {
	            if (username.toLowerCase().contains("admin")) {
	                new AdminNavigationBar(primaryStage); // Navigasi ke halaman AdminBar
	            } else {
	            	User user = getUserDetails(email);
	                new UserNavigationBar(primaryStage,user); // Navigasi ke halaman UserNavigationBar
	            }
	        } else {
	            showAlert("Email and Password must match", AlertType.ERROR);
	        }

		       
			
		} 
		
		
			
			
		
	}
	
	public User getUserDetails(String email) {
	    User user = null;

	    if (email != null) {
	        Connection conn = ConnectSQL.getInstance().getConnection();
	        String query = "SELECT UserID, Username, UserEmail, UserPassword, UserRole, UserGender, UserPhoneNumber FROM msuser WHERE UserEmail = ?";

	        try {
	        	PreparedStatement ps = conn.prepareStatement(query);
	            ps.setString(1, email);
	            ResultSet rs = ps.executeQuery();
	            if (rs.next()) {
	                String userID = rs.getString("UserID");
	                String username = rs.getString("Username");
	                String userEmail = rs.getString("UserEmail");
	                String userPassword = rs.getString("UserPassword");
	                String userRole = rs.getString("UserRole");
	                String userGender = rs.getString("UserGender");
	                String userPhoneNumber = rs.getString("UserPhoneNumber");

	                user = new User(userID,username, userPassword, userEmail, userRole, userGender, userPhoneNumber);
	            }
	            rs.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return user;
	}



	
}