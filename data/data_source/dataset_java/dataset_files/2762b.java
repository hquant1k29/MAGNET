public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Level 2 \n\n" + "Press RETURN to begin the game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (15));
		
    waitingForKey.setFill (Color.CORAL);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 340, 200, Color.OLIVE);
		
    primaryStage.setTitle ("New Game");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}