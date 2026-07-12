public class GPTCloneBench  {

public void start (Stage primaryStage)  {
	
    HTMLEditor htmlEditor = createEditorWithoutToolbar();
		
    primaryStage.setScene (new Scene (htmlEditor));
		
    primaryStage.show ();
		

	}


}