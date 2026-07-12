public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Stage 2 \n\n" + "Press * to start a new game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (20));
		
    waitingForKey.setFill (Color.DARKGOLDENROD);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 250, 200, Color.RED);
		
    primaryStage.setTitle ("Test Game");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}