public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    try  {
		
        UIManager.setLookAndFeel(laf[index].getClassName());
			
        SwingUtilities.updateComponentTreeUI(frame);
			
        index = (index + 1) % laf.length;
			
    
		} catch (Exception exc)  {
		
        System.err.println(exc.getMessage());
			
    
		}

	}


}