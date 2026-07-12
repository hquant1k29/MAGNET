public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	 final HTMLEditor htmlEditor = new HTMLEditor();
		
    Pane htmlEditorPane = new Pane();
		
    htmlEditorPane.getChildren().add(htmlEditor);
		
    primaryStage.setScene(new Scene(htmlEditorPane));
		
    primaryStage.show();
		
    Node toolBar = htmlEditor.lookup(".tool-bar");
		
    if (toolBar != null)  {
		
        ((Pane) toolBar.getParent()).getChildren().remove(toolBar);
			
    
		}

	}


}