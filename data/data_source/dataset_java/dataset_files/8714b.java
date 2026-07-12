public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Map < String, String > map = new IdentityHashMap <> ();
		
    List < String > keys = Arrays.asList (args).subList (0, args.length / 2);
		
    List < String > values = Arrays.asList (args).subList (args.length / 2, args.length);
		
    for (int i = 0;
		 i < keys.size () && i < values.size ();
		 i ++)  {
		
        String key = keys.get (i);
			
        String value = values.get (i);
			
            if (! map.containsKey (key) || dateAsNo (value) > dateAsNo (map.get (key)))  {
			
                map.put (key, value);
				
            
			}
    
		}
    System.out.println (map);
		

	}


}