public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    char [] arr = name.toCharArray ();
		
    HashMap < Character, Integer > map = new HashMap < Character, Integer > ();
		
    for (int i = 0;
		 i < arr.length;
		 i++)  {
		
        int count = 0;
			
        if (map.containsKey (arr[i]))  {
			
            count = map.get (arr[i]);
				
        
			}
        map.put (arr[i], count + 1);
			
    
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