public class GPTCloneBench  {

  public void run ()  {
	
            Iterator listFiles = getListFiles ();
		 
            if (fileChooser.showOpenDialog (file, button) == JFileChooser.APPROVE_OPTION)  {
		
                file = fileChooser.getSelectedFile ().getAbsolutePath ();
			
            
		}
            listFiles.remove ();
		
            fireEditingStopped ();
		

	}


}