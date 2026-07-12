public class GPTCloneBench  {

public void actionPerformed (ActionEvent arg0)  {
	
    if (! dirty)  {
		
        JFileChooser ch = getFileChooser ();
			
        int result = ch.showOpenDialog (gui);
			
        if (result == JFileChooser.APPROVE_OPTION)  {
			
            try  {
				
                File selectedFile = ch.getSelectedFile ();
					
                String fileExtension = selectedFile.getName().substring(selectedFile.getName().lastIndexOf(".") + 1);
					                BufferedImage bi;
					
                if(fileExtension.equals("jpg") || fileExtension.equals("jpeg")) {
					
                    bi = ImageIO.read (selectedFile);
						
                
					}
                else {
					
                    throw new RuntimeException("Not supported image format");
						
                
					}                setImage (bi);
					            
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