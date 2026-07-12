public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser();
		
    ch.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
		
    int result = ch.showOpenDialog(this);
		
    if (result == JFileChooser.APPROVE_OPTION)  {
		
        File file = ch.getSelectedFile();
			
        loadFrom(file);
			
    
		}

	} 


}