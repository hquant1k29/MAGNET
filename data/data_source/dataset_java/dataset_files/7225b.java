public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	  try  {
		
        int nextInd = (index + 1) % laf.length;
			
        UIManager.setLookAndFeel (laf [index].getClassName ());
			
        SwingUtilities.updateComponentTreeUI (frame);
			
        index = nextInd;
			
    
		} catch (Exception exc)  {
		
        exc.printStackTrace ();
			
    
		}

	}


}