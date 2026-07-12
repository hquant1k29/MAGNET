public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Level 2 \n\n" + "Press SPACE to start a new game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (30));
		
    waitingForKey.setFill (Color.AQUAMARINE);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 500, 300, Color.BLUE);
		
    primaryStage.setTitle ("Game");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}