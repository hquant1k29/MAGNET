public class GPTCloneBench  {

	public void itemStateChanged (ItemEvent e)  {
	
    size = Integer.parseInt ((String) box.getSelectedItem ());
		
    String num_string = "";
		
    if (e.getStateChange () == ItemEvent.SELECTED)  {
		
        for (int i = size;
			 i > 0;
			 i --)  {
			
            num_string = num_string + " " + i;
				
        
			}
        System.out.println (num_string);
			
    
		}

	}


}