public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Level 2 \n\n" + "Press ENTER to initiate the game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (18));
		
    waitingForKey.setFill (Color.LAVENDER);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 420, 320, Color.CHARTREUSE);
		
    primaryStage.setTitle ("Start");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}