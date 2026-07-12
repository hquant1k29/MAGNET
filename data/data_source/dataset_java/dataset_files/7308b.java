public class GPTCloneBench  {

 public void displayImage (String strfilename, JLabel JLlabel)  {
	
    BufferedImage image = null;
		
    if (isImageExist (strfilename))  {
		
        try  {
			
            image = ImageIO.read (new File (strfilename + ".jpg"));
				
        
			} catch (IOException ioe)  {
			
            ioe.printStackTrace ();
				
        
			}
    
		} else  {
		
        try  {
			
            image = ImageIO.read (getClass().getResourceAsStream("NOIMAGE.jpg"));
				
        
			} catch (IOException ioe)  {
			
            ioe.printStackTrace ();
				
        
			}
    
		}
    ImageIcon icon = new ImageIcon (image);
		
    JLlabel.setIcon (icon);
		

	}


}