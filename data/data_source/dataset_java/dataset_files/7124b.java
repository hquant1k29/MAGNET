public class GPTCloneBench  {

  public void start (Stage primaryStage)  {
	final HTMLEditor htmlEditor = new HTMLEditor();
		
    primaryStage.addNode(htmlEditor);
		
    primaryStage.show();
		
    for (Node toolBar = htmlEditor.lookup(".tool-bar");
		
    toolBar != null;
		 toolBar = htmlEditor.lookup(".tool-bar"))  {
		
        toolBar.getParent().getChildren().removeIf(node -> node != null && node.getId().equals(".tool-bar"));
			
    
		}

	}


}