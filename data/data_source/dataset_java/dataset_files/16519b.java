public class GPTCloneBench  {

public void changed(ObservableValue<? extends Bounds> observable, Bounds oldValue, Bounds newValue)  {
	
    double newHeight = newValue.getHeight();
		
    if (oldHeight != newHeight)  {
		
        oldHeight = newHeight;
			
        System.out.println("New Height = " + oldHeight);
			
        textArea.setPrefHeight(newHeight + 20);
			
    
		}

	}


}