public class GPTCloneBench  {

 public void startApplication (Stage stage) throws Exception  {
	
    URL path = getClass().getResource ("Main.fxml");
		
    FXMLLoader fxmlLoader = new FXMLLoader (path);
		
    fxmlLoader.setBuilderFactory (new JavaFXBuilderFactory ());
		
    Parent rootLayout = (Parent) fxmlLoader.load ();
		
    Scene appScene = new Scene (rootLayout);
		
    stage.setScene (appScene);
		
    MainController appController = fxmlLoader.getController ();
		
    appController.setStage (stage);
		
    appController.showWindow ();
		

	}


}