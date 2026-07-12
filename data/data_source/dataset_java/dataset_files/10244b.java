public class GPTCloneBench  {

public void propertyChange(PropertyChangeEvent evt)  {
	
    Function<String, Boolean> isPropertyMatch = propName -> propName.equals(evt.getPropertyName());
		
    if (isPropertyMatch.apply(MVC_Model.PROGRESS))  {
		
        view.setProgress ((Integer) evt.getNewValue ());
			
    
		} else if (isPropertyMatch.apply(MVC_Model.PROGRESS1))  {
		
        view.setProgressLabel ((String) evt.getNewValue ());
			
    
		} else if (isPropertyMatch.apply(MVC_Model.PROGRESS2))  {
		
        view.setIconLabel ((Icon) evt.getNewValue ());
			
    
		}

	}


}