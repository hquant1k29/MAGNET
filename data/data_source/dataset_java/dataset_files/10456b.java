public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Map < String, Collection < String > > data = new LinkedHashMap <> ();
		
    data.put ("foo", Collections.unmodifiableList (Arrays.asList ("1", "2", "3")));
		
    data.put ("bar", Collections.unmodifiableList (Arrays.asList ("3", "2")));
		
    data.put ("baz", Collections.unmodifiableList (Arrays.asList ("5", "6", "7")));
		
    Foo foo = new Foo (data);
		
    for (String[] combination : foo.allUniqueCombinations ())  {
		
        System.out.println (Arrays.toString (combination));
			
    
		}

	}


}