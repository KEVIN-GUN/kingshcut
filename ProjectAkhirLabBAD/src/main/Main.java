package main;

import main.LoginPage;
import userBar.ReserveServicePage;
import userBar.UserNavigationBar;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class Main extends Application{
	
	
	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub
		try {
			
			Screen screen = Screen.getPrimary();

		    Rectangle2D screenBounds = screen.getVisualBounds();

		    primaryStage.setX(screenBounds.getMinX());
		    primaryStage.setY(screenBounds.getMinY());
		    
		    
		    primaryStage.setWidth(screenBounds.getWidth());
		    primaryStage.setHeight(screenBounds.getHeight());
		    primaryStage.centerOnScreen();
	       
	        new LoginPage(primaryStage);
	        
	        primaryStage.setTitle("KingsHcut");
	        primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
		
	}
	

}
