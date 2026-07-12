public class GPTCloneBench  {

public static boolean isAnagram (String str1, String str2)  {
	
    String alpha = str1.toLowerCase ();
		
    String beta  = str2.toLowerCase ();
		
    if (alpha.length () != beta.length ())  {
		
        return false;
			
    
		}
    int [] arr = new int [26];
		
    int var = 0;
		
    for (int i = 0;
		
    i < alpha.length ();
		 i ++)  {
		
        int a = (int) alpha.charAt (i) - 97;
			
        if (arr [a] >= 0)  {
			
            var ++;
				
        
			} else  {
			
            var --;
				
        
			}
        arr [a] ++;
			
        int b = (int) beta.charAt (i) - 97;
			
        if (arr [b] <= 0)  {
			
            var ++;
				
        
			} else  {
			
            var --;
				
        
			}
        arr [b] --;
			
    
		}
    return var == 0;
		

	}


}