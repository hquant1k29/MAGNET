public class GPTCloneBench  {

public void displayImage(String path, JLabel label)  {
	
    BufferedImage img = null;
		
    File file = new File(path);
		
    if (!file.exists()) file = new File("NOIMAGE.jpg");
		
    try  {
		
        img = ImageIO.read(file);
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}
    label.setIcon(new ImageIcon(img));
		

	}


}