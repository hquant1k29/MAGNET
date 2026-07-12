public class GPTCloneBench  {

public void displayImage(String imageName, JLabel label)  {
	
    BufferedImage img = null;
		
    File file = new File(imageName);
		    try  {
		
        img = (file.exists()) ? ImageIO.read(file) : ImageIO.read(new File("NOIMAGE.jpg"));
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}    label.setIcon(new ImageIcon(img));
		

	}


}