public class GPTCloneBench  {

 public void displayImage (String strfilename, JLabel JLlabel)  {
	
    if (! isImageExist (strfilename))  {
		
        strfilename = "NOIMAGE";
			
    
		}
    BufferedImage image = null;
		
    try  {
		
        image = ImageIO.read (new File (strfilename + ".jpg"));
			
    
		} catch (IOException ioe)  {
		
        ioe.printStackTrace ();
			
    
		}
    ImageIcon icon = new ImageIcon (image);
		
    JLlabel.setIcon (icon);
		

	}


}