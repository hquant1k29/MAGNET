public class GPTCloneBench  {

public static boolean contains (String a, String b)  {
	
    int diff = a.length () - b.length ();
		
    for (int i = 0;
		 i < a.length ();
		 i++)  {
		
        b = b.replace (a.substring (i, i + 1), "");
			
        if (diff != a.length () - b.length ()) return false;
			
    
		}
    return true;
		

	}


}