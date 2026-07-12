public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	final HTMLEditor htmlEditor = new HTMLEditor();
		
    Scene scene = new Scene(htmlEditor);
		
    primaryStage.setScene(scene);
		
    primaryStage.show();
		
    for (Node toolBar = htmlEditor.lookup(".tool-bar");
		toolBar != null;
		toolBar = htmlEditor.lookup(".tool-bar"))  {
		
        scene.getRoot().getChildren().removeIf(node -> node != null && node.equals(toolBar));
			
    
		}

	}


}