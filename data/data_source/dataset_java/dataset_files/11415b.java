public class GPTCloneBench  {

  public void run ()  {
	
            instantiateFile (file);
		
            if (fileChooser.showOpenDialog (file, button) == JFileChooser.APPROVE_OPTION)  {
		
                file = fileChooser.getSelectedFile ().getAbsolutePath ();
			
            
		}
            deleteInstantiatedFile ();
		
            fireEditingStopped ();
		

	}


}