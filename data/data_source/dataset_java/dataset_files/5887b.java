public class GPTCloneBench  {

public static boolean contains (String a, String b)  {
	
    boolean status = true;
		
    Map < Character, Integer > mapA = new HashMap < > ();
		
    Map < Character, Integer > mapB = new HashMap < > ();
		
    for (char i : a.toCharArray ())  {
		
        if (!mapA.containsKey (i))  {
			
            mapA.put (i, 1);
				
        
			} else  {
			
            mapA.put (i, mapA.get (i) + 1);
				
        
			}
    
		}
    for (char i : b.toCharArray ())  {
		
        if (!mapB.containsKey (i))  {
			
            mapB.put (i, 1);
				
        
			} else  {
			
            mapB.put (i, mapB.get (i) + 1);
				
        
			}
    
		}
    for (Map.Entry < Character, Integer > entry : mapA.entrySet ())  {
		
        if (!mapB.containsKey (entry.getKey ()) || entry.getValue () > mapB.get (entry.getKey ()))  {
			
            status = false;
				
        
			}
    
		}
    return status;
		

	}


}