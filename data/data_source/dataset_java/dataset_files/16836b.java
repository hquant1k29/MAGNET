public class GPTCloneBench  {

public void propertyChange (PropertyChangeEvent pce)  {
	
    String propertyName = pce.getPropertyName();
		
    if (propertyName != null)  {
		
        switch (propertyName)  {
			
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


}