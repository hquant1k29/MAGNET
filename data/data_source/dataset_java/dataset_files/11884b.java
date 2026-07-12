public class GPTCloneBench  {

 public static boolean isAnagram (String first, String second)
 {
	
    first = first.toLowerCase ();
		
    second = second.toLowerCase ();
		
    if(first.length () != second.length ())
        return false;
		
    int[] characterCount = new int[26];
		
    for (int i = 0;
		 i < first.length ();
		 i++) 
     {
		
        int indexInArray = (int) first.charAt (i) - 97;
			
        characterCount [indexInArray] ++;
			
    
		}
    for (int i = 0;
		 i < second.length ();
		 i++) 
     {
		
        int indexInArray = (int) second.charAt (i) - 97;
			
        characterCount [indexInArray] --;
			   
    
		}
    for (int i = 0;
		 i < 26;
		 i++)
     {
		
        if (characterCount [i] != 0) 
            return false;
			
    
		}
    return true;
		

	}


}