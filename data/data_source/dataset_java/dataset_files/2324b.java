public class GPTCloneBench  {

public void initializeStage (Stage stage) throws Exception  {
	
    URL location = getClass ().getResource ("Main.fxml");
		
    FXMLLoader loader = new FXMLLoader ();
		
    loader.setLocation (location);
		
    loader.setBuilderFactory (new JavaFXBuilderFactory ());
		
    Parent root = (Parent) loader.load (location.openStream ());
		
    Scene scene = new Scene (root);
		
    stage.setScene (scene);
		
    MainController controller = loader.getController ();
		
    controller.setStage (stage);
		
    controller.showStage ();
		

	}


}