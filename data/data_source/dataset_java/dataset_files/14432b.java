public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Hashtable<String, Stack<String>> data = new Hashtable<>();
		
    data.put ("foo", new Stack<> ());
		
    data.get("foo").addAll(Arrays.asList("1","2","3"));
		
    data.put ("bar", new Stack<> ());
		
    data.get("bar").addAll(Arrays.asList("3","2"));
		
    data.put ("baz", new Stack<> ());
		
    data.get("baz").addAll(Arrays.asList("5","6","7"));
		
    Foo foo = new Foo (data);
		
    foo.allUniqueCombinations ().stream().map(Arrays::toString).forEach(System.out::println);
		

	}


}