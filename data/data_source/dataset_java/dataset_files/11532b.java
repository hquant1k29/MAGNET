public class GPTCloneBench  {

static void permute (int level, String initial)  {
	
    if (level == 0)  {
		
      System.out.println (initial);
			
    
		} else  {
		
      for (int i = 0;
			 i < s.length ();
			 ++i)  {
			
        permute (level - 1, initial + s.charAt (i));
				
      
			}
    
		}

	}


}