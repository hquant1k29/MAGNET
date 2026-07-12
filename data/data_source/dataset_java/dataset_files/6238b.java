public class GPTCloneBench  {

 public void start(Stage stage) throws Exception {
	
    FXMLLoader loader = new FXMLLoader();
		
    loader.setLocation(getClass().getResource("Main.fxml"));
		
    loader.setBuilderFactory(new JavaFXBuilderFactory());
		
    Parent root = loader.load();
		
    Scene scene = new Scene(root);
		
    stage.setScene(scene);
		
    MainController controller = loader.getController();
		
    controller.setStage(stage);
		
    controller.showStage();
		
    stage.show();
		

	}


}