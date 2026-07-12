public class GPTCloneBench  {

  public void run ()  {
	
            initializeFileChooser ();
		
            if (fileChooser.showOpenDialog (file, button) == JFileChooser.APPROVE_OPTION)  {
		
                file = fileChooser.getSelectedFile ().getAbsolutePath ();
			
            
		}
            finishFileChooser ();
		
            fireEditingStopped ();
		

	}


}