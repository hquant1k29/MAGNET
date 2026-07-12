public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    int result = ch.showSaveDialog(null);
		
    if (result == JFileChooser.APPROVE_OPTION)  {
		
        try  {
			
            RenderedImage canvasImage = panel.createImage();
				
            ImageIO.write(canvasImage, "png", ch.getSelectedFile());
				
        
			} catch (IOException ioe)  {
			
            JOptionPane.showMessageDialog(null, "Error saving image",
                    "Error", JOptionPane.ERROR_MESSAGE);
				
        
			}
    
		}

	}


}