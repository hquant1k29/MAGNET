public class GPTCloneBench  {

public static String interleave (String a, String b)  {
	
    char [] x = a.toCharArray ();
		
    char [] y = b.toCharArray ();
		
    StringBuilder out = new StringBuilder ();
		
    for (int i = 0, maxLength = Math.max (x.length, y.length);
		 i < maxLength;
		 i++)  {
		
        if (i < x.length) out.append (x [i]);
			
        if (i < y.length) out.append (y [i]);
			
    
		}
    return out.toString ();
		

	}


}