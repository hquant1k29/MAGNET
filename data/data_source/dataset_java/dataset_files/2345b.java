public class GPTCloneBench  {

private static boolean anagramCheck (String firstString, String secondString)  {
	
    if (firstString.length () != secondString.length ()) return false;
		
    int [] seen = new int [256];
		
    Arrays.fill (seen, 0);
		
    firstString = firstString.toLowerCase ();
		
    secondString = secondString.toLowerCase ();
		
    for (int i = 0;
		
    i < firstString.length ();
		 i ++)  {
		
        seen [firstString.charAt (i)] = seen [firstString.charAt (i)] + 1;
			
    
		}
    for (int i = 0;
		
    i < secondString.length ();
		 i ++)  {
		
        if (seen [secondString.charAt (i)] == 0) return false;
			
        seen [secondString.charAt (i)] = seen [secondString.charAt (i)] - 1;
			
    
		}
    for (int i = 0;
		
    i < 256;
		 i ++)  {
		
        if (seen [i] != 0) return false;
			
    
		}
    return true;
		

	}


}