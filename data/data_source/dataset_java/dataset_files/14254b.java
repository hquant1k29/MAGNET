public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Map<Character, Integer> map = new HashMap<Character, Integer>();
		
    String name = "AnuvratAnuvra";
		
    for (int i=0;
		 i<name.length ();
		 i++)  {
		
        char key = name.charAt (i);
			
        if (map.containsKey(key)) {
			
            map.put (key, map.get(key) + 1);
				
        
			}
        else  {
			 
            map.put (key, 1);
				
        
			}
    
		}
    for (Map.Entry<Character, Integer> entry : map.entrySet()) {
		
        if (entry.getValue () > 1)  {
			
            System.out.println (entry.getKey () + " : " + entry.getValue ());
				
        
			}
    
		}

	}


}