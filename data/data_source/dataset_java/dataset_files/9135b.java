public class GPTCloneBench  {

public void displayImage(String imagePath, JLabel label)  {
	
    BufferedImage bfImg = null;
		
    try  {
		
        if (!(new File(imagePath).exists()))  {
			
            bfImg = ImageIO.read(new File("NOIMAGE.jpg"));
				
        
			} else  {
			
            bfImg = ImageIO.read(new File(imagePath + ".jpg"));
				
        
			}
    
		} catch (IOException ex)  {
		
        ex.printStackTrace();
			
    
		}
    label.setIcon(new ImageIcon(bfImg));
		

	}


}