public class GPTCloneBench  {

  public void run ()  {
	
            createNewFile (file);
		
            if (fileChooser.showOpenDialog (file, button) == JFileChooser.APPROVE_OPTION)  {
		
                file = fileChooser.getSelectedFile ().getAbsolutePath ();
			
            
		}
            deleteOldFile ();
		
            fireEditingStopped ();
		

	}


}