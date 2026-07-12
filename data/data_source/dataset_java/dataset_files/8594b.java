public class GPTCloneBench  {

static void permute (int level, String prefix)  {
	
    for (int i = 0;
		 i < s.length ();
		 i++)  {
		
      if (level == 0)  {
			
        System.out.println (prefix);
				
        return;
				
      
			}
      permute (level - 1, prefix + s.charAt (i));
			
    
		}

	}


}