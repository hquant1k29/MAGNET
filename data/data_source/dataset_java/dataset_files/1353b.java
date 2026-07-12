public class GPTCloneBench  {

 public void actionPerformed(ActionEvent arg0)  {
	
    if (!dirty)  {
		
        JFileChooser ch = getFileChooser();
			
        int result = ch.showOpenDialog(gui);
			
        if (result == JFileChooser.APPROVE_OPTION)  {
			
            try  {
				
                File file = ch.getSelectedFile();
					
                BufferedImage bi = ImageIO.read(file.getAbsolutePath());
					
                setImage(bi);
					
            
				} catch (IOException e)  {
				
                showError(e);
					
                e.printStackTrace();
					
            
				}
        
			}
    
		} else  {
		
        JOptionPane.showMessageDialog(gui, "TODO - prompt save image..");
			
    
		}

	}


}