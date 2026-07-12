public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        List < String > keys = new ArrayList <> (Arrays.asList (args).subList (0, args.length / 2));
		
        List < String > values = new ArrayList <> (Arrays.asList (args).subList (args.length / 2, args.length));
		
        Map < String, String > map = new LinkedHashMap <> ();
		
        for (int i = 0;
		 keys.size () == values.size () && i < keys.size ();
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