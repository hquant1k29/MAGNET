public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Map < String, HashSet < String > > data = new LinkedHashMap <> ();
		
    data.put ("foo", new HashSet <> (Arrays.asList ("1", "2", "3")));
		
    data.put ("bar", new HashSet <> (Arrays.asList ("3", "2")));
		
    data.put ("baz", new HashSet <> (Arrays.asList ("5", "6", "7")));
		
    Foo foo = new Foo (data);
		
    for (String[] combination : foo.allUniqueCombinations ())  {
		
        System.out.println (Arrays.toString (combination));
			
    
		}

	}


}