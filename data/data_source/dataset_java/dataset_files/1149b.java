public class GPTCloneBench  {

 public void start(Stage stage) throws Exception  {
	
    URL location = getClass().getResource("Main.fxml");
		
    FXMLLoader loader = new FXMLLoader();
		
    loader.setLocation(location);
		
    loader.setBuilderFactory(new JavaFXBuilderFactory());
		
    Parent root = loader.load(location.openStream());
		
    Scene scene = new Scene(root);
		
    stage.setScene(scene);
		
    MainController mainController = loader.getController();
		
    mainController.setStage(stage);
		
    mainController.showStage();
		
    stage.show();
		

	}


}