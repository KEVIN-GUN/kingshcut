package adminBar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Service;
import util.ConnectSQL;

public class ServiceManagementPage{
	
	private Stage primaryStage;
	Label title, list, name, type, price, duration;
    TableView serviceTable;
    TextField serviceNameField, servicePriceField, serviceDurationField;
    ComboBox<String> serviceTypeComboBox;
    Button addButton, updateButton, deleteButton;
    GridPane gpLeft, gpRight;
    VBox vname, vtype, vprice, vduration, vBoxRight;
    HBox hBox;
    GridPane gp;
    private Scene scene;

    public ServiceManagementPage(Stage primaryStage) {
    	this.primaryStage = primaryStage;
        InitializeComponents();
        Design();
    }

    private void InitializeComponents() {
    	title = new Label("Service Management");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        list = new Label("Service List");
        list.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        name = new Label("Service Name");
        type = new Label("Service Type");
        price = new Label("Service Price");
        duration = new Label("Service Duration");
    	
        serviceTable = new TableView<>();
        TableColumn serviceIDCol = new TableColumn<>("Service ID");
        serviceIDCol.setCellValueFactory(new PropertyValueFactory<>("serviceID"));
        serviceIDCol.setPrefWidth(100);

        TableColumn serviceTypeIDCol = new TableColumn<>("Service Type ID");
        serviceTypeIDCol.setCellValueFactory(new PropertyValueFactory<>("serviceTypeID"));
        serviceTypeIDCol.setPrefWidth(120);

        TableColumn serviceNameCol = new TableColumn<>("Service Name");
        serviceNameCol.setCellValueFactory(new PropertyValueFactory<>("serviceName"));
        serviceNameCol.setPrefWidth(180);

        TableColumn servicePriceCol = new TableColumn<>("Service Price");
        servicePriceCol.setCellValueFactory(new PropertyValueFactory<>("servicePrice"));
        servicePriceCol.setPrefWidth(120);

        TableColumn serviceDurationCol = new TableColumn<>("Service Duration");
        serviceDurationCol.setCellValueFactory(new PropertyValueFactory<>("serviceDuration"));
        serviceDurationCol.setPrefWidth(120);

        serviceTable.getColumns().addAll(serviceIDCol, serviceTypeIDCol, serviceNameCol, servicePriceCol, serviceDurationCol);
        serviceTable.setItems(loadDataToTable());
        serviceTable.setOnMouseClicked(event -> {
        	Service selectedService = (Service) serviceTable.getSelectionModel().getSelectedItem();
        	
        	serviceNameField.setText(selectedService.getServiceName());
            serviceTypeComboBox.setValue(getServiceTypeName(selectedService.getServiceTypeID())); // Create mapping method
            servicePriceField.setText(String.valueOf(selectedService.getServicePrice()));
            serviceDurationField.setText(String.valueOf(selectedService.getServiceDuration()));
        	
        });

        serviceNameField = new TextField();
        serviceNameField.setPromptText("Input service name here");
        serviceNameField.setPrefWidth(250);

        serviceTypeComboBox = new ComboBox<>();
        serviceTypeComboBox.setItems(FXCollections.observableArrayList("Haircut", "Hair Perming", "Hair Coloring", "Hair Treatment", "Hair Tattoo"));
        serviceTypeComboBox.setPromptText("Haircut");
        serviceTypeComboBox.setPrefWidth(125);

        servicePriceField = new TextField();
        servicePriceField.setPromptText("Input service price here");
        servicePriceField.setPrefWidth(250);

        serviceDurationField = new TextField();
        serviceDurationField.setPromptText("Input service duration here");
        serviceDurationField.setPrefWidth(250);

        addButton = new Button("Add");
        addButton.setPrefWidth(250);
        addButton.setPrefHeight(30);
        addButton.setOnMouseClicked(event ->{
        	handleAddButton();
        });

        updateButton = new Button("Update");
        updateButton.setPrefWidth(250);
        updateButton.setPrefHeight(30);
        updateButton.setOnMouseClicked(event -> {
        	handleUpdateButton();
        });
        
        deleteButton = new Button("Delete");
        deleteButton.setPrefWidth(250);
        deleteButton.setPrefHeight(30);
        deleteButton.setOnMouseClicked(event -> {
        	handleDeleteButton();
        });
        
        vname = new VBox(name, serviceNameField);
        vtype = new VBox(type, serviceTypeComboBox);
        vprice = new VBox(price, servicePriceField);
        vduration = new VBox(duration, serviceDurationField);
        vBoxRight = new VBox(10);
        hBox = new HBox(20);
        
        gp = new GridPane();
    }

    private void Design() {
    	vBoxRight.getChildren().addAll(vname, vtype, vprice, vduration, addButton, updateButton, deleteButton);
    	
		hBox.getChildren().addAll(serviceTable, vBoxRight);
    	
        gp.add(title, 0, 0);
        gp.add(list, 0, 1);
        gp.add(hBox, 0, 2);
        
        gp.setPadding(new Insets(20));
        gp.setVgap(10);
    }
    
    private void handleAddButton() {
    	
    	String serviceName = serviceNameField.getText();
    	String serviceType = serviceTypeComboBox.getValue();
    	String servicePrice = servicePriceField.getText();
    	String serviceDuration = serviceDurationField.getText();
    	
    	if (serviceName.isEmpty()) {
			showAlert(AlertType.ERROR, "Error", "Error", "Service name cannot be empty");
			return;
		}
    	
    	if (serviceType == null) {
    		showAlert(AlertType.ERROR, "Error", "Error", "Service type not yet choose");
			return;
		}
    	
    	if (servicePrice.isEmpty()) {
			showAlert(AlertType.ERROR, "Error", "Error", "Service price cannot be empty");
			return;
		}
    	
    	if (serviceDuration.isEmpty()) {
			showAlert(AlertType.ERROR, "Error", "Error", "Service duration cannot be empty");
			return;
		}
    	
    	Connection conn = ConnectSQL.getInstance().getConnection();
    	String query = "SELECT * FROM msservice WHERE ServiceName = ?";
    	
    	try {
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, serviceName);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				showAlert(AlertType.ERROR, "Error", "Error", "Service already exist");
				return;
			}else {
				String querys = "INSERT INTO msservice (ServiceID, ServiceTypeID, ServiceName, ServicePrice, ServiceDuration) VALUES (?, ?, ?, ?, ?)";
				
				try {
					PreparedStatement pstmt = conn.prepareStatement(querys);
					pstmt.setString(1, generateServiceID());
					pstmt.setString(2, getServiceTypeID(serviceType));
					pstmt.setString(3, serviceName);
					pstmt.setInt(4, Integer.parseInt(servicePrice));
					pstmt.setInt(5, Integer.parseInt(serviceDuration));
					
					pstmt.executeUpdate();
					showAlert(AlertType.INFORMATION, "Message", "Success", "Service is successfully added");
					serviceTable.setItems(loadDataToTable());
					
				} catch (Exception e) {
					// TODO: handle exception
				}
				
				
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    private void handleUpdateButton() {
    	Service selectedService = (Service) serviceTable.getSelectionModel().getSelectedItem();
    	
    	if (selectedService == null) {
			showAlert(AlertType.ERROR, "Error", "Error", "There is no service selected");
			return;
		}else {
			String serviceName = serviceNameField.getText();
	    	String serviceType = serviceTypeComboBox.getValue();
	    	String servicePrice = servicePriceField.getText();
	    	String serviceDuration = serviceDurationField.getText();
	    	
	    	if (serviceName.isEmpty()) {
				showAlert(AlertType.ERROR, "Error", "Error", "Service name cannot be empty");
				return;
			}
	    	
	    	if (serviceType == null) {
	    		showAlert(AlertType.ERROR, "Error", "Error", "Service type not yet choose");
				return;
			}
	    	
	    	if (servicePrice.isEmpty()) {
				showAlert(AlertType.ERROR, "Error", "Error", "Service price cannot be empty");
				return;
			}
	    	
	    	if (serviceDuration.isEmpty()) {
				showAlert(AlertType.ERROR, "Error", "Error", "Service duration cannot be empty");
				return;
			}
	    	
	    	Connection conn = ConnectSQL.getInstance().getConnection();
	    	String query = "SELECT * FROM msservice WHERE ServiceName = ? AND ServiceID != ?";
	    	
	    	try {
	    		PreparedStatement ps = conn.prepareStatement(query);
				ps.setString(1, serviceName);
				ps.setString(2, selectedService.getServiceID());
				ResultSet rs = ps.executeQuery();
				
				if (rs.next()) {
					showAlert(AlertType.ERROR, "Error", "Error", "Service already exist");
				}else {
					String querys = "UPDATE msservice SET ServiceTypeID = ?, ServiceName = ?, ServicePrice = ?, ServiceDuration = ? WHERE ServiceID = ?";
					
					try {
						PreparedStatement pstmt = conn.prepareStatement(querys);
						pstmt.setString(1, getServiceTypeID(serviceType));
	                    pstmt.setString(2, serviceName);
	                    pstmt.setInt(3, Integer.parseInt(servicePrice));
	                    pstmt.setInt(4, Integer.parseInt(serviceDuration));
	                    pstmt.setString(5, selectedService.getServiceID());
	                    pstmt.executeUpdate();
	                    
	                    showAlert(AlertType.INFORMATION, "Message", "Success", "Service is successfully updated");
						serviceTable.setItems(loadDataToTable());
						
					} catch (Exception e) {
						// TODO: handle exception
					}
				}
				
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
    }
    
    private void handleDeleteButton() {
Service selectedService = (Service) serviceTable.getSelectionModel().getSelectedItem();
    	
    	if (selectedService == null) {
			showAlert(AlertType.ERROR, "Error", "Error", "There is no service selected");
			return;
		}else {
			Connection conn = ConnectSQL.getInstance().getConnection();
	    	String query = "DELETE FROM msservice WHERE ServiceID = ?";
	    	
	    	try {
	    		PreparedStatement ps = conn.prepareStatement(query);
				ps.setString(1, selectedService.getServiceID());
				ps.executeUpdate();
				
				showAlert(AlertType.INFORMATION, "Message", "Success", "Service is successfully deleted");
				serviceTable.setItems(loadDataToTable());
				
			} catch (Exception e) {
				// TODO: handle exception
			}
	    	
		}
    }
    
    private String generateServiceID() {
    	
        String prefix = "SV"; 
        int idLength = 3; 
        String lastID = null;

        try {
        	Connection conn= ConnectSQL.getInstance().getConnection();
            String query = "SELECT ServiceID FROM msservice ORDER BY ServiceID DESC LIMIT 1";
            PreparedStatement statement = conn.prepareStatement(query);
            ResultSet rs = statement.executeQuery();

            if (rs.next()) {
                lastID = rs.getString("ServiceID");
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
    
    private void showAlert(AlertType alertType, String title, String headerText, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private String getServiceTypeID(String serviceTypeName) {
        String serviceTypeID = null;
        Connection conn = ConnectSQL.getInstance().getConnection();
        
        String query = "SELECT ServiceTypeID FROM msServiceType WHERE ServiceTypeName = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, serviceTypeName);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                serviceTypeID = rs.getString("ServiceTypeID");
            }
        } catch (SQLException e) {
        	// TODO: handle exception
        }
        
        return serviceTypeID;
    }

    
    private String getServiceTypeName(String serviceTypeID) {
    	
    	String serviceTypeName = null;
    	String query = "SELECT ServiceTypeName FROM msservicetype WHERE ServiceTypeID = ?";
    	Connection conn = ConnectSQL.getInstance().getConnection();
    	
    	try {
    		PreparedStatement ps = conn.prepareStatement(query);
    		ps.setString(1, serviceTypeID);
    		ResultSet rs = ps.executeQuery();
    		
    		if (rs.next()) {
				serviceTypeName = rs.getString("ServiceTypeName");
			}
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		return serviceTypeName;
    	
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
    
    public GridPane getRoot() {
        return gp;
    }

}