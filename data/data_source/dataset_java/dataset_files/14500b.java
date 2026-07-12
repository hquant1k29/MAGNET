public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        LinkedHashMap < String, String > map = new LinkedHashMap <> ();
		
        for (int i = 0;
		 i < args.length;
		 i += 2)  {
		
            String key = args [i];
			
            String value = args [i + 1];
			
            if (! map.containsKey (key) || dateAsNo (value) > dateAsNo (map.get (key)))  {
			
                map.put (key, value);
				
            
			}
        
		}
        System.out.println (map);
		

	}


}