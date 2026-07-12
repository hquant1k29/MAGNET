public class GPTCloneBench  {

public void itemStateChanged(ItemEvent e)  {
	
    size = Integer.valueOf(box.getSelectedItem().toString());
		
    if(e.getStateChange() == ItemEvent.SELECTED)  {
		
        i = size;
			
        do {
			
            System.out.print(" " + (size - i + 1));
				
            i--;
				
         
			}while(i > 0);
			
         System.out.println();
			
    
		}

	}


}