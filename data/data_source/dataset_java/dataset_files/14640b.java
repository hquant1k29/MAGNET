public class GPTCloneBench  {

public void propertyChange (PropertyChangeEvent pce)  {
	
    if ("progress".equalsIgnoreCase (pce.getPropertyName()))  {
		
        view.updateProgress ((int) pce.getNewValue ());
			
    
		}
    if ("progressLabel".equalsIgnoreCase (pce.getPropertyName()))  {
		
        view.updateProgressLabel ((String) pce.getNewValue ());
			
    
		}
    if ("iconLabel".equalsIgnoreCase (pce.getPropertyName()))  {
		
        view.updateIconLabel ((ImageIcon) pce.getNewValue ());
			
    
		}

	}


}