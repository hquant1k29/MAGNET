public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    int result = ch.showOpenDialog(textArea);
		
    if (result == JFileChooser.APPROVE_OPTION)  {
		
        File file = ch.getSelectedFile();
			
        try  {
			
            Image image = ImageIO.read(file);
				
            currentImagePanel.setImage(image);
				
        
			} catch (IOException ex)  {
			
            ex.printStackTrace();
				
        
			}
    
		}

	}


}