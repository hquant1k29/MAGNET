public class GPTCloneBench  {

public void displayImage(String strfilename, JLabel JLlabel)  {
	
    ImageIcon icon = null;
		
    if (!isImageExist(strfilename))  {
		
        icon = new ImageIcon(new File("NOIMAGE.jpg").getAbsolutePath());
			
    
		} else  {
		
        try  {
			
            icon = new ImageIcon(ImageIO.read(new File(strfilename + ".jpg")));
				
        
			} catch (IOException ioe)  {
			
            ioe.printStackTrace();
				
        
			}
    
		}
    JLlabel.setIcon(icon);
		

	}


}