public class GPTCloneBench  {

public void itemStateChanged (ItemEvent e)  {
	
    int num = Integer.parseInt ((String) box.getSelectedItem ());
		
    if (e.getStateChange () == ItemEvent.SELECTED)  {
		
        for (int k = 1;
			 k <= num;
			 k ++)  {
			
            System.out.print (" " + k);
				
        
			}
        System.out.println ();
			
    
		}

	}


}