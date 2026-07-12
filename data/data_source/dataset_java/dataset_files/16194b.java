public class GPTCloneBench  {

static void permute (int depth, String prefix)  {
	
    if (depth == 0)  {
		
      System.out.println (prefix);
			
    
		} else  {
		
      int len = s.length ();
			
      for (int i = 0;
			 i < len;
			 i++)  {
			
        permute (depth - 1, prefix + s.charAt (i));
				
      
			}
    
		}

	}


}