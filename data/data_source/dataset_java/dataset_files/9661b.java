public class GPTCloneBench  {

public static void main (String [] args)  {
	
    LinkedHashMap < String, Vector < String > > data = new LinkedHashMap <> ();
		
    data.put ("foo", new Vector <> (Arrays.asList ("1", "2", "3")));
		
    data.put ("bar", new Vector <> (Arrays.asList ("3", "2")));
		
    data.put ("baz", new Vector <> (Arrays.asList ("5", "6", "7")));
		    Foo foo = new Foo(data);
		
    List<String[]> allUniqueCombinations = foo.allUniqueCombinations();
		
    allUniqueCombinations.forEach(combination -> System.out.println(Arrays.toString(combination)));
		

	}


}