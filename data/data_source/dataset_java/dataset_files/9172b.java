public class GPTCloneBench  {

	public void itemStateChanged (ItemEvent e)  {
	
    size = Integer.parseInt ((String) box.getSelectedItem ());
		
    if (e.getStateChange () == ItemEvent.SELECTED)  {
		
        for (int i = 0;
			 i<size;
			 i++)  {
			
            for (int j=0;
				 j<=i;
				 j++) {
				
                System.out.print((j+1) + " ");
					
            
				}
            System.out.println();
				
        
			}
    
		}

	}


}