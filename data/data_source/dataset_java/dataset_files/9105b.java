public class GPTCloneBench  {

public void actionPerformed(ActionEvent e) {
	
    JFileChooser fs = createFileChooser();
		
    int result = fs.showSaveDialog(gui);
		
    if(result == JFileChooser.APPROVE_OPTION) {
		
        try {
			
            File f = fs.getSelectedFile();
				
            ImageIO.write(getImage(), "png", f);
				
            dirty = false;
				
        
			}
        catch(IOException es) {
			
            showErrorMessage(es.toString());
				
        
			}
    
		}

	}


}