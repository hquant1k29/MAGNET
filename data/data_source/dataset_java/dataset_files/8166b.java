public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	  try  {
		
        int tempIndex = index;
			
        index = (index + 1) % laf.length;
			
        UIManager.setLookAndFeel (laf [tempIndex].getClassName ());
			
        SwingUtilities.updateComponentTreeUI (frame);
			
    
		} catch (Exception exc)  {
		
        exc.printStackTrace ();
			
    
		}

	}


}