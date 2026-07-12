public class GPTCloneBench  {

static void permute (int position, String str)  {
	
    if (position == 0)  {
		
        System.out.println (str);
			
    
		} else  {
		
        for (int index = 0;
			 index < s.length ();
			 index++)  {
			
            permute (position - 1, str + s.charAt (index));
				
        
			}
    
		}

	}


}