public class GPTCloneBench  {

public void changed(ObservableValue<? extends Bounds> observable, Bounds oldValue, Bounds newValue)  {
	
    double newHeight = newValue.getHeight();
		
    if (oldHeight != newHeight)  {
		
        System.out.printf("New height = %.2f\n", newHeight);
			
        oldHeight = newHeight;
			
        textArea.setPrefHeight(newHeight + 20);
			
    
		}

	}


}