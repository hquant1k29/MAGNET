public class GPTCloneBench  {

 public void displayImage (String strfilename, JLabel JLlabel)  {
	
    BufferedImage image = null;
		
    try  {
		
        if (isImageExist (strfilename)) 
            image = ImageIO.read (new File (strfilename + ".jpg"));
			
        else
            image = ImageIO.read (ClassLoader.getSystemResource ("NOIMAGE.jpg"));
			
    
		} catch (IOException ioe)  {
		
        ioe.printStackTrace ();
			
    
		}    
    ImageIcon icon = new ImageIcon (image);
		
    JLlabel.setIcon (icon);
		

	}


}