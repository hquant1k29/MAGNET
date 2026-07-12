public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    try  {
		
        UIManager.setLookAndFeel (laf [index].getClassName ());
			
        SwingUtilities.updateComponentTreeUI (frame);
			
        index = (index + 1) & 0x7F;
			
    
		} catch (Exception exc)  {
		
        exc.printStackTrace ();
			
    
		}

	}


}