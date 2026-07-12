public class GPTCloneBench  {

public boolean importData (JComponent c, Transferable t)  {
	
    if (canImport (c, t.getTransferDataFlavors ()))  {
		
        try  {
			
            DataFlavor[] dataFlavors = t.getTransferDataFlavors ();
				
            for (int i = 0;
				 i < dataFlavors.length;
				 i++)  {
				
                DataFlavor dataFlavor = dataFlavors[i];
					
                if( dataFlavor.equals (DataFlavor.stringFlavor))  {
					
                    String str = (String) t.getTransferData (DataFlavor.stringFlavor);
						
                    importString (c, str);
						
                    return true;
						    
                
					}
            
				}
        
			} catch (UnsupportedFlavorException ufe)  {
			
        
			} catch (IOException ioe)  {
			
        
			}
    
		}
    return false;
		

	}


}