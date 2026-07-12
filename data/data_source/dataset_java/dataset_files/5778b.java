public class GPTCloneBench  {

public boolean importData (JComponent c, Transferable t) {
	
    if (canImport (c, t.getTransferDataFlavors ()))  {
		
        try  {
			
            reader = new InputStreamReader ((InputStream) t.getTransferData (DataFlavor.stringFlavor));
				
            BufferedReader bufferedReader = new BufferedReader (reader);
				
            String str = bufferedReader.readLine ();
				
            importString (c, str);
				
            return true;
				
        
			} catch (UnsupportedFlavorException ufe)  {
			
        
			} catch (IOException ioe)  {
			
        
			}
    
		}
    return false;
		

	}


}