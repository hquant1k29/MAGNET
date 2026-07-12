public class GPTCloneBench  {

public void propertyChange (PropertyChangeEvent evt)  {
	
    if (evt.getPropertyName().equals(MVC_Model.PROGRESS))  {
		
        view.setProgress((int) evt.getNewValue());
			
    
		}
    if (evt.getPropertyName().equals(MVC_Model.PROGRESS1))  {
		
        view.setProgressLabel(evt.getNewValue().toString());
			
    
		}
    if (evt.getPropertyName().equals(MVC_Model.PROGRESS2))  {
		
        view.setIconLabel((ImageIcon) evt.getNewValue());
			
    
		}

	}


}