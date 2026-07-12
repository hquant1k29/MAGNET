public class GPTCloneBench  {

public void actionPerformed (ActionEvent arg0)  {
	
    if (! dirty)  {
		
        InputStream stream = new FileInputStream(new File("image.jpg"));
			
        BufferedImage bi = ImageIO.read (stream);
			
        setImage (bi);
			
    
		} else  {
		
        JOptionPane.showMessageDialog (gui, "TODO - prompt save image..");
			
    
		}

	}


}