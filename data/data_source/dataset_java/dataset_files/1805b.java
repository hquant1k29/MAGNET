public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Level 2 \n\n" + "Press ENTER to continue the game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (20));
		
    waitingForKey.setFill (Color.MEDIUMSPRINGGREEN);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 380, 270, Color.PALEVIOLETRED);
		
    primaryStage.setTitle ("Go");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}