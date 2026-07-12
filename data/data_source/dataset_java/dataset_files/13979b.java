public class GPTCloneBench  {

public void start(Stage primaryStage)  {
	
    Scene scene = new Scene(new StackPane(new TextChooser(
            new HBox(10, new Label("Progressbar 1"), new ProgressBar() {
		 {
			setLayoutY(15);
			}
		}),
            new HBox(10, new Label("Progressbar 2"), new ProgressBar() {
		 {
			setLayoutY(15);
			}
		}),
            new HBox(10, new Label("Progressbar 3"), new ProgressBar() {
		 {
			setLayoutY(15);
			}
		})
    ) {
		 {
			
        setStyle("-fx-font: 10px \"Verdana\";
				");
				
    
			}
		}), 300, 250);
		
    primaryStage.setTitle("Hello World!");
		
    primaryStage.setScene(scene);
		
    primaryStage.show();
		

	}


}