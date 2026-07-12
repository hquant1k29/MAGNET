public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    JFileChooser ch = new JFileChooser(currentDirectory);
		
    ch.setDialogTitle("Choose a directory to save your file: ");
		
    ch.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
		    int result = ch.showSaveDialog(admin);
		    if(result == JFileChooser.APPROVE_OPTION)  {
		
        File selectedFile = ch.getSelectedFile();
			
        currentDirectory = selectedFile.toString();
			
    
		}

	} 


}