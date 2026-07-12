public class GPTCloneBench  {

static void permute (int l, String pre)  {
	
    if (l == 0)  {
		
      System.out.println (pre);
			
    
		} else  {
		
      for (int x = 0;
			 x < s.length ();
			 x++)  {
			
        permute (l - 1, pre + s.charAt (x));
				
      
			}
    
		}

	}


}