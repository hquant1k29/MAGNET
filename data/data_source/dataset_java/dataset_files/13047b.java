public class GPTCloneBench  {

 public void displayImage (String strfilename, JLabel JLlabel)  {
	
    ImageIcon icon = null;
		
    try  {
		
        if (isImageExist (strfilename))  {
			
            BufferedImage image = ImageIO.read (new File (strfilename + ".jpg"));
				
            icon = new ImageIcon (image);
				
        
			} else  {
			
            BufferedImage image = ImageIO.read (new File ("NOIMAGE.jpg"));
				
            icon = new ImageIcon (image);
				
        
			}
    
		} catch (IOException ioe)  {
		
        ioe.printStackTrace ();
			
    
		}
    JLlabel.setIcon (icon);
		

	} 


}