public class GPTCloneBench  {

public void start (Stage stage) throws Exception  {
	
    FXMLLoader fxmlLoader = new FXMLLoader();
		
    fxmlLoader.setLocation(getClass ().getResource ("Main.fxml"));
		
    Parent root = (Parent) fxmlLoader.load(getClass ().getResource("Main.fxml").openStream());
		
    Scene scene = new Scene (root);
		
    stage.setScene (scene);
		
    MainController mainController = fxmlLoader.getController ();
		
    mainController.setStage (stage);
		
    mainController.showStage ();
		

	}


}