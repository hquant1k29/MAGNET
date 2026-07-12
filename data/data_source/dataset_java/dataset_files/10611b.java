public class GPTCloneBench  {

public void displayImage(String imgPath, JLabel label)  {
	
    File file = new File(imgPath);
		
    try  {
		
        if (!file.exists())
            file = new File("NOIMAGE.jpg");
			
        label.setIcon(new ImageIcon(ImageIO.read(file)));
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}