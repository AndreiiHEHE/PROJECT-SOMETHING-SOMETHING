package application;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.scene.layout.*;
import javafx.stage.Stage;


public class Main extends Application {
	
	private Background createBackground() {

	    Image image = new Image(
	        getClass().getResource("/images/bgmoving.gif").toExternalForm()
	    );

	    BackgroundSize bgSize = new BackgroundSize(
	        100, 100, true, true, false, true
	    );

	    BackgroundImage bg = new BackgroundImage(
	        image,
	        BackgroundRepeat.NO_REPEAT,
	        BackgroundRepeat.NO_REPEAT,
	        BackgroundPosition.CENTER,
	        bgSize
	    );

	    return new Background(bg);
	}
	
	public static void main(String[] args) {
		launch(args);
	}
	
	private void makeWindowFullscreen(Stage stage) {
	    stage.setMaximized(true);
	    stage.setResizable(false);

	    stage.setFullScreenExitHint("");
	    stage.setFullScreenExitKeyCombination(null);
	}
	
	
	@Override
	public void start(Stage stage) {
		BorderPane root = new BorderPane();
		
		    root.setBackground(createBackground());
		
		
			Image startgif = new Image(getClass().getResource("/images/start.gif").toExternalForm());
			Image infogif = new Image (getClass().getResource("/images/info.gif").toExternalForm());
			Image Moregif = new Image (getClass().getResource("/images/More.gif").toExternalForm());
			Image Quitgif = new Image (getClass().getResource("/images/Quit.gif").toExternalForm());

			ImageView startView = new ImageView(startgif);
			startView.setFitWidth(200);
			startView.setFitHeight(50);
			
			ImageView infoView = new ImageView(infogif);
			infoView.setFitWidth(200);
			infoView.setFitHeight(50);
			
			ImageView MoreView = new ImageView(Moregif);
			MoreView.setFitWidth(200);
			MoreView.setFitHeight(50);
			
			ImageView QuitView = new ImageView(Quitgif);
			QuitView.setFitWidth(200);
			QuitView.setFitHeight(50);

			Button b1 = new Button();
			b1.setGraphic(startView);
			
			b1.setStyle(
				    "-fx-background-color: transparent;" +
				    "-fx-border-color: transparent;"
				);
			Button b2 = new Button();
			b2.setGraphic(infoView);
			b2.setStyle(
				    "-fx-background-color: transparent;" +
				    "-fx-border-color: transparent;"
				);
			
			Button b3 = new Button();
			b3.setGraphic(MoreView);
			b3.setStyle(
				    "-fx-background-color: transparent;" +
				    "-fx-border-color: transparent;"
				);

			Button b4 = new Button();
			b4.setGraphic(QuitView);
			b4.setStyle(
				    "-fx-background-color: transparent;" +
				    "-fx-border-color: transparent;"
				);
		
			// TITLE PART NATIN
			Label title = new Label("PROJECT HAIL PLANE");
			StackPane topPane = new StackPane(title);
			title.setFont(Font.font("Times New Roman", 100));
			title.setStyle("-fx-text-fill: Black;");
			root.setTop(topPane);
		
			
		b1.setMaxWidth(200);
		b2.setMaxWidth(200);
		b3.setMaxWidth(200);
		b4.setMaxWidth(200);
		
		
		VBox menu = new VBox(10);
		menu.setAlignment(Pos.CENTER);
		menu.getChildren().addAll(b1, b2, b3, b4);
		root.setCenter(menu);		
		
		
		b1.setOnAction(e -> {

		    Stage W1 = new Stage();
		    
		    //"BACK" CODE TO
		    Image backGif = new Image(getClass().getResource("/images/Back.gif").toExternalForm());

		    ImageView backView = new ImageView(backGif);
		    backView.setFitWidth(150);
		    backView.setFitHeight(50);

		    Button back = new Button();
		    back.setGraphic(backView);

		    back.setStyle(
		        "-fx-background-color: transparent;" +
		        "-fx-border-color: transparent;" +
		        "-fx-padding: 0;"
		    );
		    BorderPane layout = new BorderPane();
		    layout.setBackground(createBackground());

		 // CENTER text
		 VBox centerBox = new VBox(new Label("INSERT NATIN UNG GAME HERE"));
		 centerBox.setAlignment(Pos.CENTER);
		 layout.setCenter(centerBox);

		 // BOTTOM back button
		 layout.setBottom(back);
		 BorderPane.setAlignment(back, Pos.BOTTOM_RIGHT);	 
		 Scene scene = new Scene(layout, 300, 200);

		    W1.setTitle("Second Window");
		    W1.setScene(scene);

		    makeWindowFullscreen(W1);
		   // Eto for actions sa back 
		    back.setOnAction(ev -> {
		    	W1.close();
		    	stage.show();
		    });
		    
		    stage.hide();
		    
		    W1.show();
		});
		
		b2.setOnAction(e ->{
			  Stage W2 = new Stage();
			  

			    
			    //"BACK" CODE TO
			    Image backGif = new Image(getClass().getResource("/images/Back.gif").toExternalForm());

			    ImageView backView = new ImageView(backGif);
			    backView.setFitWidth(150);
			    backView.setFitHeight(50);

			    Button back = new Button();
			    back.setGraphic(backView);

			    back.setStyle(
			        "-fx-background-color: transparent;" +
			        "-fx-border-color: transparent;" +
			        "-fx-padding: 0;"
			    );
			    //INSTRUCTIONS CODE TO
			    Image UIGif = new Image(getClass().getResource("/images/instructionsUI.gif").toExternalForm());

			    ImageView UIView = new ImageView(UIGif);
			    
			    BorderPane layout = new BorderPane();
			    layout.setBackground(createBackground());
			    
			    VBox centerBox = new VBox(10);
			    centerBox.setAlignment(Pos.CENTER);

			    centerBox.getChildren().addAll(
			        UIView
			    );
			    
			    UIView.setFitWidth(576);
			    UIView.setFitHeight(324);
			    UIView.setPreserveRatio(true);

			    layout.setCenter(centerBox);
			    centerBox.setAlignment(Pos.CENTER);
			    layout.setCenter(centerBox);

			// ETO FOR BACK
			 layout.setBottom(back);
			 BorderPane.setAlignment(back, Pos.BOTTOM_RIGHT);
			 
			 Scene scene = new Scene(layout, 300, 200);
			    W2.setTitle("Second Window");
			    W2.setScene(scene);

			    makeWindowFullscreen(W2);
			    
			    // Eto for actions sa back 
			    back.setOnAction(ev -> {
			    	W2.close();
			    	stage.show();
			    });
			    
			    stage.hide();
			    


			    W2.show();
			});
		//MORE
		b3.setOnAction(e ->{
			  Stage W3 = new Stage();
			  
			  Image morebgGif = new Image(getClass().getResource("/images/moreUI.gif").toExternalForm());
			  ImageView morebgView = new ImageView(morebgGif);
			  
			 morebgView.setPreserveRatio(false);
			  
			    //"BACK" CODE TO
			    Image backGif = new Image(getClass().getResource("/images/Back.gif").toExternalForm());

			    ImageView backView = new ImageView(backGif);
			    backView.setFitWidth(150);
			    backView.setFitHeight(50);

			    Button back = new Button();
			    back.setGraphic(backView);

			    back.setStyle(
			        "-fx-background-color: transparent;" +
			        "-fx-border-color: transparent;" +
			        "-fx-padding: 0;"
			    );
			  
			   
			    BorderPane layout = new BorderPane();

			    VBox centerBox = new VBox(10);
			    centerBox.setAlignment(Pos.CENTER);
			    layout.setCenter(centerBox);
				
				 layout.setBottom(back);
				 BorderPane.setAlignment(back, Pos.BOTTOM_RIGHT);
				 
				 StackPane vroot = new StackPane();
				 vroot.getChildren().addAll(morebgView, layout);

				 Scene scene = new Scene(vroot, 800, 600);
				 
				 // PARA MA FILL UNG WINDOW
				 morebgView.fitWidthProperty().bind(scene.widthProperty());
				 morebgView.fitHeightProperty().bind(scene.heightProperty());


			    W3.setTitle("Second Window");
			    W3.setScene(scene);

			    makeWindowFullscreen(W3);
			    
			    // Eto for actions sa back 
			    back.setOnAction(ev -> {
			    	W3.close();
			    	stage.show();
			    });
			    
			    stage.hide();
			    

			    W3.show();
			});
		
		b4.setOnAction(e ->{
		   stage.close();
	});
		
		
		
		Scene scene = new Scene(root);
		stage.setScene(scene);

		makeWindowFullscreen(stage);

		stage.show();
	}
	
	
}
