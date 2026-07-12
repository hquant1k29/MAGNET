public class GPTCloneBench  {

public static boolean isAnagram (String first, String second)  {
	
    String x = first.toLowerCase ();
		
    String y = second.toLowerCase ();
		
    if (x.length () != y.length ())  {
		
        return false;
			
    
		}
    int [] freq = new int [26];
		
    int diff = 0;
		
    for (int i = 0;
		
    i < x.length ();
		 i ++)  {
		
        int asciiX = (int) x.charAt (i) - 97;
			
        if (freq [asciiX] >= 0)  {
			
            diff ++;
				
        
			} else  {
			
            diff --;
				
        
			}
        freq [asciiX] ++;
			
        int asciiY = (int) y.charAt (i) - 97;
			
        if (freq [asciiY] <= 0)  {
			
            diff ++;
				
        
			} else  {
			
            diff --;
				
        
			}
        freq [asciiY] --;
			
    
		}
    return diff == 0;
		

	}


}