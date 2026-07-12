public class GPTCloneBench  {

public void changed (ObservableValue < ? extends Bounds > observable, Bounds oldValue, Bounds newValue)  {
	
    if (oldArea != newValue.getArea ())  {
		
        System.out.println ("newValue = " + newValue.getArea ());
			
        oldArea = newValue.getArea ();
			
        textArea.setPrefArea (textHolder.getLayoutBounds ().getArea () + 20);
			
    
		}

	}


}