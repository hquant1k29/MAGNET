public class GPTCloneBench  {

public boolean importData (JComponent c, Transferable t)  {
	
    boolean imported = false;
		
    if (canImport (c, t.getTransferDataFlavors ()))  {
		
        try  {
			
            String str = (String) t.getTransferData (DataFlavor.stringFlavor);
				
            imported = doImportString (c, str);
				
        
			} catch (UnsupportedFlavorException ufe)  {
			
        
			} catch (IOException ioe)  {
			
        
			}
    
		}
    return imported;
		

	}


}