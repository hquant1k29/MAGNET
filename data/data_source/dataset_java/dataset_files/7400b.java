public class GPTCloneBench  {

public void start(Stage primaryStage)  {
	
    final HTMLEditor htmlEditor = new HTMLEditor();
		
    removeToolbar(htmlEditor);
		
    primaryStage.setScene(new Scene(htmlEditor));
		
    primaryStage.show();
		

	}


}