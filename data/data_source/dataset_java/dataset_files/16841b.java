public class GPTCloneBench  {

public void propertyChange (PropertyChangeEvent pce)  {
	
    String property = pce.getPropertyName();
		
    switch (property)  {
		
        case MVC_Model.PROGRESS:
            view.setProgress ((Integer) pce.getNewValue ());
			
            break;
			
        case MVC_Model.PROGRESS1:
            view.setProgressLabel ((String) pce.getNewValue ());
			
            break;
			
        case MVC_Model.PROGRESS2:
            view.setIconLabel ((Icon) pce.getNewValue ());
			
            break;
			
    
		}

	}


}