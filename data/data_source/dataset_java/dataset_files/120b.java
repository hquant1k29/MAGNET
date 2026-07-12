public class GPTCloneBench  {

private static boolean permCheck(String x, String y)  {
	
    char [] xChars = x.toCharArray ();
		
    char [] yChars = y.toCharArray ();
		
    if (x.length () != y.length ())  {
		
        return false;
			
    
		}
    int foundCount = 0;
		
    for (int i = 0;
		
    i < xChars.length;
		 i ++)  {
		
        char currXCh = xChars [i];
			
        for (int j = 0;
			
        j < yChars.length;
			 j ++)  {
			
            if (currXCh == yChars [j])  {
				
                foundCount ++;
					
                yChars [j] = '\uFFFF';
					
                break;
					
            
				}
        
			}
    
		}
    return foundCount == x.length ();
		

	}


}