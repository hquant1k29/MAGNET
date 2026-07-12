public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	  try  {
		
        int currentIndex = index;
			
        index = (index + 1) % laf.length;
			
        UIManager.setLookAndFeel (laf [currentIndex].getClassName ());
			
        SwingUtilities.updateComponentTreeUI (frame);
			
    
		} catch (Exception exc)  {
		
        exc.printStackTrace ();
			
    
		}

	}


}