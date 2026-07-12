public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Stage 2 \n\n" + "Press ENTER to launch the game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (20));
		
    waitingForKey.setFill (Color.GOLD);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 500, 350, Color.CRIMSON);
		
    primaryStage.setTitle ("Play");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}