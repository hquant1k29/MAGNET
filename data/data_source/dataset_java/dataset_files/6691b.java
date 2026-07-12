public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    try  {
		
        UIManager.setLookAndFeel(laf[index = (index + 1) % laf.length].getClassName());
			
        SwingUtilities.updateComponentTreeUI(frame);
			
    
		} catch(Exception exc)  {
		
        exc.printStackTrace();
			
    
		}

	}


}