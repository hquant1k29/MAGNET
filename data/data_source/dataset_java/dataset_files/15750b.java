public class GPTCloneBench  {

static void permute (int level, String prefix)  {
	
    if (level == 0)  {
		
      System.out.println (prefix);
			
    
		} else  {
		
      int i = 0;
			
      do  {
			
        permute (level - 1, prefix + s.charAt (i));
				
        i++;
				
      
			} while (i < s.length ());
			
    
		}

	}


}