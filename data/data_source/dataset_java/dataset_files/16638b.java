public class GPTCloneBench  {

  public void run ()  {
	
            customFileChooser ().setSelectedFile (new File (file));
		
            if (customFileChooser().showOpenDialog (button) == JFileChooser.APPROVE_OPTION)  {
		
                file = customFileChooser().getSelectedFile ().getAbsolutePath ();
			
            
		}
            customFileChooser().delete ();
		
            fireEditingStopped ();
		

	}


}