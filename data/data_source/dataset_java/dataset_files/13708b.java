public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    if (ch.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION)  {
		
        try  {
			
            ImageIO.write(getCanvasImage(), "png", ch.getSelectedFile());
				
        
			} catch (IOException ioe)  {
			
            JOptionPane.showMessageDialog(null, "Error saving image");
				
        
			}
    
		}

	}


}