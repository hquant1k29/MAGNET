public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String name = "AnuvratAnuvra";
		
    char [] arr = name.toCharArray ();
		 
    LinkedHashMap < Character, Integer > hmap = new LinkedHashMap < Character, Integer > ();
		 
    for (char key : arr)  {
		
        if (hmap.containsKey (key))  {
			
            int value = hmap.get (key);
				
            hmap.put (key, value + 1);
				 
        
			}  
        else  {
			
            hmap.put (key, 1);
				 
        
			}
    
		} 
    for (Map.Entry < Character, Integer > val : hmap.entrySet ())  {
		
        if (val.getValue () > 1) 
            System.out.println(val.getKey () + " : " + val.getValue ());
			 
    
		}

	}


}