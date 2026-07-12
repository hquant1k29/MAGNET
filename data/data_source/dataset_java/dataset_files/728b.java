public class GPTCloneBench  {

public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Level 3 \n\n" + "Press ENTER to start a new game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (24));
		
    waitingForKey.setFill (Color.AQUA);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 960, 720, Color.TAN);
		
    primaryStage.setTitle ("Test 3");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}