public class GPTCloneBench  {

private HTMLEditor createEditorWithoutToolbar()  {
	
    HTMLEditor htmlEditor = new HTMLEditor ();
		
    for (Node toolBar = htmlEditor.lookup(".tool-bar");
		 toolBar != null;
		 toolBar = htmlEditor.lookup(".tool-bar")) {
		
       ((Pane) toolBar.getParent()).getChildren().remove(toolBar);
			
    
		}
    return htmlEditor;
		

	}


}