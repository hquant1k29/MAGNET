public class GPTCloneBench  {

public boolean importData (JComponent c, Transferable t)  {
	
    boolean imported = false;
		
    if (canImport (c, t.getTransferDataFlavors ()))  {
		
        try  {
			
            String str = (String)t.getTransferData(DataFlavor.stringFlavor);
				
            importString(c, str);
				
            imported = true;
				   
        
			} catch (Exception e)  {
			
			}
    
		}
    return imported;
		

	}


}