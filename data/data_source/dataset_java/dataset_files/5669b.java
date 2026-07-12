public class GPTCloneBench  {

public void start (Stage primaryStage)  {
	
    final HTMLEditor htmlEditor = new HTMLEditor();
		
    primaryStage.setScene (new Scene (htmlEditor));
		
    primaryStage.show ();
		
    while (htmlEditor.lookup (".tool-bar") != null)  {
		
        Node toolBar = htmlEditor.lookup (".tool-bar");
			
        if (toolBar.getParent() instanceof Pane)  {
			
            ((Pane) toolBar.getParent()).getChildren().remove(toolBar);
				
        
			}
    
		}

	}


}