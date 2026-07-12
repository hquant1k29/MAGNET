public class GPTCloneBench  {

 public boolean importData (JComponent c, Transferable t)  {
	
       if (canImport (c, t.getTransferDataFlavors ()))  {
		
           try  {
			
               CharBuffer charBuffer = (CharBuffer) t.getTransferData (DataFlavor.stringFlavor);
				
               String str = new String(charBuffer.array());
				
               importString (c, str);
				
               return true;
				
           
			} catch (UnsupportedFlavorException ufe)  {
			
           
			} catch (IOException ioe)  {
			
           
			}
       
		}
       return false;
		

	}


}