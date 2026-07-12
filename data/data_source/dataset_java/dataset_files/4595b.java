public class GPTCloneBench  {

public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Level 2 \n\n" + "Press ENTER to start a new game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (36));
		
    waitingForKey.setFill (Color.AZURE);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 480, 360, Color.SIENNA);
		
    primaryStage.setTitle ("Test 2");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}