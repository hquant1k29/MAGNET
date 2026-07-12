public class GPTCloneBench  {

public boolean importData (JComponent c, Transferable t)  {
	
    boolean result = false;
		
    if(canImport(c, t.getTransferDataFlavors()))  {
		
        try  {
			
            importString(c, (String)t.getTransferData(DataFlavor.stringFlavor));
				
            result = true;
				
        
			} catch (Exception e)  {
			
			}
    
		}
    return result;
		

	}


}