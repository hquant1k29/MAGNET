public class GPTCloneBench  {

private static boolean isPermutMatch(String c, String d)  {
	
    char [] cArray = c.toCharArray ();
		
    char [] dArray = d.toCharArray ();
		
    if (c.length () != d.length ())  {
		
        return false;
			
    
		}
    int totalNumber = 0;
		
    for (int i = 0;
		
    i < cArray.length;
		 i ++)  {
		
        char currentC = cArray [i];
			
        for (int k = 0;
			
        k < dArray.length;
			 k ++)  {
			
            if (currentC == dArray [k])  {
				
                totalNumber ++;
					
                dArray [k] = '\uFFFF';
					
                break;
					
            
				}
        
			}
    
		}
    return totalNumber == c.length ();
		

	}


}