public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Stage 2 \n\n" + "Press ENTER to commence the game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (20));
		
    waitingForKey.setFill (Color.DARKMAGENTA);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 320, 220, Color.MAROON);
		
    primaryStage.setTitle ("Begin");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}