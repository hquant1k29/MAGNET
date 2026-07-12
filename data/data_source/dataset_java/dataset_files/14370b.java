public class GPTCloneBench  {

	public void itemStateChanged (ItemEvent e)  {
	
    size = Integer.parseInt ((String) box.getSelectedItem ());
		
    if (e.getStateChange () == ItemEvent.SELECTED)  {
		
        for (int x=1;
			 x<=size;
			 x++)  {
			
            System.out.print(x + " ");
				
            int y = x;
				
            while (y < size)  {
				
                System.out.print(++y + " ");
					
            
				}
            System.out.println();
				
        
			}
    
		}

	}


}