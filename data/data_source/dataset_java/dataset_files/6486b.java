public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    JFileChooser saveFileChooser = new JFileChooser();
		
    int userSelection = saveFileChooser.showSaveDialog(gui);
		
    if (userSelection == JFileChooser.APPROVE_OPTION)  {
		
        try  {
			
            ImageIO.write(canvasPanel.createImage(), "png", saveFileChooser.getSelectedFile());
				
            dirty = false;
				
        
			} catch (IOException saveException)  {
			
            JOptionPane.showMessageDialog(gui, "Error in saving file!");
				
            saveException.printStackTrace();
				
        
			}
    
		}

	}


}