public class GPTCloneBench  {

public static boolean isEqual (String first, String second)  {
	
    String alpha = first.toLowerCase ();
		
    String alpho = second.toLowerCase ();
		
    if (alpha.length () != alpho.length ())  {
		
        return false;
			
    
		}
    int [] count = new int [26];
		
    int differ = 0;
		
    for (int i = 0;
		
    i < alpha.length ();
		 i ++)  {
		
        int posi = (int) alpha.charAt (i) - 97;
			
        if (count [posi] >= 0)  {
			
            differ ++;
				
        
			} else  {
			
            differ --;
				
        
			}
        count [posi] ++;
			
        int negat = (int) alpho.charAt (i) - 97;
			
        if (count [negat] <= 0)  {
			
            differ ++;
				
        
			} else  {
			
            differ --;
				
        
			}
        count [negat] --;
			
    
		}
    return differ == 0;
		

	}


}