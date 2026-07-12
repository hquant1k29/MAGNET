public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	  try  {
		
        int nextIndex = (index + 1) % laf.length;
			
        UIManager.setLookAndFeel (laf [index].getClassName ());
			
        SwingUtilities.updateComponentTreeUI (frame);
			
        index = nextIndex;
			
    
		} catch (Exception exc)  {
		
        exc.printStackTrace ();
			
    
		}

	}


}