public class GPTCloneBench  {

 public void start(Stage stage) throws Exception  {
	
    try  {
		
        FXMLLoader loader = new FXMLLoader();
			
        loader.setLocation(getClass().getResource("Main.fxml"));
			
        loader.setBuilderFactory(new JavaFXBuilderFactory());
			
        Parent root = loader.load();
			
        Scene scene = new Scene(root);
			
        stage.setScene(scene);
			
        MainController mainController = loader.getController();
			
        mainController.setStage(stage);
			
        mainController.showStage();
			
        stage.show();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}
	}


}