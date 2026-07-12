public class GPTCloneBench  {

	public void itemStateChanged (ItemEvent e)  {
	
    size = Integer.parseInt ((String) box.getSelectedItem ());
		
    if (e.getStateChange () == ItemEvent.SELECTED)  {
		
        for (i = size;
			 i > 0;
			 i --)  {
			
            System.out.print (" " + i);
				
        
			}
        System.out.println ();
			
    
		}

	}


}