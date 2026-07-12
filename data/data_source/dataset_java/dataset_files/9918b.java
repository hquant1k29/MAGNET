public class GPTCloneBench  {

public static boolean isAnagram (String s1, String s2)  {
	
    if (s1.length () != s2.length ())  {
		
        return false;
			
    
		}
    s1 = s1.toLowerCase ();
		
    s2 = s2.toLowerCase ();
		
    return sortAndCompare(s1, s2);
		

	}


}