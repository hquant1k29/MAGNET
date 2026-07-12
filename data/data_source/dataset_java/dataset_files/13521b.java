public class GPTCloneBench  {

static void permute (int level, String prefix)  {
	
    if (level == 0)  {
		
      System.out.println (prefix);
			
    
		}
    int i = 0;
		
    while (i < s.length ())  {
		
      permute (level - 1, prefix + s.charAt (i));
			
      i++;
			
    
		}

	}


}