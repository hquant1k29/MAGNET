public class GPTCloneBench  {

public boolean importData (JComponent c, Transferable t)  {
	
    if (!(canImport (c, t.getTransferDataFlavors ())))
        return false;
		
    
    try  {
		
        importString (c, (String)t.getTransferData (DataFlavor.stringFlavor));
			
        return true;
			
    
		} catch (Exception e)  {
		
        return false;
			
    
		}

	}


}