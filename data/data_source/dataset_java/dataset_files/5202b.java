public class GPTCloneBench  {

public void changed (ObservableValue < ? extends Bounds > observable, Bounds oldValue, Bounds newValue)  {
	
    if (oldLength != newValue.getLength ())  {
		
        System.out.println ("newValue = " + newValue.getLength ());
			
        oldLength = newValue.getLength ();
			
        textArea.setPrefHeight (textHolder.getLayoutBounds ().getLength () + 20);
			
    
		}

	}


}