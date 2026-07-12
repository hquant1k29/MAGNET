public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	   try  {
		
        int i = index;
			
        index = (index + 1) % laf.length;
			
        UIManager.setLookAndFeel (laf [i].getClassName ());
			
        SwingUtilities.updateComponentTreeUI (frame);
			
    
		} catch (Exception exc)  {
		
        exc.printStackTrace ();
			
    
		}

	}


}