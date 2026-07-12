public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    if (ch.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION)  {
		
        File file = ch.getSelectedFile();
			
        try  {
			
            ImageIO.write(panel.getImage(), "png", file);
				
            dirty = false;
				
        
			} catch (IOException ioe)  {
			
            JOptionPane.showMessageDialog(frame, "Error saving file", "Error", JOptionPane.ERROR_MESSAGE);
				
        
			}
    
		}

	}


}