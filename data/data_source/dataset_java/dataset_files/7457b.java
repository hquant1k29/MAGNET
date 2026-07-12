public class GPTCloneBench  {

public boolean importData (JComponent c, Transferable t)  {
	
    if (canImport (c, t.getTransferDataFlavors ()))  {
		
        try  {
			
            Object data = t.getTransferData (DataFlavor.stringFlavor);
				
            if(data instanceof String)  {
				
                importString (c, (String) data);
					
                return true;
					
            
				}
        
			} catch (Exception e)  {
			
			}
    
		}
    return false;
		

	}


}