public class GPTCloneBench  {

public void itemStateChanged (ItemEvent e)  {
	
    size = Integer.parseInt ((String) box.getSelectedItem ());
		
    if (e.getStateChange () == ItemEvent.SELECTED)  {
		
        for (int j = 1;
			 j <= size;
			 j ++)  {
			
            System.out.print (" " + j);
				
        
			}
        System.out.println ();
			
    
		}

	}


}