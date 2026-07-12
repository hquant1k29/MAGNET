public class GPTCloneBench  {

public void actionPerformed (ActionEvent arg0)  {
	
    if (! dirty)  {
		
        FileDialog fd = new FileDialog(gui);
			
        fd.setMode(FileDialog.LOAD);
			
        fd.setVisible(true);
			
        String selectedPath = fd.getDirectory() + fd.getFile();
			
        if (selectedPath != null)  {
			
            try  {
				
                BufferedImage bi = ImageIO.read (new File(selectedPath));
					
                setImage (bi);
					
            
				} catch (IOException e)  {
				
                showError (e);
					
                e.printStackTrace ();
					
            
				}
        
			}
    
		} else  {
		
        JOptionPane.showMessageDialog (gui, "TODO - prompt save image..");
			
    
		}

	}


}