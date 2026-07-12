public class GPTCloneBench  {

public void start (Stage primaryStage)  {
	
    final HTMLEditor htmlEditor = new HTMLEditor ();
		
    primaryStage.setScene (new Scene (htmlEditor));
		
    primaryStage.show ();
		
    while (htmlEditor.lookup (".tool-bar") != null)  {
		
        ((Pane) htmlEditor.lookup (".tool-bar").getParent ()).getChildren ().remove (htmlEditor.lookup (".tool-bar"));
			
    
		}

	}


}