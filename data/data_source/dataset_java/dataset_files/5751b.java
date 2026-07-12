public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    try  {
		
        UIManager.setLookAndFeel (laf [index++].getClassName ());
			
        index %= laf.length;
			
        SwingUtilities.updateComponentTreeUI (frame);
			
    
		} catch (Exception exc)  {
		
        exc.printStackTrace ();
			
    
		}

	}


}