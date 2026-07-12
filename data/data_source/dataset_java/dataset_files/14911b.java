public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    int result = ch.showDialog(panel, "Select a file");
		
    if(result == JFileChooser.APPROVE_OPTION)  {
		
        try  {
			
            File file = ch.getSelectedFile();
				
            imagePath = file.getAbsolutePath();
				
            loadImg(imagePath);
				
        
			} catch (IOException ex)  {
			
            ex.printStackTrace();
				
        
			}
    
		}

	} 


}