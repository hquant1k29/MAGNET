public class GPTCloneBench  {

 public void displayImage (String strfilename, JLabel JLlabel)  {
	
    ImageIcon icon;
		
    if (isImageExist (strfilename))  {
		
        try  {
			
            URL url = new URL ("file:" + strfilename + ".jpg");
				
            icon = new ImageIcon (url);
				
        
			} catch (IOException ioe)  {
			
            ioe.printStackTrace ();
				
        
			}
    
		} else  {
		
        try  {
			
            URL url = new URL ("file:" + NOIMAGE_PATH);
				
            icon = new ImageIcon (url);
				
        
			} catch (IOException ioe)  {
			
            ioe.printStackTrace ();
				
        
			}
    
		}
    JLlabel.setIcon (icon);
		

	}


}