public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	  try  {
		
        int storedIndex = index;
			
        index = (index + 1) % laf.length;
			
        UIManager.setLookAndFeel (laf [storedIndex].getClassName ());
			
        SwingUtilities.updateComponentTreeUI (frame);
			
    
		} catch (Exception exc)  {
		
        exc.printStackTrace ();
			
    
		}

	}


}