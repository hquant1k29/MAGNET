public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    String className = "";
		
    try  {
		
        className = laf[index++ % laf.length].getClassName();
			
    
		} catch(Exception exc)  {
		
        exc.printStackTrace();
			
    
		}    if(index == laf.length)  {
		
        index = 0;
			
    
		}    try  {
		
        UIManager.setLookAndFeel(className);
			
        SwingUtilities.updateComponentTreeUI(frame);
			
    
		} catch(Exception exc)  {
		
        exc.printStackTrace();
			
    
		}

	}


}