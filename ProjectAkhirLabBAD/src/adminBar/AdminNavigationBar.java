package adminBar;

import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import main.LoginPage;
import adminBar.ReservationManagementPage;
import adminBar.ServiceManagementPage;

public class AdminNavigationBar {

	MenuBar userMenu;
	Menu menu;
	MenuItem smMenu; 
	MenuItem rmMenu;
	MenuItem logOut;
	BorderPane root;
	private Stage primaryStage;
	private Scene scene;
	
	public AdminNavigationBar(Stage primaryStage) {
		this.primaryStage=primaryStage;
		Initialize();
	}
	

	private void Initialize() {
		
		userMenu = new MenuBar();
		menu = new Menu("Menu");
		smMenu = new MenuItem("Service Management");  
		smMenu.setOnAction(event ->{
			switchToServiceManagementPage();
		});
		
		rmMenu = new MenuItem("Reservation Management");
		rmMenu.setOnAction(event ->{
			switchToReservationManagementPage();
		});
		
		
		
		logOut = new MenuItem("Log Out");
		logOut.setOnAction(event -> {
			new LoginPage(primaryStage);
	    });
		
		
		userMenu.getMenus().add(menu);
		menu.getItems().addAll(smMenu, rmMenu, logOut);
		
		root = new BorderPane();
		root.setTop(userMenu);
		scene = new Scene(root);
		primaryStage.setScene(scene);
        primaryStage.show();
	}
	
	private void switchToServiceManagementPage() {
        ServiceManagementPage serviceManagementPage = new ServiceManagementPage(primaryStage);
        root.setCenter(serviceManagementPage.getRoot()); 
    }
    
    private void switchToReservationManagementPage() {
    	ReservationManagementPage reservationManagementPage = new ReservationManagementPage(primaryStage);
    	root.setCenter(reservationManagementPage.getRoot()); 
    }


}
