public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    int result = ch.showOpenDialog(parentFrame);
		
    if (result == JFileChooser.APPROVE_OPTION)  {
		
        try  {
			
            File toOpen = ch.getSelectedFile();
				
            openFile(toOpen);
				
        
			} catch (IOException ex)  {
			
            ex.printStackTrace();
				
        
			}
    
		}

	} 


}