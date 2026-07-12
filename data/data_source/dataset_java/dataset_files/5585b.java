public class GPTCloneBench  {

public static boolean contains (String a, String b)  {
	
    boolean status = true;
		
    Map < Character, Integer > mapA = new HashMap < > ();
		
    Map < Character, Integer > mapB = new HashMap < > ();
		
    for (int i=0;
		 i<a.length();
		 i++)  {
		
        char c = a.charAt(i);
			
        Integer val = mapA.get (c);
			
        if (val != null)  {
			
            mapA.put (c, val + 1);
				
        
			} else  {
			
            mapA.put (c, 1);
				
        
			}
    
		}
    for (int i=0;
		 i<b.length();
		 i++)  {
		
        char c = b.charAt(i);
			
        Integer val = mapB.get (c);
			
        if (val != null)  {
			
            mapB.put (c, val + 1);
				
        
			} else  {
			
            mapB.put (c, 1);
				
        
			}
    
		}
    for (Map.Entry < Character, Integer > entry : mapA.entrySet ())  {
		
        if (mapB.get (entry.getKey ()) == null || entry.getValue () > mapB.get (entry.getKey ()))  {
			
            status = false;
				
        
			}
    
		}
    return status;
		

	}


}