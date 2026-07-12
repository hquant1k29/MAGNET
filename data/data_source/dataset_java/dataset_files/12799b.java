public class GPTCloneBench  {

  public void run ()  {
	
            getRestrictedFiles ();
		
            if (fileChooser.showOpenDialog (file, button) == JFileChooser.APPROVE_OPTION)  {
		
                file = fileChooser.getSelectedFile ().getAbsolutePath ();
			
            
		}
            removeRestrictedFiles ();
		
            fireEditingStopped ();
		

	}


}