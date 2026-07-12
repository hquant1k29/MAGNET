public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	  try  {
		
        index = (index + 1) % laf.length;
			
        UIManager.setLookAndFeel (laf [index].getClassName ());
			
        SwingUtilities.updateComponentTreeUI (frame);
			
    
		} catch (Exception exc)  {
		
        exc.printStackTrace ();
			
    
		}

	}


}