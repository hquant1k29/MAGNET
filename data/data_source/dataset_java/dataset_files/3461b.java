public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	
    Text waitingForKey = new Text ("Stage 2 \n\n" + "Press TAB to start a new game");
		
    waitingForKey.setTextAlignment (TextAlignment.CENTER);
		
    waitingForKey.setFont (new Font (25));
		
    waitingForKey.setFill (Color.SANDYBROWN);
		
    StackPane root = new StackPane ();
		
    root.getChildren ().add (waitingForKey);
		
    Scene scene = new Scene (root, 400, 350, Color.CADETBLUE);
		
    primaryStage.setTitle ("Test Now");
		
    primaryStage.setScene (scene);
		
    primaryStage.show ();
		

	}


}