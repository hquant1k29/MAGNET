public class GPTCloneBench  {

 public void start(Stage stage) throws Exception  {
	
    try  {
		
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Main.fxml"));
			
        loader.setBuilderFactory(new JavaFXBuilderFactory());
			
        Parent parent = loader.load();
			
        Scene scene = new Scene(parent);
			
        stage.setScene(scene);
			
        MainController mainController = loader.getController();
			
        mainController.setStage(stage);
			
        mainController.showStage();
			
        stage.show();
			
    
		} catch (Exception ex)  {
		
        ex.printStackTrace();
			
    
		}
	}


}