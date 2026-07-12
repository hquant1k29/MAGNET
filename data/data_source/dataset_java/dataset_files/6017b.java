public class GPTCloneBench  {

public void actionPerformed (ActionEvent arg0)  {
	
    if (! dirty)  {
		
        JFileChooser ch = getFileChooser ();
			
        int result = ch.showOpenDialog (gui);
			
        if (result == JFileChooser.APPROVE_OPTION)  {
			
            try  {
				
                File file = ch.getSelectedFile ();
					
                BufferedImage img = ImageIO.read (file);
					
                setImage (img);
					
            
				} catch (IOException e)  {
				
                showError (e);
					
                e.printStackTrace ();
					
            
				}
        
			}
    
		} else  {
		
        int option = JOptionPane.showConfirmDialog(gui, "Do you want to save the image before you open a new one?", 
                                                "Save Image", JOptionPane.YES_NO_OPTION);
			
        if(option == JOptionPane.YES_OPTION)  {
			
            //TODO - prompt save image
        
			}
    
		}

	}


}