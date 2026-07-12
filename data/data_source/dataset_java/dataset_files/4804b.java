public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Level 2 \n\n" + "Press ENTER to start this game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (25));
		
    waitingForKey.setFill (Color.LIGHTSKYBLUE);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 360, 270, Color.SLATEGRAY);
		
    primaryStage.setTitle ("Go!");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}