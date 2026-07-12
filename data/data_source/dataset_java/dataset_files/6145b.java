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
		
        image = ImageIO.read (new File ("NOIMAGE.jpg"));
			
    
		}
    ImageIcon icon = new ImageIcon (image);
		
    JLlabel.setIcon (icon);
		

	}


}