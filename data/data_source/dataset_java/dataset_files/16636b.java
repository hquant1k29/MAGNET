public class GPTCloneBench  {

 public void displayImage (String strfilename, JLabel JLlabel)  {
	
    ImageIcon icon;
		
    if (isImageExist (strfilename))  {
		
        try  {
			
            icon = new ImageIcon (ImageIO.read (new File (strfilename + ".jpg")));
				
        
			} catch (IOException ioe)  {
			
            ioe.printStackTrace ();
				
        
			}
    
		} else  {
		
        try  {
			
            icon = new ImageIcon (ImageIO.read (new File ("NOIMAGE.jpg")));
				
        
			} catch (IOException ioe)  {
			
            ioe.printStackTrace ();
				
        
			}
    
		}
    JLlabel.setIcon (icon);
		

	}


}