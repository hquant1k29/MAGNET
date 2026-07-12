public class GPTCloneBench  {

  public void run ()  {
	
            File selectedFile = new File (file);
		
            fileChooser.setSelectedFile (selectedFile);
		
            if (fileChooser.showOpenDialog (file, button) == JFileChooser.APPROVE_OPTION)  {
		
                file = fileChooser.getSelectedFile ().getAbsolutePath ();
			
            
		}
            reportFileSelection (selectedFile);
		
            fireEditingStopped ();
		

	}


}