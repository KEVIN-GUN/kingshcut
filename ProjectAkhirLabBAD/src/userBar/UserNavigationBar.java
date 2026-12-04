package userBar;

import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import main.LoginPage;
import model.User;

public class UserNavigationBar {

    MenuBar userMenu;
    Menu menu;
    MenuItem rsMenu;
    MenuItem crMenu;
    MenuItem logOut;
    BorderPane root;
    private Stage primaryStage;
    private Scene scene;
    private User user;

    public UserNavigationBar(Stage primaryStage,User user) {
        this.primaryStage = primaryStage;
        Initialize();
        this.user= user;
    }

    private void Initialize() {

        userMenu = new MenuBar();
        menu = new Menu("Menu");
        
        rsMenu = new MenuItem("Reserve Service");
        rsMenu.setOnAction(event -> {
            switchToReserveServicePage(); 
        });
        
       
        crMenu = new MenuItem("Customer Reservation");
        crMenu.setOnAction(event -> {
        	switchToReservationHistoryPage();
        });
        
        
        logOut = new MenuItem("Log Out");
        logOut.setOnAction(event -> {
        	new LoginPage(primaryStage);
        });

        userMenu.getMenus().add(menu);
        menu.getItems().addAll(rsMenu, crMenu, logOut);

        root = new BorderPane();
        root.setTop(userMenu); 
        
        scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

  
    private void switchToReserveServicePage() {
        ReserveServicePage reserveServicePage = new ReserveServicePage(primaryStage, user);
        root.setCenter(reserveServicePage.getRoot()); 
    }
    
    private void switchToReservationHistoryPage() {
    	ReservationHistoryPage reservationHistoryPage = new ReservationHistoryPage(primaryStage, user);
    	root.setCenter(reservationHistoryPage.getRoot()); 
    }
    
    
}
