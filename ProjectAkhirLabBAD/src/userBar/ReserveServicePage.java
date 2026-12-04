package userBar;

import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import jfxtras.labs.scene.control.window.Window;
import model.Service;
import model.User;
import util.ConnectSQL;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;


public class ReserveServicePage {

    private Stage primaryStage;
    VBox leftPanel, reservationPanel, buttonBox, titleBox, content;
    HBox serviceTypeBox, buttonBar ;
    Label titleLabel, userLabel, reservationListLabel, dateLabel, timeLabel, messageLabel;
    CheckBox hairCutCheck, hairTreatmentCheck, hairPermingCheck, hairColoringCheck, hairTattooCheck;
    TableView<Service> serviceTable;
    private ListView<String> reservationList;
    DatePicker reservationDate;
    TextField reservationTime;
    Button addButton, cancelButton, reserveButton;
    Button yesButton, noButton;
    GridPane gp; 
    StackPane root;
    Window popupWindow;
    
    LocalTime startTime;
    LocalTime endTime;
    
    Scene popupScene;
    
    private Scene scene;
    private User user;

    public ReserveServicePage(Stage primaryStage, User user) {
        this.primaryStage = primaryStage;
        this.user=user;
        InitializeComponents();
        Design();
        loadDataToTable();
        
    }

    private void InitializeComponents() {
        titleLabel = new Label("Reserve Service");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        userLabel = new Label("User: " + user.getUsername() );
        userLabel.setStyle("-fx-font-size: 14px;");

        reservationListLabel = new Label("Reserve List");
        reservationListLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        hairCutCheck = new CheckBox("Hair Cut");
        hairTreatmentCheck = new CheckBox("Hair Treatment");
        hairPermingCheck = new CheckBox("Hair Perming");
        hairColoringCheck = new CheckBox("Hair Coloring");
        hairTattooCheck = new CheckBox("Hair Tattoo");
        
        hairCutCheck.setOnAction(event -> filterHairCut());
        hairTreatmentCheck.setOnAction(event -> filterHairCut());
        hairPermingCheck.setOnAction(event -> filterHairCut());
        hairColoringCheck.setOnAction(event -> filterHairCut());
        hairTattooCheck.setOnAction(event -> filterHairCut());
        
        serviceTable = new TableView<>();

        TableColumn<Service, String> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("serviceID"));
        idColumn.setPrefWidth(113);

        TableColumn<Service, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("serviceName"));
        nameColumn.setPrefWidth(113);

        TableColumn<Service, Integer> priceColumn = new TableColumn<>("Price");
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("servicePrice"));
        priceColumn.setPrefWidth(113);

        TableColumn<Service, Integer> durationColumn = new TableColumn<>("Duration");
        durationColumn.setCellValueFactory(new PropertyValueFactory<>("serviceDuration"));
        durationColumn.setPrefWidth(113);

        serviceTable.getColumns().addAll(idColumn, nameColumn, priceColumn, durationColumn);
        serviceTable.setItems(loadDataToTable());
        
        reservationList = new ListView<>(FXCollections.observableArrayList());
        reservationList.setPrefHeight(150);

        dateLabel = new Label("Reservation Date");
        reservationDate = new DatePicker();
        reservationDate.setPromptText("dd/mm/yyyy");
        reservationDate.setMaxWidth(Double.MAX_VALUE);

        timeLabel = new Label("Reservation Time");
        reservationTime = new TextField();
        reservationTime.setPromptText("hh:mm");

        addButton = new Button("Add");
        addButton.setPrefWidth(500);
        addButton.setOnAction(event -> handleAddButton());


        cancelButton = new Button("Cancel");
        cancelButton.setPrefWidth(500);
        cancelButton.setOnAction(event -> handleCancelButton());

        reserveButton = new Button("Reserve");
        reserveButton.setPrefWidth(500);
        reserveButton.setOnAction(event -> handleReserveButton());

        titleBox = new VBox(titleLabel, userLabel);
        serviceTypeBox = new HBox(5, hairCutCheck, hairTreatmentCheck, hairPermingCheck, hairColoringCheck, hairTattooCheck);
        buttonBox = new VBox(10, addButton, cancelButton, reserveButton);
        reservationPanel = new VBox(10, reservationListLabel, reservationList, dateLabel, reservationDate, timeLabel, reservationTime, buttonBox);
        reservationPanel.setPrefWidth(300);
        leftPanel = new VBox(10, serviceTypeBox, serviceTable);

        gp = new GridPane();
    }

    private void Design() {
        titleBox.setPadding(new Insets(10));
        reservationPanel.setPadding(new Insets(10));

        buttonBox.setAlignment(Pos.CENTER);

        leftPanel.setPadding(new Insets(5));
        
        gp.setPadding(new Insets(10));
        gp.add(titleBox, 0, 0);
        gp.add(leftPanel, 0, 1);
        gp.add(reservationPanel, 1, 1);
        gp.setHgap(10);
        gp.setVgap(10);
        gp.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        leftPanel.setMaxHeight(Double.MAX_VALUE);
        reservationPanel.setMaxHeight(Double.MAX_VALUE);
    }
    
    private ObservableList<Service> loadDataToTable() { 
        ObservableList<Service> services = FXCollections.observableArrayList();
        
        String query = "SELECT ServiceID, ServiceTypeID, ServiceName, ServicePrice, ServiceDuration FROM msservice";
        Connection conn = ConnectSQL.getInstance().getConnection();
        
        try {
			PreparedStatement ps = conn.prepareStatement(query);
			 ResultSet rs = ps.executeQuery();
			 while (rs.next()) {
	                services.add(new Service(rs.getString("serviceID"), rs.getString("serviceTypeID"), rs.getString("serviceName"), rs.getInt("servicePrice"), rs.getInt("serviceDuration")));
			 }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return services;

    }
    
    private void filterHairCut() {
        ObservableList<Service> allServices = loadDataToTable(); 
        ObservableList<Service> filterServices = FXCollections.observableArrayList();
        
        if (hairCutCheck.isSelected()) {
            filterServices.addAll(allServices.filtered(service -> service.getServiceTypeID().equals("ST001")));
        }
        if (hairPermingCheck.isSelected()) {
            filterServices.addAll(allServices.filtered(service -> service.getServiceTypeID().equals("ST002")));
        }
        if (hairColoringCheck.isSelected()) {
            filterServices.addAll(allServices.filtered(service -> service.getServiceTypeID().equals("ST003")));
        }
        if (hairTreatmentCheck.isSelected()) {
        	filterServices.addAll(allServices.filtered(service -> service.getServiceTypeID().equals("ST004")));
        }
        if (hairTattooCheck.isSelected()) {
            filterServices.addAll(allServices.filtered(service -> service.getServiceTypeID().equals("ST005")));
        }

        if (filterServices.isEmpty()) {
            filterServices.addAll(allServices);
        }

        serviceTable.setItems(filterServices);
    }
    
    private void handleAddButton() {
        Service selectedService = serviceTable.getSelectionModel().getSelectedItem();
        
        LocalDate date = reservationDate.getValue();
        String time = reservationTime.getText();
        
        if (selectedService == null) {
        	showAlert(AlertType.ERROR, "Error", "Error Reservation" , "There is no service selected");
        	return;
        }

        if (date == null) {
            showAlert(AlertType.ERROR, "Error", "Error Reservation" , "Reservation Date cannot be empty");
            return;
        }
        
        if (time.isEmpty()) {
        	showAlert(AlertType.ERROR, "Error", "Error Reservation" , "Reservation Time cannot be empty");
            return;
		}
        

        try {
            startTime = LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"));
            endTime = startTime.plusMinutes(selectedService.getServiceDuration());
            
            LocalTime openTime = LocalTime.of(9, 0);
            LocalTime closeTime = LocalTime.of(21, 0);

            if (endTime.isAfter(closeTime)) {
                showAlert(AlertType.ERROR, "Error", "Error Reservation" , "Reservation time is over the Barber's open hours");
                return;
            }

            if (startTime.isBefore(LocalTime.of(9, 0)) || startTime.isAfter(LocalTime.of(21, 0))) {
                showAlert(AlertType.ERROR, "Error", "Error Reservation" , "Reservation Time must be between 09:00 - 21:00");
                return;
            }

            if (date.isBefore(LocalDate.now())) {
                showAlert(AlertType.ERROR, "Error", "Error Reservation" , "Reservation Date invalid");
                return;
            }
            
            LocalDate ReservationDate = reservationDate.getValue();
        	LocalTime StartReservationTime = LocalTime.parse(reservationTime.getText(), DateTimeFormatter.ofPattern("HH:mm"));
        	
        	Connection conn = ConnectSQL.getInstance().getConnection();
     
        	int totalServiceDuration = 0;
        	for (String serviceName : reservationList.getItems()) {
    	        String query = "SELECT ServiceDuration FROM msservice WHERE ServiceName = ?";
    	        try (PreparedStatement ps = conn.prepareStatement(query)) {
    	            ps.setString(1, serviceName);
    	            ResultSet rs = ps.executeQuery();
    	            if (rs.next()) {
    	                totalServiceDuration += rs.getInt("ServiceDuration");
    	            }
    	        } catch (SQLException e) {
    	            e.printStackTrace();
    	            return;
    	        }
    	    }
        	
    	    LocalTime EndReservationTime = StartReservationTime.plusMinutes(totalServiceDuration);

    	    String query = "SELECT StartReservationTime, EndReservationTime FROM reservationheader WHERE ReservationDate = ?";
    	    try (PreparedStatement ps = conn.prepareStatement(query)) {
    	        ps.setDate(1, Date.valueOf(ReservationDate));
    	        ResultSet rs = ps.executeQuery();

    	        while (rs.next()) {
    	            LocalTime existingStartTime = rs.getTime("StartReservationTime").toLocalTime();
    	            LocalTime existingEndTime = rs.getTime("EndReservationTime").toLocalTime();

    	            boolean checkReserveDB = !(EndReservationTime.isBefore(existingStartTime) || StartReservationTime.isAfter(existingEndTime));

    	            if (checkReserveDB) {
    	            	showAlert(AlertType.ERROR, "Error", "Error Reservation" , "Reservation time is already reserved by someone else");
    	                return;
    	            }

    	        }
    	    } catch (SQLException e) {
    	        e.printStackTrace();
    	        return;
    	    }


        } catch (DateTimeParseException ex) {
            showAlert(AlertType.ERROR, "Error", "Error Reservation" , "Invalid time format");
            return;
        }

        reservationList.getItems().add(selectedService.getServiceName());
        reservationDate.setDisable(true);
        reservationTime.setDisable(true);
        showAlert(AlertType.INFORMATION, "Message", "Service added" , "Service successfully added");
    }

    private void handleCancelButton() {
    	
    	String selectedService = reservationList.getSelectionModel().getSelectedItem();
    	
    	if (selectedService == null) {
	        showAlert(AlertType.ERROR, "Error", "Error Cancellation" , "No service selected");
	        return;
	    }

	    reservationList.getItems().remove(selectedService);

	    if (reservationList.getItems().isEmpty()) {
	        reservationDate.setDisable(false);
	        reservationTime.setDisable(false);
	    }

	    showAlert(AlertType.INFORMATION, "Message", "Cancellation Success" , "Service successfully canceled");

    	    
    }

    private void handleReserveButton() {
    	
	    if (reservationList.getItems().isEmpty()) {
	        showAlert(AlertType.ERROR,"Error", "Error Reservation" ,"There is no service selected");
	        return;
	    }

	    if (reservationDate.getValue() == null) {
	        showAlert(AlertType.ERROR, "Error", "Error Reservation" ,"Reservation date cannot be empty");
	        return;
	    }
	    
	    if (reservationTime.getText().isEmpty()) {
	    	showAlert(AlertType.ERROR, "Error", "Error Reservation" ,"Reservation time cannot be empty");
	        return;
		}
	    
	    showPopup(primaryStage);
	   
    }
    
    private void showPopup(Stage userStage) {
        popupWindow = new Window("Reserve confirmation");
        popupWindow.setPrefSize(300, 300);

        messageLabel = new Label("Are you sure you want to reserve?");
        messageLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");

        yesButton = new Button("Yes");

        noButton = new Button("No");

        buttonBar = new HBox(10, yesButton, noButton);
        buttonBar.setAlignment(Pos.CENTER);

        content = new VBox(20, messageLabel, buttonBar);
        content.setPadding(new Insets(20));
        content.setAlignment(Pos.CENTER);
        content.setStyle("-fx-background-color: #add8e6;");

        popupWindow.setContentPane(content);

        root = new StackPane(popupWindow);
        popupScene = new Scene(root, 300, 300);

        Stage popupStage = new Stage();
        popupStage.setScene(popupScene);
        popupStage.initOwner(userStage);
        popupStage.setTitle("Reserve Confirmation Pop-Up");
        popupStage.show();
        
        yesButton.setOnAction(e -> {
        	
        	String ReservationID = generateReservationID();
            String UserID = user.getUserID();
            LocalDate ReservationDate = reservationDate.getValue();
            LocalTime StartReservationTime = LocalTime.parse(reservationTime.getText(), DateTimeFormatter.ofPattern("HH:mm"));
            
            int totalServiceDuration = 0;
            Connection conn = ConnectSQL.getInstance().getConnection();
            for (String serviceName : reservationList.getItems()) {
                String query = "SELECT ServiceDuration FROM msservice WHERE ServiceName = ?";
                try (PreparedStatement ps = conn.prepareStatement(query)) {
                    ps.setString(1, serviceName);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        totalServiceDuration += rs.getInt("ServiceDuration");
                    }
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    return;
                }
            }
            LocalTime EndReservationTime = StartReservationTime.plusMinutes(totalServiceDuration);

            String ReservationStatus = "In progress";

            if (createReservation(ReservationID, UserID, ReservationDate, StartReservationTime, EndReservationTime, ReservationStatus)) {
                createReservationDetail(ReservationID);
            }

            showAlert(AlertType.INFORMATION, "Message", "Reservation Success" , "Service successfully reserved");
            reservationList.getItems().clear();
            reservationDate.setDisable(false);
            reservationTime.setDisable(false);
        	
        	popupWindow.close();
        	((Stage) popupWindow.getScene().getWindow()).close();
        });
        
        noButton.setOnAction(e -> {
        	popupWindow.close();
        	((Stage) popupWindow.getScene().getWindow()).close();
        });
    }

    // INI TAMBAHIN HEADERTEXT
    private void showAlert(AlertType alertType, String title, String headerText, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void createReservationDetail(String reservationID) {
    	String query = "INSERT INTO reservationdetail (ReservationID, ServiceID) VALUES (?, ?)";
    	Connection conn= ConnectSQL.getInstance().getConnection();
    	
    	try (PreparedStatement ps = conn.prepareStatement(query)){
    		for (String serviceName : reservationList.getItems()) {
    			
    			String serviceID = null;
                String querys = "SELECT ServiceID FROM msservice WHERE ServiceName = ?";
                try (PreparedStatement pstmt = conn.prepareStatement(querys)) {
                    pstmt.setString(1, serviceName);
                    ResultSet rs = pstmt.executeQuery();
                    if (rs.next()) {
                        serviceID = rs.getString("ServiceID");
                    }
                }

                if (serviceID != null) {
                    ps.setString(1, reservationID);
                    ps.setString(2, serviceID);
                    ps.executeUpdate();
                } else {
                	return;
                }
    		}
               
    		
    		
		} catch (Exception e) {
			// TODO: handle exception
		}
    }
    
    private boolean createReservation(String reservationID, String userID, LocalDate reservationDate, LocalTime startReservationTime, LocalTime endReservationTime, String reservationStatus) {
    	
    	String query = "INSERT INTO reservationheader (ReservationID, UserID, ReservationDate, StartReservationTime, EndReservationTime, ReservationStatus) VALUES (?, ?, ?, ?, ?, ?)";

    	Connection conn= ConnectSQL.getInstance().getConnection();
    	try (PreparedStatement ps = conn.prepareStatement(query)){
    		ps.setString(1, reservationID);
    		ps.setString(2, userID);
    		ps.setDate(3, Date.valueOf(reservationDate));
    		ps.setTime(4, Time.valueOf(startReservationTime));
    		ps.setTime(5, Time.valueOf(endReservationTime));
    		ps.setString(6, reservationStatus);
    		 
    		int rowsAffected = ps.executeUpdate();
	        return rowsAffected > 0; 

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	 
    	 
    	 return false;
    	
    }
    

    private String generateReservationID() {
    	
        String prefix = "RS"; 
        int idLength = 3; 
        String lastID = null;

        try {
        	Connection conn= ConnectSQL.getInstance().getConnection();
            String query = "SELECT ReservationID FROM reservationheader ORDER BY ReservationID DESC LIMIT 1";
            PreparedStatement statement = conn.prepareStatement(query);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                lastID = rs.getString("ReservationID");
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

        String numericPart = lastID.substring(prefix.length()); 
        int lastNumber = Integer.parseInt(numericPart); 

        int newNumber = lastNumber + 1;
        return prefix + String.format("%0" + idLength + "d", newNumber);
    
    }
    
    
    public GridPane getRoot() {
        return gp;
    }
}
