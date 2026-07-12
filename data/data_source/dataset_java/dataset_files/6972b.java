public class GPTCloneBench  {

public boolean importData (JComponent c, Transferable t)  {
	
    try  {
		
        if (canImport (c, t.getTransferDataFlavors ()))  {
			
            importString (c, (String)t.getTransferData(DataFlavor.stringFlavor));
				
            return true;
				
        
			}
    
		} catch (Exception e)  {
		
        return false;
			
    
		}
    return false;
		

	}


}