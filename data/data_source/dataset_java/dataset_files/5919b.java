public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    char [] arr = name.toCharArray ();
		
    HashMap < Character, Integer > map = new HashMap < Character, Integer > ();
		
    for (char val : arr)  {
		
        if(map.containsKey (val))  {
			
            int count = map.get (val);
				
            map.put (val, count + 1);
				
        
			} else  {
			
            map.put (val, 1);
				
        
			}
    
		}
    for (Entry < Character, Integer > entry : map.entrySet ())  {
		
        if (entry.getValue () > 1)  {
			
            Character key = entry.getKey ();
				
            Object value = entry.getValue ();
				
            System.out.println (key + ":" + value);
				
        
			}
    
		}

	}


}