public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    int result = ch.showSaveDialog(main);
		
    if (result == JFileChooser.APPROVE_OPTION)  {
		
        try  {
			
            saveFile(ch.getSelectedFile());
				
        
			} catch (IOException ex)  {
			
            ex.printStackTrace();
				
        
			}
    
		}

	} 


}