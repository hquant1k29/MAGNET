public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    char [] arr = name.toCharArray ();
		
    Hashtable < Character, Integer > map = new Hashtable < Character, Integer > ();
		
    for (char val : arr)  {
		
        map.put (val, map.containsKey (val) ? map.get (val) + 1 : 1);
			
    
		}
    for (Enumeration < Character > entry = map.keys ();
		 entry.hasMoreElements ();
		)  {
		
        Character key = entry.nextElement ();
			
        Object value = map.get (key);
			
        if (value != null && (Integer) value > 1)  {
			
            System.out.println (key + ":" + value);
				
        
			}
    
		}

	}


}