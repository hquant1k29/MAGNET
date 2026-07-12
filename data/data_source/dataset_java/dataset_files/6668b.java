public class GPTCloneBench  {

public void start(final Stage primaryStage)  {
	
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
		
    alert.setTitle("Information");
		
    alert.setHeaderText("Info");
		
    alert.setContentText("Do you want to proceed?");
		
    ButtonType yes = new ButtonType("Yes");
		
    ButtonType no = new ButtonType("No", ButtonBar.ButtonData.CANCEL_CLOSE);
		
    alert.getButtonTypes().setAll(yes, no);
		
    Button b = new Button("Close Info");
		
    b.setOnAction(actionEvent ->  {
		
        for (ButtonType bt : alert.getDialogPane().getButtonTypes())  {
			
            if (bt.getButtonData() == ButtonBar.ButtonData.CANCEL_CLOSE)  {
				
                ((Button) alert.getDialogPane().lookupButton(bt)).fire();
					
                break;
					
            
				}
        
			}
    
		});
		
    primaryStage.setScene(new Scene(new Group(b), 400, 300));
		
    primaryStage.show();
		
    Optional<ButtonType> result = alert.showAndWait();
		
    System.out.println(result.get() == yes ? "Yes" : "No");
		

	}


}