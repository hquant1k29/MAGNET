public class GPTCloneBench  {

  public void actionPerformed (ActionEvent arg0)  {
	
    if (! dirty)  {
		
        JFileChooser ch = getFileChooser ();
			
        int result = ch.showOpenDialog (gui);
			
        if (result == JFileChooser.APPROVE_OPTION)  {
			
            try  {
				
                String bi = ch.getSelectedFile ().toString ();
					
                Image image = new ImageIcon (bi).getImage ();
					
                setImage ((BufferedImage) image);
					
            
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