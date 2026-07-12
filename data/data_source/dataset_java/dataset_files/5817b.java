public class GPTCloneBench  {

public static boolean contains (String a, String b)  {
	
    int diff = a.length () - b.length ();
		
    while (!a.isEmpty())  {
		
        b = b.replace (a.substring (0, 1), "");
			
        a = a.replace (a.substring (0, 1), "");
			
        diff = a.length () - b.length ();
			
        if (diff != b.length ()) return false;
			
    
		}
    return true;
		

	}


}