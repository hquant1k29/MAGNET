public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Map < String, List < String > > data = new LinkedHashMap < String, List < String > > ();
		
    data.put ("foo", Arrays.asList ("1", "2", "3"));
		
    data.put ("bar", Arrays.asList ("3", "2"));
		
    data.put ("baz", Arrays.asList ("5", "6", "7"));
		
    Foo foo = new Foo (data);
		
    for (String [] combination : foo.allUniqueCombinations ())  {
		
        System.out.println (Arrays.toString (combination));
			
    
		}

	}


}