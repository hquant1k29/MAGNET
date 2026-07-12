public class GPTCloneBench  {

  public static void main (String [] args)  {
	
        List < String > keys = Arrays.asList (args).subList (0, args.length / 2);
		
        List < String > values = Arrays.asList (args).subList (args.length / 2, args.length);
		
        Set < Entry < String, String >> entries = new HashSet <> ();
		
        for (int i = 0;
		 i < keys.size () && i < values.size ();
		 i ++)  {
		
            String key = keys.get (i);
			
            String value = values.get (i);
			
            if (! entries.containsKey (key) || dateAsNo (value) > dateAsNo (entries.get (key)))  {
			
                entries.add (new AbstractMap.SimpleEntry (key, value));
				
            
			}
        
		}
        System.out.println (entries);
		

	}


}