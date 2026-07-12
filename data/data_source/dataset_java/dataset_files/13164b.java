public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    final HTMLEditor htmlEditor = new HTMLEditor ();
		
    primaryStage.setScene (new Scene (htmlEditor));
		
    primaryStage.show ();
		
    Node toolBar = null;
		
    do  {
		
      toolBar = htmlEditor.lookup (".tool-bar");
			
      if (toolBar != null) ((Pane) toolBar.getParent ()).getChildren ().remove (toolBar);
			
    
		} while (toolBar != null);
		

	}


}