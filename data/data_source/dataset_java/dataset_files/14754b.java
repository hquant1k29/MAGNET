public class GPTCloneBench  {

private void removeToolbar(HTMLEditor htmlEditor)  {
	
    Node toolBar = htmlEditor.lookup(".tool-bar");
		
    while (toolBar != null)  {
		
        ((Pane) toolBar.getParent()).getChildren().remove(toolBar);
			
        toolBar = htmlEditor.lookup(".tool-bar");
			
    
		}

	}


}