public class GPTCloneBench  {

public boolean importData(JComponent c, Transferable t)  {
	
    return Optional.ofNullable(c).filter(i -> canImport(i, t.getTransferDataFlavors())).map(i ->  {
		
        try  {
			
            importString(i, (String) t.getTransferData(DataFlavor.stringFlavor));
				
            return true;
				
        
			} catch (Exception e)  {
			
            return false;
				
        
			}
    
		}).orElse(false);
		

	}


}