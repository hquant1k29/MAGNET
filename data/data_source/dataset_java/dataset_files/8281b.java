public class GPTCloneBench  {

public void actionPerformed(ActionEvent arg0)  {
	
    if (!dirty)  {
		
        JFileChooser ch = getFileChooser();
			
        if (ch.showOpenDialog(gui) == JFileChooser.APPROVE_OPTION)  {
			
            try  {
				
                setImage(ImageIO.read(ch.getSelectedFile()));
					
            
				} catch (IOException e)  {
				
                showError("An error occurred while loading the image.");
					
                e.printStackTrace ();
					
            
				}
        
			}
    
		} else  {
		
        JOptionPane.showMessageDialog(gui, "Unsaved changes! Please save the image first.");
			
    
		}

	}


}