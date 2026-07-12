public class GPTCloneBench  {

 public void displayImage (String strfilename, JLabel JLlabel)  {
	
    ImageIcon icon;
		
    if (isImageExist (strfilename))  {
		
        try  {
			
            BufferedImage image = ImageIO.read (new File (strfilename + ".jpg"));
				
            icon = new ImageIcon (image);
				
        
			} catch (IOException ioe)  {
			
            ioe.printStackTrace ();
				
        
			}
    
		} else  {
		
        try  {
			
            BufferedImage image = ImageIO.read (new File ("NOIMAGE.jpg"));
				
            icon = new ImageIcon (image);
				
        
			} catch (IOException ioe)  {
			
            ioe.printStackTrace ();
				
        
			}
    
		}
    JLlabel.setIcon (icon);
		

	}


}