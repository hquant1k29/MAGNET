public class GPTCloneBench  {

public static boolean isAnagram (String first, String second)  {
	
    String copy1= first.toLowerCase ();
		
    String copy2 = second.toLowerCase ();
		
    if (copy1.length () != copy2.length ())  {
		
        return false;
			
    
		}
    int [] count = new int [26];
		
    int difference = 0;
		
    for (int i = 0;
		
    i < copy1.length ();
		 i ++)  {
		
        int pos = (int) copy1.charAt (i) - 97;
			
        if (count [pos] >= 0)  {
			
            difference ++;
				
        
			} else  {
			
            difference --;
				
        
			}
        count [pos] ++;
			
        int neg = (int) copy2.charAt (i) - 97;
			
        if (count [neg] <= 0)  {
			
            difference ++;
				
        
			} else  {
			
            difference --;
				
        
			}
        count [neg] --;
			
    
		}
    return difference == 0;
		

	}


}