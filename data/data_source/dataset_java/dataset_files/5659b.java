public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    char [] arr = name.toCharArray ();
		
    HashMap < Character, Integer > map = new HashMap < Character, Integer > ();
		
    for (char val : arr)  {
		
        int count = 0;
			
        if (map.containsKey(val))  {
			
            count = map.get(val);
				
        
			}
        map.put (val, ++count);
			
    
		}
    for (Entry < Character, Integer > entry : map.entrySet ())  {
		
        if (entry.getValue () > 0)  {
			
            Character key = entry.getKey ();
				
            Object value = entry.getValue ();
				
            System.out.println (key + ":" + value);
				
        
			}
    
		}

	}


}