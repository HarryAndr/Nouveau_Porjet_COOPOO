package application;
	
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;


public class Main extends Application {
	
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {
		
		//Stage stage = new Stage();
		//root node
		
		//Group root = new Group ();
		Parent root = FXMLLoader.load(getClass().getResource("Main.fxml"));
		//ajout noeud a la scène (Noeud = élément de la scène)
		Scene scene = new Scene(root);//,600,600,Color.BISQUE);
		
		
		//icone de fenetre
		Image icon = new Image("Okita.jpg");
		Image background = new Image("Okita.jpg");
		//scene.getBackground().add(background);
		stage.getIcons().add(icon);
		stage.setTitle("stageDemo"); //Titre fenetre
		
		//Partie CSS
		//une scene
		//scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
		
		//Plusieurs scenes
		String css = this.getClass().getResource("application.css").toExternalForm();
		
		scene.getStylesheets().add(css);
		
		
		//stage.setWidth(420);
		//stage.setHeight(420);
		//stage.setResizable(false);
		//stage.setX(50);
		//stage.setY(50);
		//stage.setFullScreen(true);
		//stage.setFullScreenExitHint("YOU CANT ESCAPE UNLESS YOU PRESS q");
		//stage.setFullScreenExitKeyCombination(KeyCombination.valueOf("q"));
		
		
		//Un texte est un noeud
		//Text text = new Text();
		//text.setText("YEEEEHAAAAH");
		//text.setX(50);
		//text.setY(50);
		//text.setFont(Font.font("Verdana", 50));
		
		//Line line = new Line();
		//line.setStartX(600);
		//line.setStartY(600);
		//line.setEndX(670); 
		//line.setEndY(600);
		//line.setStrokeWidth(10);
		//line.setStroke(Color.GREEN);
		
		//Rectangle rectangle = new Rectangle();
		//rectangle.setX(595);
		//rectangle.setY(595);
		//rectangle.setWidth(110);
		//rectangle.setHeight(10);
		//rectangle.setFill(Color.TRANSPARENT);
		//rectangle.setStroke(Color.BLACK);
		
		//Ajouter LEs éléments en tant que noeud
		//root.getChildren().add(text);
		//root.getChildren().add(line);
		//root.getChildren().add(rectangle);
		
		
		//ajout scene sur stage (scene = ce que la fenetre affiche)
		stage.setScene(scene);
		//affichage stage (stage = fenetre)
		stage.show();
		stage.setFullScreen(true);
		
	}
}
 