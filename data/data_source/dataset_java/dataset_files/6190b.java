public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    index++;
		
    if (index >= laf.length)  {
		
        index = 0;
			
    
		}
    try  {
		
        UIManager.setLookAndFeel(laf[index].getClassName());
			
        SwingUtilities.updateComponentTreeUI(frame);
			
    
		} catch (Exception exc)  {
		
        exc.printStackTrace();
			
    
		}

	}


}