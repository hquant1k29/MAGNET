public class GPTCloneBench  {

public void actionPerformed(ActionEvent actionEvent)  {
	
    JFileChooser ch = getFileChooser();
		    int result = ch.showSaveDialog(null);
		
    if (result == JFileChooser.APPROVE_OPTION)  {
		
        File fileToSave = ch.getSelectedFile();
			
        saveToFile(fileToSave);
			
    
		}

	} 


}