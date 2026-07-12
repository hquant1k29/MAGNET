public class GPTCloneBench  {

public void changed (ObservableValue < ? extends Bounds > observable, Bounds oldValue, Bounds newValue)  {
	
    if (oldWidth != newValue.getWidth ())  {
		
        System.out.println ("newValue = " + newValue.getWidth ());
			
        oldWidth = newValue.getWidth ();
			
        textArea.setPrefHeight (textHolder.getLayoutBounds ().getWidth () + 20);
			
    
		}

	}


}