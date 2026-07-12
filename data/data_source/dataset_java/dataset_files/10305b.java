public class GPTCloneBench  {

public void start(Stage primaryStage)  {
	
    ProgressBar p1 = new ProgressBar();
		
    ProgressBar p2 = new ProgressBar();
		
    ProgressBar p3 = new ProgressBar();
		
    VBox box = new VBox(new Label("Progressbar 1"), p1, 
                        new Label("Progressbar 2"), p2, 
                        new Label("Progressbar 3"), p3);
		
    primaryStage.setScene(new Scene(box, 300, 250));
		
    primaryStage.setTitle("Hello World!");
		
    primaryStage.show();
		

	}


}