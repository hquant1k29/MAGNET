public class GPTCloneBench  {

public void changed(ObservableValue<? extends Bounds> observable, Bounds oldValue, Bounds newValue)  {
	
    if (oldHeight != newValue.getHeight())  {
		
        oldHeight = newValue.getHeight();
			
        System.out.println("newValue = " + oldHeight);
			
        textArea.setPrefHeight(oldHeight + 20);
			
    
		}

	}


}