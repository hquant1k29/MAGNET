public class GPTCloneBench  {

public void actionPerformed(ActionEvent arg0)  {
	
    if (dirty)
     {
		
        JOptionPane.showMessageDialog(gui, "TODO - prompt save image...");
			
        return;
			
    
		}
    JFileChooser ch = getFileChooser();
		
    int result = ch.showOpenDialog(gui);
		
    if(result != JFileChooser.APPROVE_OPTION)
        return;
		
    try  {
		
        File selectedFile = ch.getSelectedFile();
			
        BufferedImage bi = ImageIO.read(selectedFile);
			
        setImage(bi);
			
    
		} catch(IOException e)  {
		
        showError(e);
			
        e.printStackTrace();
			
    
		}

	}


}