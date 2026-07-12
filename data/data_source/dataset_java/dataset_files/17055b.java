public class GPTCloneBench  {

public void start(Stage primaryStage)  {
	
   primaryStage.setTitle("Hello World!");
		
   primaryStage.setScene(new Scene(
      IntStream.rangeClosed(1,3).mapToObj(i ->
         new HBox(new Label("Progressbar " +  i), new ProgressBar() {
		 {
			setLayoutY(15);
			}
		}))
      .collect(collectingAndThen(toList(), list -> 
         new StackPane(new TextChooser(list.toArray(new HBox[0])) {
		 {
			setStyle("-fx-font: 10px \"Verdana\";
				");
			}
		}))), 
      300, 250));
		
   primaryStage.show();
		

	}


}