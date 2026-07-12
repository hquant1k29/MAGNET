public class GPTCloneBench  {

public static void main (String args [])  {
	
    inp = new Scanner (System.in);
		
    String str = inp.nextLine ();
		
    Map < Character, Integer > map = new HashMap < Character, Integer > ();
		
    for (int i = 0;
		
    i < str.length ();
		 i ++)  {
		
        char c = str.charAt (i);
			
        if (map.containsKey (c))  {
			
           map.put (c, map.get (c) + 1);
				
        
			}
        else  {
			
            map.put (c, 1);
				
        
			}
    
		}
    for (Entry < Character, Integer > pair : map.entrySet ())  {
		
        System.out.println ("Frequency of " + pair.getKey () + "  is:   " + pair.getValue ());
			
    
		} 

	}


}