public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    if (ch.showSaveDialog(null) == JFileChooser.APPROVE_OPTION)  {
		
        File file = ch.getSelectedFile();
			
        try  {
			
            FileWriter writer = new FileWriter(file);
				
            err.println(writer);
				
        
			} catch (IOException ioe)  {
			
            ioe.printStackTrace();
				
        
			}
    
		}

	} 


}