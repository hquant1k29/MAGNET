public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    if (e.getSource() == saveButton)  {
		
       JFileChooser ch = new JFileChooser(dir.getPath());
			
       int result = ch.showSaveDialog(frame);
			
       if (result == JFileChooser.APPROVE_OPTION)  {
			
           saveFile(ch.getSelectedFile());
				
       
			}
    
		}

	} 


}