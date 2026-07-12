public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Map < String, TreeSet < String > > data = new LinkedHashMap <> ();
		
    data.put ("foo", new TreeSet <> (Arrays.asList ("1", "2", "3")));
		
    data.put ("bar", new TreeSet <> (Arrays.asList ("3", "2")));
		
    data.put ("baz", new TreeSet <> (Arrays.asList ("5", "6", "7")));
		
    Foo foo = new Foo (data);
		
    for (String[] combination : foo.allUniqueCombinations ())  {
		
        System.out.println (Arrays.toString (combination));
			
    
		}

	}


}