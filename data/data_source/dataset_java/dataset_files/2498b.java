public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Level 2 \n\n" + "Press F to start a new game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (20));
		
    waitingForKey.setFill (Color.LIGHTSEAGREEN);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 450, 400, Color.BLUEVIOLET);
		
    primaryStage.setTitle ("Play Now");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}