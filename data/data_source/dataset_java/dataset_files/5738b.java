public class GPTCloneBench  {

public void start (Stage primaryStage)  {
	
    final HTMLEditor htmlEditor = new HTMLEditor ();
		
    primaryStage.setScene (new Scene (htmlEditor));
		
    primaryStage.show ();
		
    do  {
		 
        Node toolBar = htmlEditor.lookup (".tool-bar");
			
        if (toolBar != null)  {
			
            ((Pane) toolBar.getParent ()).getChildren ().remove (toolBar);
				
        
			}
    
		} while (htmlEditor.lookup (".tool-bar") != null);
		

	}


}