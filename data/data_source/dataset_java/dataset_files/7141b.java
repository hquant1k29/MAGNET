public class GPTCloneBench  {

static void permute (int level, String prefix)  {
	
    if (level == 0)  {
		
      System.out.println (prefix);
			
      return;
			
    
		}
    int len = s.length ();
		
    for (int i = 0;
		 i < len;
		 i++)
      permute (level - 1, prefix + s.charAt (i));
		   

	}


}