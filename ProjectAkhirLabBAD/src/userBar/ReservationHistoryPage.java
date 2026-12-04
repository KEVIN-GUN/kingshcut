package userBar;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Reservation;
import model.User;
import util.ConnectSQL;

public class ReservationHistoryPage implements EventHandler<ActionEvent>{

    private Stage primaryStage;
    VBox vBoxLeft, vBoxRight;
    Label titleLabel, reservationListLabel, idLabel, dateLabel, startTimeLabel, endTimeLabel, statusLabel;
    TableView<Reservation> reservationTable;
    Button cancelButton;
    GridPane gp;
    private Scene scene;
    private User user;

    public ReservationHistoryPage(Stage primaryStage, User user) {
        this.primaryStage = primaryStage;
        this.user=user;
        InitializeComponents();
        Design();

    }

    private void InitializeComponents() {
        titleLabel = new Label(user.getUsername() + "'s Reservation");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        reservationListLabel = new Label("Reservation History");
        reservationListLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        reservationTable = new TableView<>();
        TableColumn idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("reservationID"));
        idColumn.setPrefWidth(100);

        TableColumn dateColumn = new TableColumn<>("Date");
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("reservationDate"));
        dateColumn.setPrefWidth(100);

        TableColumn startTimeColumn = new TableColumn<>("Start Time");
        startTimeColumn.setCellValueFactory(new PropertyValueFactory<>("startReservationTime"));
        startTimeColumn.setPrefWidth(100);

        TableColumn endTimeColumn = new TableColumn<>("End Time");
        endTimeColumn.setCellValueFactory(new PropertyValueFactory<>("endReservationTime"));
        endTimeColumn.setPrefWidth(100);

        TableColumn statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("reservationStatus"));
        statusColumn.setPrefWidth(100);

        reservationTable.getColumns().addAll(idColumn, dateColumn, startTimeColumn, endTimeColumn, statusColumn);
        reservationTable.setItems(loadDataToTable());
        reservationTable.setOnMouseClicked(event -> {
        	Reservation selectedReservation = reservationTable.getSelectionModel().getSelectedItem();

            if (selectedReservation != null) {
                idLabel.setText("ID: " + selectedReservation.getReservationID());
                dateLabel.setText("Date: " + selectedReservation.getReservationDate());
                startTimeLabel.setText("Start Time: " + selectedReservation.getStartReservationTime());
                endTimeLabel.setText("End Time: " + selectedReservation.getEndReservationTime());
                statusLabel.setText("Status: " + selectedReservation.getReservationStatus());
            }
        });

        idLabel = new Label("ID: ");
        idLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        dateLabel = new Label("Date: ");
        dateLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        startTimeLabel = new Label("Start Time: ");
        startTimeLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        endTimeLabel = new Label("End Time: ");
        endTimeLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        statusLabel = new Label("Status: ");
        statusLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        cancelButton = new Button("Cancel");
        cancelButton.setPrefWidth(250);
        cancelButton.setOnAction(this);
        
        vBoxLeft = new VBox(10);
        vBoxRight = new VBox();
        
        gp = new GridPane();
    }

    private void Design() {
        
        vBoxLeft.getChildren().addAll(titleLabel, reservationListLabel, reservationTable);
        vBoxLeft.setPadding(new Insets(10));
        
        vBoxRight.getChildren().addAll(idLabel, dateLabel, startTimeLabel, endTimeLabel, statusLabel, cancelButton);
        vBoxRight.setPadding(new Insets(150, 0, 0, 10));
        
        gp.add(vBoxLeft, 0, 0);
        gp.add(vBoxRight, 1, 0);
    }
    
    private ObservableList<Reservation> loadDataToTable() { 
        ObservableList<Reservation> reserve = FXCollections.observableArrayList();
        
        String query = "SELECT ReservationID, UserID, ReservationDate, StartReservationTime, EndReservationTime, ReservationStatus FROM reservationheader WHERE UserID = ? ";
        Connection conn = ConnectSQL.getInstance().getConnection();
        
        try {
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, user.getUserID());
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				reserve.add(new Reservation(rs.getString("reservationID"), rs.getString("userID"),rs.getDate("reservationDate").toLocalDate(), rs.getTime("startReservationTime").toLocalTime(), rs.getTime("endReservationTime").toLocalTime(), rs.getString("reservationStatus")));
			 }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return reserve;

    }
    
    private void showAlert(AlertType alertType, String title, String headerText, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(message);
        alert.showAndWait();
    }
 
    @Override
    public void handle(ActionEvent event) {
    	// TODO Auto-generated method stub
    	if (event.getSource() == cancelButton) {
    		Reservation selectedReservation = reservationTable.getSelectionModel().getSelectedItem();

    	    if (selectedReservation == null) {
    	        showAlert(AlertType.ERROR, "Error", "Error Cancellation" , "No reservation selected");
    	        return;
    	    }

    	    String currentStatus = selectedReservation.getReservationStatus();
    	    if ("Cancelled".equals(currentStatus)) {
    	        showAlert(AlertType.ERROR, "Error", "Error Cancellation", "Reservation is already cancelled");
    	        return;
    	    }
    	    
    	    if ("Finished".equals(currentStatus)) {
    	        showAlert(AlertType.ERROR, "Error", "Error Cancellation", "Cannot cancel finished reservation");
    	        return;
    	    }
    	    
    	    if ("In progress".equals(currentStatus)) {
                String Query = "UPDATE reservationheader SET ReservationStatus = 'Cancelled' WHERE ReservationID = ?";
                Connection conn = ConnectSQL.getInstance().getConnection();

                try {
                    PreparedStatement ps = conn.prepareStatement(Query);
                    ps.setString(1, selectedReservation.getReservationID());
                    int rowsAffected = ps.executeUpdate();

                    if (rowsAffected > 0) {
                        showAlert(AlertType.INFORMATION, "Message", "Cancellation Success", "Your reservation is successfully cancelled");
                        selectedReservation.setReservationStatus("Cancelled");
                        reservationTable.refresh();
                        
                        idLabel.setText("ID: " + selectedReservation.getReservationID());
                        dateLabel.setText("Date: " + selectedReservation.getReservationDate());
                        startTimeLabel.setText("Start Time: " + selectedReservation.getStartReservationTime());
                        endTimeLabel.setText("End Time: " + selectedReservation.getEndReservationTime());
                        statusLabel.setText("Status: " + selectedReservation.getReservationStatus());
                    } 
                                        
                } catch (SQLException e) {
                    e.printStackTrace();
                   
                }
            }
    	    

		}
    }

	public GridPane getRoot() {
		return gp;
	}
}
