public class GPTCloneBench  {

 public void start(Stage stage) throws Exception {
	
    try  {
		
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("Main.fxml"));
			
        fxmlLoader.setBuilderFactory(new JavaFXBuilderFactory());
			
        Parent root = fxmlLoader.load();
			
        Scene scene = new Scene(root);
			
        stage.setScene(scene);
			
        MainController mainController = fxmlLoader.getController();
			
        mainController.setStage(stage);
			
        mainController.showStage();
			
        stage.show();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}