public class GPTCloneBench  {

public boolean importData (JComponent c, Transferable t)  {
	
    boolean isImported = false;
		
    if(Objects.nonNull(c) && Objects.nonNull(t) && canImport (c, t.getTransferDataFlavors()))  {
		
        try  {
			
            importString(c, (String)t.getTransferData(DataFlavor.stringFlavor));
				
            isImported = true;
				
        
			} catch (Exception e)  {
			
			}
    
		}
    return isImported;
		

	}


}