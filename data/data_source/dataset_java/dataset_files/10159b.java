public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Map<String, List<String>> data = new HashMap<>();
		
    data.put ("foo", new ArrayList<>(Arrays.asList ("1", "2", "3")));
		
    data.put ("bar", new ArrayList<> (Arrays.asList ("3", "2")));
		
    data.put ("baz", new ArrayList<> (Arrays.asList ("5", "6", "7")));
		
    Foo foo = new Foo (data);
		
    foo.allUniqueCombinations ().forEach(combination -> System.out.println(Arrays.toString(combination)));
		

	}


}