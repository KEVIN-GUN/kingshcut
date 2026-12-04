package main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;
import util.ConnectSQL;

public class RegisterPage implements EventHandler<ActionEvent> {

	private Stage primaryStage;
	Label registerLbl, usernameLbl, emailLbl, pwLbl, confirmLbl, phoneLbl, genderLbl;
	TextField usernameTf, emailTf, phoneTf;
	PasswordField pwPf, confirmPf;
	RadioButton maleRb, femaleRb;
	ToggleGroup genderTg;
	Button registerBtn;
	Hyperlink loginLink;
	VBox vBox;
	HBox hBox, registerBox;
	GridPane gp;
	private Scene scene;
	private Connection conn;
	
	boolean check(String password) {
		boolean isalpha = false;
		boolean isdigit = false;
		
		
		for (int i = 0; i < password.length(); i++) {
			char c = password.charAt(i);
			
			if (Character.isAlphabetic(c) == true) {
				isalpha = true;
			}
			if (Character.isDigit(c) == true) {
				isdigit = true;
			}
		}
		if (isalpha == true && isdigit == true ) {
			return true;
		}
		
		return false;
	}
	
	boolean checks(String phoneNumber) {
        for (int i = 0; i < phoneNumber.length(); i++) {
            char c = phoneNumber.charAt(i);
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
	
	public RegisterPage(Stage primaryStage) {
		this.primaryStage=primaryStage;
		Initialize();
		Design();
		
	}
	

	private void Initialize() {

		registerLbl = new Label("Register");
		registerLbl.setFont(Font.font("Arial", FontWeight.BOLD, 24));

		usernameLbl = new Label("Username");
		emailLbl = new Label("Email");
		pwLbl = new Label("Password");
		confirmLbl = new Label("Confirm Password");
		phoneLbl = new Label("Phone Number");
		genderLbl = new Label("Gender");

		usernameTf = new TextField();
		usernameTf.setPrefWidth(300);
		usernameTf.setPromptText("Input your username here");

		emailTf = new TextField();
		emailTf.setPrefWidth(300);
		emailTf.setPromptText("Input your email here");

		phoneTf = new TextField();
		phoneTf.setPrefWidth(300);
		phoneTf.setPromptText("Input your phone number here");

		pwPf = new PasswordField();
		pwPf.setPrefWidth(300);
		pwPf.setPromptText("Input your password here");

		confirmPf = new PasswordField();
		confirmPf.setPrefWidth(300);
		confirmPf.setPromptText("Confirm your password here");

		maleRb = new RadioButton("Male");
		femaleRb = new RadioButton("Female");
		genderTg = new ToggleGroup();
		maleRb.setToggleGroup(genderTg);
		femaleRb.setToggleGroup(genderTg);

		registerBtn = new Button("Register");
		registerBtn.setPrefWidth(100);
		registerBtn.setPrefHeight(40);
		registerBtn.setOnAction(this);
		registerBtn.setOnMouseClicked(event -> {
			new LoginPage(primaryStage);
		});
	

		loginLink = new Hyperlink("Already have an account? Click here to login!");
		loginLink.setOnMouseClicked(event -> {
	        	new LoginPage(primaryStage);
	        	
	        });

		gp = new GridPane();
		vBox = new VBox(registerLbl, gp, loginLink);
		hBox = new HBox(maleRb, femaleRb);
		registerBox = new HBox(registerBtn);
		scene = new Scene(vBox);
		primaryStage.setScene(scene);
		primaryStage.show();
	}

	private void Design() {
		gp.setAlignment(Pos.CENTER);
        gp.setHgap(10);
        gp.setVgap(5);
        gp.setPadding(new Insets(20));

        gp.add(usernameLbl, 0, 0);
        gp.add(usernameTf, 0, 1);
        gp.add(emailLbl, 0, 2);
        gp.add(emailTf, 0, 3);
        gp.add(pwLbl, 0, 4);
        gp.add(pwPf, 0, 5);
        gp.add(confirmLbl, 0, 6);
        gp.add(confirmPf, 0, 7);
        gp.add(phoneLbl, 0, 8);
        gp.add(phoneTf, 0, 9);
        gp.add(genderLbl, 0, 10);
        gp.add(hBox, 0, 11);
        gp.add(registerBox, 0, 12);
        gp.add(loginLink, 0, 13);
        
        registerBox.setAlignment(Pos.CENTER);
        
        hBox.setSpacing(10);
        vBox.setAlignment(Pos.CENTER);
        vBox.setPadding(new Insets(10));
        
	}
	
	private void showAlert(String message, AlertType alertType) {
		Alert alert = new Alert(alertType);
		alert.setHeaderText("Register Error");
		alert.setContentText(message);
		alert.showAndWait();
		
	}

	@Override
	public void handle(ActionEvent event) {
		if (event.getSource() == registerBtn) {
			
			String username = usernameTf.getText();
			String email = emailTf.getText();
			String password = pwPf.getText();
			String confirm = confirmPf.getText();
			String phoneNumber = phoneTf.getText();
			RadioButton selectedGender = (RadioButton) genderTg.getSelectedToggle();
			String gender = selectedGender != null ? selectedGender.getText():null;
			String id = generateID();
			 String userRole;
		        if (username.toLowerCase().contains("admin")) {
		            userRole = "Admin";
		        } else {
		            userRole = "User";
		        }
		      
		        if (username.isEmpty()) {
					showAlert("Username cannot be empty", AlertType.ERROR);
					return;
				}
				
		        if (!(username.length()>= 5 && username.length()<=30)) {
		        	showAlert("Username must be 5 - 30 characters", AlertType.ERROR);
		        	return;
		        }
				
				
				if (!(email.endsWith("@gmail.com"))) {
					showAlert("Email must ends with @gmail.com", AlertType.ERROR);
					return;
				}
				
				
				if (!(password.length()>= 8 && password.length()<=15)) {
					showAlert("Password must be 8 - 15 characters", AlertType.ERROR);
					return;
				}
				
				if (check(password) == false) {
					showAlert("Password must be alphanumeric", AlertType.ERROR);  
					return;
				}
				
				if (!(confirm.equals(password))) {
					showAlert("Password must be the same as confirm password", AlertType.ERROR);
					return;
				}
				
				if (!(phoneNumber.length() >= 9 && phoneNumber.length() <= 13)) {
					showAlert("Phone number must be 9 - 13 characters", AlertType.ERROR);
					return;
				}
				
				if (!(phoneNumber.startsWith("62"))) {
					showAlert("Phone number must start with 62", AlertType.ERROR);
					return;
				}
				// ini perlu apa engga belum tau
				if (checks(phoneNumber) == false) {
					showAlert("Phone number must be digit", AlertType.ERROR);
					return;
				}
				if(gender==null) {
					showAlert("Gender cannot be empty", AlertType.ERROR);
					return;
				}
				
				if (phoneNumber.startsWith("62")) {
					phoneNumber = "0" + phoneNumber.substring(2);
				}
				
				if (isEmailExists(email)) {
		            showAlert("Email is already been used", AlertType.ERROR);
		            return;
		        }

		        if (isPhoneExists(phoneNumber)) {
		            showAlert("PhoneNumber is already been used", AlertType.ERROR);
		            return;
		        }
		
			
			createUser(id, username, password, email, phoneNumber, gender, userRole);
	
		}

	}
	
	
	private boolean createUser(String userID, String username, String userPassword ,String userEmail ,String userPhoneNumber,String userGender,String userRole) {
		   String query = "INSERT INTO msuser (UserID, Username, UserPassword, UserEmail, UserRole, UserGender, UserPhoneNumber) VALUES (?, ?, ?, ?, ?, ?, ?)";
	        conn= ConnectSQL.getInstance().getConnection();
			try (PreparedStatement ps = conn.prepareStatement(query)) {
	            
	            ps.setString(1, userID);
	            ps.setString(2, username);
	            ps.setString(3, userPassword);
	            ps.setString(4, userEmail);
	            ps.setString(5, userRole);
	            ps.setString(6, userGender);
	            ps.setString(7, userPhoneNumber);
	            
	            
	            int rowsAffected = ps.executeUpdate();
	            return rowsAffected > 0;
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
			return false; 
	     
	    }
	
	
	private String generateID() {
	
	        String prefix = "US"; 
	        int idLength = 3; // Panjang nomor urut (contoh: 3 digit -> 001)
	        String lastID = null;

	        try {
	            // Query untuk mendapatkan ID terakhir
	        	conn= ConnectSQL.getInstance().getConnection();
	            String query = "SELECT UserID FROM msuser ORDER BY UserID DESC LIMIT 1";
	            PreparedStatement statement = conn.prepareStatement(query);
	            ResultSet rs = statement.executeQuery();

	            if (rs.next()) {
	                lastID = rs.getString("UserID"); // ID terakhir dari database
	            }

	            rs.close();
	            statement.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	            System.out.println("Error fetching last ID");
	            return null;
	        }

	        if (lastID == null) {
	            return prefix + String.format("%0" + idLength + "d", 1);
	        }

	        String numericPart = lastID.substring(prefix.length()); // Ambil bagian angka
	        int lastNumber = Integer.parseInt(numericPart); // Ubah ke integer

	        int newNumber = lastNumber + 1;
	        return prefix + String.format("%0" + idLength + "d", newNumber);
	    
	}
	
	private boolean isEmailExists(String email) {
	    String query = "SELECT 1 FROM msuser WHERE UserEmail = ?";
	    conn = ConnectSQL.getInstance().getConnection();
	    try (PreparedStatement ps = conn.prepareStatement(query)) {
	        ps.setString(1, email);
	        ResultSet rs = ps.executeQuery();
	        return rs.next(); // Return true if any row exists
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}

	private boolean isPhoneExists(String phoneNumber) {
	    String query = "SELECT 1 FROM msuser WHERE UserPhoneNumber = ?";
	    conn = ConnectSQL.getInstance().getConnection();
	    try (PreparedStatement ps = conn.prepareStatement(query)) {
	        ps.setString(1, phoneNumber);
	        ResultSet rs = ps.executeQuery();
	        return rs.next(); // Return true if any row exists
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return false;
	}



	

}
