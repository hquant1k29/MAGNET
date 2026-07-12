public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	final HTMLEditor htmlEditor = new HTMLEditor();
		
    Scene scene = new Scene(htmlEditor);
		
    primaryStage.setScene(scene);
		
    primaryStage.show();
		
    List<Node> toolBars = htmlEditor.lookupAll(".tool-bar");
		
    scene.getRoot().getChildren().removeAll(toolBars);
		

	}


}