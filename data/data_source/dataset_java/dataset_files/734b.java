public class GPTCloneBench  {

public void propertyChange (PropertyChangeEvent pce)  {
	
    if (MVC_Model.VARIABLECHANGE.equals (pce.getPropertyName ()))  {
		
        view.setProgress ((Integer) pce.getNewValue ());
			
    
		}
    if (MVC_Model.VARIABLECHANGE1.equals (pce.getPropertyName ()))  {
		
        view.setProgressLabel ((String) pce.getNewValue ());
			
    
		}
    if (MVC_Model.VARIABLECHANGE2.equals (pce.getPropertyName ()))  {
		
        view.setIconLabel ((Icon) pce.getNewValue ());
			
    
		}

	}


}