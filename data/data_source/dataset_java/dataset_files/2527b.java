public class GPTCloneBench  {

 public void start (Stage primaryStage)  {
	double y1 = 15;
		
   ProgressBar p1 = new ProgressBar ();
		
   p1.setLayoutY (y1);
		
   HBox vb1 = new HBox (10);
		
   vb1.getChildren ().addAll (new Label ("ProgressBar 1"), p1);
		
   double y2 = 15;
		
   ProgressBar p2 = new ProgressBar ();
		
   p2.setLayoutY (y2);
		
   HBox vb2 = new HBox (10);
		
   vb2.getChildren ().addAll (new Label ("ProgressBar 2"), p2);
		
   double y3 = 15;
		
   ProgressBar p3 = new ProgressBar ();
		
   p3.setLayoutY (y3);
		
   HBox vb3 = new HBox (10);
		
   vb3.getChildren ().addAll (new Label ("ProgressBar 3"), p3);
		
   ComboBoxChooser comboChooser = new ComboBoxChooser (vb1, vb2, vb3);
		
   comboChooser.setStyle ("-fx-font: 10px \"Verdana\";
		");
		
   StackPane root = new StackPane ();
		
   root.getChildren ().add (comboChooser);
		
   Scene scene = new Scene (root, 300, 250);
		
   primaryStage.setTitle ("Hello World!");
		
   primaryStage.setScene (scene);
		
   primaryStage.show ();
		

	}


}