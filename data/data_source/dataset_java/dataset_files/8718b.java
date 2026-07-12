public class GPTCloneBench  {

public void itemStateChanged(ItemEvent e)  {
	
    size = (Integer) box.getSelectedItem();
		
    if(e.getStateChange() == ItemEvent.SELECTED)  {
		
        for(i=1;
			 i <= size;
			 i++)  {
			
            System.out.println(i + " ");
				
        
			}
        System.out.println();
			
    
		}

	}


}