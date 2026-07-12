public class GPTCloneBench  {

public static boolean contains (String a, String b)  {
	
    boolean status = true;
		
    Map < Character, Integer > mapA = new HashMap < > ();
		
    Map < Character, Integer > mapB = new HashMap < > ();
		
    for (char i : a.toCharArray ())  {
		
        Integer valA = mapA.get (i);
			
        if (valA == null)  {
			
            mapA.put (i, 1);
				
        
			} else  {
			
            mapA.put (i, valA + 1);
				
        
			}
    
		}
    for (char i : b.toCharArray ())  {
		
        Integer valB = mapB.get (i);
			
        if (valB == null)  {
			
            mapB.put (i, 1);
				
        
			} else  {
			
            mapB.put (i, valB + 1);
				
        
			}
    
		}
    for (Map.Entry < Character, Integer > entry : mapA.entrySet ())  {
		
        Integer valB = mapB.get (entry.getKey ());
			
        if (valB == null || entry.getValue () > valB)  {
			
            status = false;
				
        
			}
    
		}
    return status;
		

	}


}